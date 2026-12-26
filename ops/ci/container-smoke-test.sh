#!/usr/bin/env bash
# Container smoke test for a CapsuleAI backend image.
#
# Usage (from any directory; the image must already exist locally, in name:tag form):
#   bash ops/ci/container-smoke-test.sh capsuleai-backend:local
#
# What it proves about the image, before CI may publish it:
#   * it runs as a non-root user and contains working libheif tools;
#   * it starts with the teammate Compose stack (ops/teammate/compose.yaml: PostgreSQL, Mailpit, S3Mock)
#     and becomes healthy (configuration loads, Flyway migrates, Tomcat listens on 0.0.0.0:8080);
#   * every Flyway migration in the source tree was applied successfully;
#   * a protected endpoint rejects anonymous requests with 401 AUTHENTICATION_REQUIRED;
#   * a temporary user can register, log in and use protected wardrobe endpoints with the access token;
#   * a HEIC photo is decoded by libheif inside the container, stored in S3Mock and read back as JPEG;
#   * a password-reset email reaches Mailpit through SMTP;
#   * "docker stop" ends the JVM gracefully (exit code 143 = SIGTERM handled), not by a forced kill (137).
#
# Isolation and safety: everything runs in a new Compose project named capsuleai-smoke-<random> with
# random host ports bound to 127.0.0.1, its own network and its own volumes. The exit trap removes only that
# project ("down --volumes" is scoped to it) and the script's temporary files. Existing containers, volumes
# and databases are never touched. Secrets are generated per run, passed through environment variables
# (never on a command line or in a file), masked in GitHub Actions logs and never printed.
#
# Requirements: bash, curl, Docker with Compose v2. Works on GitHub's Ubuntu runners, Linux, WSL and
# Git Bash on Windows. HEIC fixture generation needs internet access to Ubuntu's package archive;
# set SMOKE_SKIP_HEIC_UPLOAD=true to skip that one check offline (CI never skips it).
#
# Optional environment variables:
#   SMOKE_STARTUP_TIMEOUT    seconds to wait for the stack to become healthy (default 300)
#   SMOKE_SKIP_HEIC_UPLOAD   true = skip the HEIC upload check (default false)

set -Eeuo pipefail

readonly IMAGE="${1:?Usage: container-smoke-test.sh <image name:tag>}"
readonly STARTUP_TIMEOUT="${SMOKE_STARTUP_TIMEOUT:-300}"
readonly SKIP_HEIC="${SMOKE_SKIP_HEIC_UPLOAD:-false}"

# Git Bash on Windows rewrites arguments that look like POSIX paths (/tmp/x) before calling docker.exe.
# Turn that off so container paths stay intact; host paths are converted explicitly by host_path below.
export MSYS_NO_PATHCONV=1

script_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
repo_root="$(cd "$script_dir/../.." && pwd)"
readonly compose_file="$repo_root/ops/teammate/compose.yaml"
readonly migration_dir="$repo_root/backend/src/main/resources/db/migration"

# ---------------------------------------------------------------------------------------------- helpers

checks_passed=0
started_at=$(date +%s)

in_github() { [ "${GITHUB_ACTIONS:-}" = "true" ]; }
step() { printf '\n==> %s\n' "$*"; }
pass() { checks_passed=$((checks_passed + 1)); printf '    PASS  %s\n' "$*"; }
fail() {
  if in_github; then printf '::error title=Container smoke test::%s\n' "$*"; fi
  printf '    FAIL  %s\n' "$*" >&2
  exit 1
}
# Tell GitHub Actions to replace a secret value with *** wherever it might appear in the log.
mask() { if in_github; then printf '::add-mask::%s\n' "$1"; fi; }
random_hex() { od -An -tx1 -N"$1" /dev/urandom | tr -d ' \n'; }
uuid4() {
  local h
  h="$(random_hex 16)"
  printf '%s-%s-4%s-%x%s-%s' "${h:0:8}" "${h:8:4}" "${h:13:3}" $(((16#${h:16:1} & 3) | 8)) "${h:17:3}" "${h:20:12}"
}
# Native Windows programs (docker.exe, curl.exe from Git Bash) need Windows paths; Linux needs none.
host_path() { if command -v cygpath >/dev/null 2>&1; then cygpath -m "$1"; else printf '%s' "$1"; fi; }
# First string value of a JSON field in a file (the backend answers compact, single-line JSON).
json_string() { sed -n "s/.*\"$1\"[[:space:]]*:[[:space:]]*\"\([^\"]*\)\".*/\1/p" "$2" | head -n 1; }
json_number() { sed -n "s/.*\"$1\"[[:space:]]*:[[:space:]]*\([0-9][0-9]*\).*/\1/p" "$2" | head -n 1; }

project="capsuleai-smoke-$(random_hex 4)"
readonly project
work_dir="$(mktemp -d)"
readonly work_dir
readonly body_file="$work_dir/response.body"
readonly auth_header_file="$work_dir/authorization.header"
readonly heic_container="$project-heic-fixture"

compose() {
  docker compose --project-name "$project" --file "$(host_path "$compose_file")" \
    --env-file "$(host_path "$work_dir/smoke.env")" "$@"
}

cleanup() {
  local status=$?
  trap - EXIT
  if [ "$status" -ne 0 ] && [ -f "$work_dir/smoke.env" ]; then
    in_github && echo "::group::Diagnostics: containers and recent logs of $project"
    compose ps --all || true
    compose logs --no-color --tail 150 || true
    in_github && echo "::endgroup::"
  fi
  step "Cleaning up $project (only resources this run created)"
  if [ -f "$work_dir/smoke.env" ]; then
    compose down --volumes --remove-orphans --timeout 45 >/dev/null 2>&1 || true
  fi
  docker rm --force "$heic_container" >/dev/null 2>&1 || true
  rm -rf "$work_dir"
  if [ "$status" -eq 0 ]; then
    printf '\nSMOKE TEST PASSED: %d checks in %ds for %s\n' "$checks_passed" "$(($(date +%s) - started_at))" "$IMAGE"
  else
    printf '\nSMOKE TEST FAILED (exit %d) for %s\n' "$status" "$IMAGE" >&2
  fi
  exit "$status"
}
trap cleanup EXIT
trap 'exit 130' INT TERM

# request METHOD PATH [JSON-BODY] -> sets $status (HTTP status code); writes the body to $body_file.
# Bodies (which contain passwords) go through stdin and the token through a header file, so neither
# appears in any process's command line.
request() {
  local method="$1" path="$2" json="${3-}"
  local -a args=(--silent --show-error --max-time 60 --request "$method"
    --output "$(host_path "$body_file")" --write-out '%{http_code}')
  if [ -s "$auth_header_file" ]; then args+=(--header "@$(host_path "$auth_header_file")"); fi
  if [ -n "$json" ]; then
    status="$(printf '%s' "$json" | curl "${args[@]}" --header 'Content-Type: application/json' \
      --data-binary @- "$base_url$path")" || fail "$method $path: no HTTP response (curl exit $?)"
  else
    status="$(curl "${args[@]}" "$base_url$path")" || fail "$method $path: no HTTP response (curl exit $?)"
  fi
}
expect_status() {
  if [ "$status" != "$1" ]; then
    printf '    response body: %s\n' "$(head -c 600 "$body_file" 2>/dev/null)" >&2
    fail "$2: expected HTTP $1, got $status"
  fi
}

# ----------------------------------------------------------------------------------- preconditions

step "Checking prerequisites"
command -v docker >/dev/null || fail "docker is not installed or not on PATH"
command -v curl >/dev/null || fail "curl is not installed or not on PATH"
docker compose version >/dev/null 2>&1 || fail "Docker Compose v2 ('docker compose') is not available"
[ -f "$compose_file" ] || fail "Compose file not found: $compose_file"
case "$IMAGE" in
  *@*) fail "Pass the image as name:tag (digests are not supported by this script): $IMAGE" ;;
esac
image_name="${IMAGE%:*}"
image_tag="${IMAGE##*:}"
if [ "$image_name" = "$IMAGE" ] || [[ "$image_tag" == */* ]]; then
  fail "Pass the image with an explicit tag, for example capsuleai-backend:local (got $IMAGE)"
fi
docker image inspect "$IMAGE" >/dev/null 2>&1 || fail "Image $IMAGE does not exist locally; build it first"
pass "docker, curl, Compose v2 and image $IMAGE are available (project $project)"

# ------------------------------------------------------------------------------- static image checks

step "Inspecting the image"
image_user="$(docker image inspect --format '{{.Config.User}}' "$IMAGE")"
case "$image_user" in
  "" | root | 0 | 0:* | root:*) fail "Image runs as root (USER is '${image_user:-unset}')" ;;
esac
pass "Image USER is $image_user (not root)"

# No pipes around the tool calls: sh has no pipefail, so "tool | head" would hide a missing tool.
tool_report="$(docker run --rm --network none --entrypoint sh "$IMAGE" -c '
  set -e
  decoder_version="$("$CAPSULE_HEIF_DECODER" --version)"
  info_version="$(heif-info --version)"
  printf "uid=%s %s=%s heif-info=%s" "$(id -u)" "$CAPSULE_HEIF_DECODER" \
    "$(printf "%s\n" "$decoder_version" | head -n 1)" "$(printf "%s\n" "$info_version" | head -n 1)"' 2>&1)" ||
  fail "libheif tools do not run inside the image: ${tool_report//$'\n'/; }"
case "$tool_report" in uid=0\ *) fail "Container processes run as uid 0" ;; esac
pass "libheif decoder and heif-info run inside the image ($tool_report)"

# --------------------------------------------------------------------------- HEIC test fixture

heic_file="$work_dir/smoke.heic"
if [ "$SKIP_HEIC" = "true" ]; then
  step "Skipping HEIC fixture generation (SMOKE_SKIP_HEIC_UPLOAD=true)"
else
  step "Generating a 640x640 HEIC test photo with heif-enc (throwaway container, image left unchanged)"
  # The fixture is made at test time, like HeifDecodingIT does: a uniform YUV frame encoded by libheif's
  # encoder, which is installed only inside this disposable container (the image has no encoder).
  if ! docker run --name "$heic_container" --user root --entrypoint bash "$IMAGE" -c '
      set -euo pipefail
      apt-get update -qq
      apt-get install -qq --yes --no-install-recommends libheif-plugin-x265 >/dev/null
      { printf "YUV4MPEG2 W640 H640 F25:1 Ip A1:1 C420jpeg\nFRAME\n"
        head -c 409600 /dev/zero | tr "\0" "\120"
        head -c 204800 /dev/zero | tr "\0" "\200"; } > /tmp/smoke.y4m
      heif-enc --quality 60 --output /tmp/smoke.heic /tmp/smoke.y4m
      heif-info /tmp/smoke.heic | head -n 1' >"$work_dir/heic-fixture.log" 2>&1; then
    tail -n 20 "$work_dir/heic-fixture.log" >&2
    fail "Could not generate the HEIC fixture (needs access to Ubuntu's package archive)"
  fi
  docker cp "$heic_container:/tmp/smoke.heic" "$(host_path "$heic_file")" >/dev/null
  docker rm --force "$heic_container" >/dev/null
  [ -s "$heic_file" ] || fail "HEIC fixture is empty"
  pass "HEIC fixture created ($(wc -c <"$heic_file" | tr -d ' ') bytes)"
fi

# ------------------------------------------------------------------------------------- start stack

step "Starting the teammate Compose stack with $IMAGE"
# Run-specific secrets: random, masked, exported only to the docker compose process.
POSTGRES_PASSWORD="$(random_hex 24)"
CAPSULE_JWT_SIGNING_SECRET="$(head -c 48 /dev/urandom | base64 | tr -d '\n')"
mask "$POSTGRES_PASSWORD"
mask "$CAPSULE_JWT_SIGNING_SECRET"
export POSTGRES_PASSWORD CAPSULE_JWT_SIGNING_SECRET

# Non-secret settings. Passing this file also stops Compose from reading a developer's ops/teammate/.env.
# Port 0 = Docker picks a free port, so the test never collides with services already running.
cat >"$work_dir/smoke.env" <<EOF
CAPSULEAI_BACKEND_IMAGE=$image_name
CAPSULEAI_BACKEND_TAG=$image_tag
POSTGRES_DB=capsuleai
POSTGRES_USER=capsuleai
BACKEND_BIND_ADDRESS=127.0.0.1
BACKEND_HOST_PORT=0
MAILPIT_UI_HOST_PORT=0
POSTGRES_HOST_PORT=0
CAPSULE_CORS_ALLOWED_ORIGINS=https://editor.swagger.io
CAPSULE_PASSWORD_RESET_LINK=capsuleai://reset-password
CAPSULE_WEATHER_ENABLED=false
EOF
# Variables already set in the caller's shell would win over the file; clear the ones the stack reads.
unset CAPSULEAI_BACKEND_IMAGE CAPSULEAI_BACKEND_TAG POSTGRES_DB POSTGRES_USER BACKEND_BIND_ADDRESS \
  BACKEND_HOST_PORT MAILPIT_UI_HOST_PORT POSTGRES_HOST_PORT CAPSULE_CORS_ALLOWED_ORIGINS \
  CAPSULE_PASSWORD_RESET_LINK CAPSULE_WEATHER_ENABLED

compose config --quiet || fail "ops/teammate/compose.yaml is invalid"
up_started=$(date +%s)
# --wait returns when every service is running and every health check passes (the backend's HEALTHCHECK
# answers only after Spring Boot has started and Flyway has migrated); it fails if a container exits.
if ! compose up --detach --quiet-pull --wait --wait-timeout "$STARTUP_TIMEOUT"; then
  fail "The stack did not become healthy within ${STARTUP_TIMEOUT}s"
fi
backend_container="$(compose ps --quiet backend)"
[ -n "$backend_container" ] || fail "Backend container not found"
health="$(docker inspect --format '{{.State.Health.Status}}' "$backend_container")"
[ "$health" = "healthy" ] || fail "Backend health is '$health', expected 'healthy'"
pass "Stack is up and the backend is healthy after $(($(date +%s) - up_started))s"

backend_address="$(compose port backend 8080 | head -n 1)"
mailpit_address="$(compose port mailpit 8025 | head -n 1)"
[ -n "$backend_address" ] && [ -n "$mailpit_address" ] || fail "Could not discover published ports"
base_url="http://${backend_address/0.0.0.0/127.0.0.1}"
mailpit_url="http://${mailpit_address/0.0.0.0/127.0.0.1}"
# The container's own health check calls 127.0.0.1 from inside the container, so it passes even when the
# application listens only on the container's loopback interface. Only a request from outside, through the
# published port, proves that SERVER_ADDRESS=0.0.0.0 is in effect.
reachability="$(curl --silent --max-time 10 --output "$(host_path "$body_file")" --write-out '%{http_code}' \
  "$base_url/")" ||
  fail "No HTTP answer from $base_url through Docker port forwarding (curl exit $?). The application probably listens on 127.0.0.1 inside the container: check that SERVER_ADDRESS=0.0.0.0 is set in the image."
pass "Backend answers HTTP $reachability at $base_url through Docker port forwarding (listens on 0.0.0.0 inside)"

# Not "compose logs | grep -q": with pipefail, grep -q stopping early can fail the whole pipeline.
if grep -q 'The following 1 profile is active: "local"' <<<"$(compose logs --no-color backend 2>/dev/null)"; then
  pass "Spring profile 'local' is active"
else
  fail "Backend log does not show the 'local' profile as active"
fi

# ------------------------------------------------------------------------------------------ Flyway

step "Verifying Flyway migrations in PostgreSQL"
history="$(compose exec -T postgres sh -c 'psql -U "$POSTGRES_USER" -d "$POSTGRES_DB" -tA -c \
  "SELECT count(*) FILTER (WHERE success) || '"'"'|'"'"' || count(*) FILTER (WHERE NOT success)
   FROM flyway_schema_history WHERE version IS NOT NULL"')" || fail "Could not query flyway_schema_history"
history="${history//[$'\r\n ']/}"
applied="${history%%|*}"
failed="${history##*|}"
[ "$failed" = "0" ] || fail "Flyway history contains $failed failed migration(s)"
if [ -d "$migration_dir" ]; then
  expected="$(find "$migration_dir" -maxdepth 1 -name 'V*__*.sql' | wc -l | tr -d ' ')"
  [ "$applied" = "$expected" ] || fail "Flyway applied $applied migrations, the source tree has $expected"
  pass "All $applied versioned migrations applied successfully, none failed"
else
  [ "${applied:-0}" -gt 0 ] || fail "No Flyway migrations were applied"
  pass "$applied versioned migrations applied successfully (source tree not available to compare)"
fi

# ------------------------------------------------------------------------------------- API checks

step "Checking authentication and protected endpoints"
request GET /api/v1/wardrobe/garments
expect_status 401 "Anonymous wardrobe request"
grep -q '"AUTHENTICATION_REQUIRED"' "$body_file" || fail "401 body lacks code AUTHENTICATION_REQUIRED"
pass "Anonymous GET /api/v1/wardrobe/garments -> 401 AUTHENTICATION_REQUIRED"

email="smoke-$(random_hex 6)@capsuleai.test"
password="Smoke-$(random_hex 16)"
mask "$password"
request POST /api/v1/auth/registrations \
  "{\"email\":\"$email\",\"password\":\"$password\",\"confirmPassword\":\"$password\",\"displayName\":\"Smoke Test\"}"
expect_status 201 "Registration"
pass "POST /api/v1/auth/registrations -> 201 (temporary account $email)"

request POST /api/v1/auth/login "{\"email\":\"$email\",\"password\":\"$password\"}"
expect_status 200 "Login"
access_token="$(json_string accessToken "$body_file")"
[ -n "$access_token" ] || fail "Login response contains no accessToken"
mask "$access_token"
[ "$(json_string tokenType "$body_file")" = "Bearer" ] || fail "Login tokenType is not Bearer"
(umask 077 && printf 'Authorization: Bearer %s' "$access_token" >"$auth_header_file")
: >"$body_file"
pass "POST /api/v1/auth/login -> 200 with a Bearer access token (not shown)"

request GET /api/v1/wardrobe/garments
expect_status 200 "Authenticated wardrobe request"
[ "$(json_string resultState "$body_file")" = "EMPTY_WARDROBE" ] || fail "New account's wardrobe is not EMPTY_WARDROBE"
pass "Authenticated GET /api/v1/wardrobe/garments -> 200 EMPTY_WARDROBE"

photo_field=""
if [ "$SKIP_HEIC" != "true" ]; then
  step "Checking HEIC photo processing (libheif in the container) and S3Mock storage"
  result="$(curl --silent --show-error --max-time 90 --request POST \
    --header "@$(host_path "$auth_header_file")" --header "Idempotency-Key: $(uuid4)" \
    --form "photo=@$(host_path "$heic_file");type=image/heic" \
    --output "$(host_path "$body_file")" --write-out '%{http_code}' "$base_url/api/v1/wardrobe/photo-uploads")" ||
    fail "HEIC photo upload: no HTTP response (curl exit $?)"
  status="$result"
  expect_status 201 "HEIC photo upload"
  [ "$(json_string status "$body_file")" = "READY" ] || fail "Staged photo is not READY: $(head -c 300 "$body_file")"
  photo_upload_id="$(json_string id "$body_file")"
  [ -n "$photo_upload_id" ] || fail "Photo upload response contains no id"
  pass "POST /api/v1/wardrobe/photo-uploads (HEIC) -> 201 READY"

  result="$(curl --silent --show-error --max-time 60 --header "@$(host_path "$auth_header_file")" \
    --header 'Accept: image/jpeg, application/problem+json' --output "$(host_path "$work_dir/photo.jpg")" \
    --write-out '%{http_code} %{content_type}' "$base_url/api/v1/wardrobe/photo-uploads/$photo_upload_id/content")" ||
    fail "Reading the staged photo: no HTTP response (curl exit $?)"
  [ "${result%% *}" = "200" ] || fail "Reading the staged photo returned HTTP ${result%% *}"
  case "${result#* }" in image/jpeg*) ;; *) fail "Staged photo content type is '${result#* }'" ;; esac
  [ "$(od -An -tx1 -N3 "$work_dir/photo.jpg" | tr -d ' \n')" = "ffd8ff" ] || fail "Staged photo is not a JPEG"
  pass "GET .../photo-uploads/{id}/content -> 200 image/jpeg (decoded, normalized, read back from S3Mock)"
  photo_field=",\"photoUploadId\":\"$photo_upload_id\""
fi

step "Checking a database write through a protected business endpoint"
idempotency_key="$(uuid4)"
garment_json="{\"confirmed\":true,\"category\":\"TOPS\",\"color\":\"BLACK\"$photo_field}"
result="$(printf '%s' "$garment_json" | curl --silent --show-error --max-time 60 --request POST \
  --header "@$(host_path "$auth_header_file")" --header "Idempotency-Key: $idempotency_key" \
  --header 'Content-Type: application/json' --data-binary @- \
  --output "$(host_path "$body_file")" --write-out '%{http_code}' "$base_url/api/v1/wardrobe/garments")" ||
  fail "Garment creation: no HTTP response (curl exit $?)"
status="$result"
expect_status 201 "Garment creation"
pass "POST /api/v1/wardrobe/garments -> 201${photo_field:+ (with the HEIC photo attached)}"

request GET /api/v1/wardrobe/garments
expect_status 200 "Wardrobe after creation"
[ "$(json_string resultState "$body_file")" = "HAS_RESULTS" ] || fail "Wardrobe does not list the new garment"
pass "GET /api/v1/wardrobe/garments -> 200 HAS_RESULTS (the garment was persisted)"

step "Checking password-reset email delivery to Mailpit (SMTP inside the Compose network)"
: >"$auth_header_file"
request POST /api/v1/auth/password-reset/request "{\"email\":\"$email\"}"
expect_status 202 "Password-reset request"
delivered=0
for _ in $(seq 1 30); do
  curl --silent --max-time 10 --output "$(host_path "$body_file")" \
    "$mailpit_url/api/v1/search?query=$(printf 'to:%s' "$email" | sed 's/@/%40/')" || true
  if [ "$(json_number messages_count "$body_file")" -ge 1 ] 2>/dev/null; then delivered=1; break; fi
  sleep 1
done
[ "$delivered" = "1" ] || fail "No password-reset email for $email arrived in Mailpit within 30s"
pass "Password-reset email for $email arrived in Mailpit"

# --------------------------------------------------------------------------------- graceful stop

step "Checking graceful shutdown"
stop_started=$(date +%s)
compose stop backend >/dev/null 2>&1 || fail "docker compose stop backend failed"
exit_code="$(docker inspect --format '{{.State.ExitCode}}' "$backend_container")"
case "$exit_code" in
  143 | 0) pass "Backend stopped on SIGTERM in $(($(date +%s) - stop_started))s with exit code $exit_code (graceful)" ;;
  137) fail "Backend was force-killed (exit 137): it did not shut down within the stop grace period" ;;
  *) fail "Backend exited with unexpected code $exit_code" ;;
esac
