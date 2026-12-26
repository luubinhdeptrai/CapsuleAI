# 02 — Implementation Walkthrough

> **Goal:** understand every CI/CD file in this repository well enough to modify it safely.
> **Prerequisite:** [01 Fundamentals](01_CI_CD_Fundamentals_and_Architecture.md).
> Code excerpts are copied from the actual files; `…` marks omitted lines.

## Table of contents

1. [Map of the files](#1-map-of-the-files)
2. [Where each command runs](#2-where-each-command-runs)
3. [The workflow: `.github/workflows/backend-ci.yml`](#3-the-workflow-githubworkflowsbackend-ciyml)
4. [GitHub Actions YAML keywords used](#4-github-actions-yaml-keywords-used)
5. [The Dockerfile: `backend/Dockerfile`](#5-the-dockerfile-backenddockerfile)
6. [The build context: `backend/.dockerignore`](#6-the-build-context-backenddockerignore)
7. [The smoke test: `ops/ci/container-smoke-test.sh`](#7-the-smoke-test-opscicontainer-smoke-testsh)
8. [The teammate stack: `ops/teammate/`](#8-the-teammate-stack-opsteammate)
9. [Configuration flow](#9-configuration-flow)
10. [Other modified files](#10-other-modified-files)
11. [Design decisions and alternatives](#11-design-decisions-and-alternatives)
12. [Review questions](#12-review-questions)
13. [Key takeaways](#13-key-takeaways)

---

## 1. Map of the files

★★★★★ — Essential.

| Path | New / changed | Purpose | Read or executed by |
| --- | --- | --- | --- |
| `.github/workflows/backend-ci.yml` | Changed | Pipeline: `verify` → `image` → `publish` | GitHub Actions |
| `backend/Dockerfile` | New | Turns the verified JAR into a runtime image | Docker (BuildKit) on the runner or your PC |
| `backend/.dockerignore` | New | Allowlist: only the JAR enters the build context | Docker build |
| `ops/ci/container-smoke-test.sh` | New | 18 checks against the running image | `image` job; you, locally |
| `ops/teammate/compose.yaml` | New | Backend + PostgreSQL + Mailpit + S3Mock | Docker Compose (teammate, smoke test) |
| `ops/teammate/.env.example` | New | Template for the teammate's private `.env` | `capsuleai.ps1 init`, humans |
| `ops/teammate/capsuleai.ps1` | New | Friendly commands around `docker compose` | Teammate (Windows PowerShell 5.1+) |
| `ops/teammate/README.md` | New | Short teammate guide | Teammate |
| `.gitattributes` | Changed | `*.sh` always LF line endings | Git |
| `backend/README.md` | Changed | Section 13 describes the new pipeline | Humans |
| `docs/engineering/ci-cd/*.md` | New | This documentation | Humans |

**Version-controlled vs. other files**

| Kind | Examples |
| --- | --- |
| Version-controlled (in Git) | Everything in the table above |
| Generated (never commit) | `backend/target/` (JAR, reports), Docker images, artifacts |
| Temporary | Smoke-test project `capsuleai-smoke-<random>` and its files, deleted at the end of each run |
| Private (Git-ignored) | Root `.env`, `ops/teammate/.env` |
| Downloaded from external services | Base image and service images (Docker Hub), GitHub Actions (GitHub), Maven dependencies (Maven Central), Ubuntu packages (Ubuntu archive) |

## 2. Where each command runs

★★★★☆ — Very important.

| Place | What runs there |
| --- | --- |
| **Your Windows computer** (PowerShell, VS Code) | `mvnw.cmd clean verify`, `docker build`, `docker compose`, Git |
| **Your WSL / Git Bash** | `bash ops/ci/container-smoke-test.sh …` (needs bash) |
| **GitHub Actions runner** (Ubuntu 24.04 VM) | Every workflow `run:` step; `pwsh` for the report guard, `bash` elsewhere |
| **Docker build environment** (BuildKit) | Dockerfile `RUN` instructions such as `apt-get install` |
| **Running Docker container** | `java -jar …` (the backend), health checks, `psql` via `docker compose exec` |
| **Teammate's computer** | `capsuleai.ps1`, `docker login`, `docker compose pull/up` |

---

## 3. The workflow: `.github/workflows/backend-ci.yml`

★★★★★ — Essential.

- **Purpose:** defines *when* the pipeline runs and *what* each job does.
- **Who executes it:** GitHub Actions, reading the file **from the commit being tested**. A pull request that changes the workflow is tested with its own changed version.
- **Interacts with:** `backend/` (Maven), `backend/Dockerfile`, `ops/ci/container-smoke-test.sh`, `ops/teammate/compose.yaml`, GHCR.

### 3.1 Triggers, permissions, concurrency

```yaml
name: Backend CI/CD

on:
  push:
    branches: [main]
  pull_request:
    # Any sprint integration branch (sprint_01_security, sprint_05, ...) without editing this file each sprint.
    branches: [main, "sprint_*"]

permissions:
  contents: read

concurrency:
  group: ${{ github.workflow }}-${{ github.event.pull_request.number || github.run_id }}
  cancel-in-progress: ${{ github.event_name == 'pull_request' }}

env:
  CANDIDATE_IMAGE: capsuleai-backend:candidate
```

| Line | Meaning | Decision |
| --- | --- | --- |
| `name: Backend CI/CD` | Name shown on the Actions tab | Renamed from "Backend verification" (older sprint guides use the old name). Required status checks use **job** names (`verify`, `Build and smoke-test image`), which this rename does not affect |
| `push: branches: [main]` | Run after every push to `main` (e.g. a merge) | Only `main` pushes can publish |
| `pull_request: branches: [main, "sprint_*"]` | Run for pull requests **targeting** these branches | `sprint_*` replaces the old fixed list (`sprint_02..04`), so `sprint_05` and later work without edits. Quotes are required because `*` is special in YAML |
| No `push` for other branches | A pushed feature branch alone does not run CI; its pull request does | Avoids two runs (push + pull_request) for the same commit |
| `permissions: contents: read` | Default for all jobs: read the code, nothing else | Least privilege |
| `concurrency.group` | Runs in the same group wait for/cancel each other | Pull request: group per PR number → a new push cancels the old run. Push: group per `run_id` → unique, never cancelled |
| `env.CANDIDATE_IMAGE` | Workflow-wide variable | Local-only image name inside a job |

### 3.2 Job `verify` (existing, preserved)

All existing verification is unchanged: checkout, Temurin 21 with Maven cache, Docker check, libheif installation, `bash ./mvnw --batch-mode --no-transfer-progress clean verify` with `CAPSULEAI_REQUIRE_HEIF=true`, the guard requiring 139 named test reports (each with a minimum test count and zero failures, errors and skips, including `HeifDecodingIT` with at least 5 tests), and report upload (`if: always()`). Changes:

1. Action references pinned to commit SHAs (same major versions).
2. `timeout-minutes` 15 → 20: the full suite took ~12 minutes locally; 15 left too little headroom on hosted runners. This does not weaken any check.
3. Two new steps at the end hand the JAR to the next job:

```yaml
      # Build once, promote the same artifact: the image job uses this exact JAR instead of building again.
      - name: Require exactly one verified executable JAR
        run: |
          $jars = @(Get-ChildItem -LiteralPath 'target' -File |
            Where-Object { $_.Name -like 'capsuleai-backend-*.jar' })
          if ($jars.Count -ne 1) {
            throw "Expected exactly one target/capsuleai-backend-*.jar, found $($jars.Count)"
          }
          …
      - name: Hand the verified JAR to the image job
        uses: actions/upload-artifact@cf430e030ddbb5b0abf93d22962f4752f3646cd9 # v7.0.2
        with:
          name: backend-executable-jar
          path: backend/target/capsuleai-backend-*.jar
          if-no-files-found: error
          retention-days: 1
```

- The steps run only if **everything before them passed** (no `if: always()`), so a JAR from a failed build is never handed on.
- `capsuleai-backend-*.jar` does not match `…jar.original`, so only the executable JAR is uploaded.
- The job keeps `shell: pwsh` and `working-directory: backend` from its `defaults:`. `upload-artifact` paths are relative to the repository root, not the working directory.

### 3.3 Job `image`

```yaml
  image:
    name: Build and smoke-test image
    needs: verify
    runs-on: ubuntu-24.04
    timeout-minutes: 20
    defaults:
      run:
        shell: bash
    outputs:
      image-id: ${{ steps.build.outputs.image-id }}
    steps:
      - uses: actions/checkout@… # v7.0.1
      - name: Download the verified JAR
        uses: actions/download-artifact@… # v8.0.2
        with:
          name: backend-executable-jar
          path: backend/target
      - name: Build the image from the verified JAR
        id: build
        run: |
          docker build \
            --pull \
            --provenance=false \
            --file backend/Dockerfile \
            --tag "$CANDIDATE_IMAGE" \
            --label "org.opencontainers.image.source=$GITHUB_SERVER_URL/$GITHUB_REPOSITORY" \
            --label "org.opencontainers.image.url=$GITHUB_SERVER_URL/$GITHUB_REPOSITORY" \
            --label "org.opencontainers.image.revision=$GITHUB_SHA" \
            --label "org.opencontainers.image.version=sha-$GITHUB_SHA" \
            --label "org.opencontainers.image.created=$(date -u +%Y-%m-%dT%H:%M:%SZ)" \
            backend
          image_id="$(docker image inspect --format '{{.Id}}' "$CANDIDATE_IMAGE")"
          echo "image-id=$image_id" >> "$GITHUB_OUTPUT"
      - name: Smoke-test the image with the teammate Compose stack
        run: bash ops/ci/container-smoke-test.sh "$CANDIDATE_IMAGE"
      …
      - name: Save the verified image for the publish job
        if: github.event_name == 'push' && github.ref == 'refs/heads/main' && !github.event.repository.fork
        run: docker save --output "$RUNNER_TEMP/capsuleai-backend-image.tar" "$CANDIDATE_IMAGE"
      - name: Hand the verified image to the publish job
        if: …same condition…
        uses: actions/upload-artifact@… # v7.0.2
        with:
          name: capsuleai-backend-image
          …
          retention-days: 1
```

| Element | Why |
| --- | --- |
| `needs: verify` | Never builds an image from code that failed tests |
| Checkout | Needed for the Dockerfile, smoke script and teammate Compose file; no Java is compiled |
| `--pull` | Always start from the newest `eclipse-temurin:21-jre-noble` (security fixes) |
| `--provenance=false` | Keeps one plain single-platform image that survives `docker save`/`load` with the same ID and avoids an extra "unknown/unknown" entry in GHCR's platform list |
| `--label …source` | GHCR uses `org.opencontainers.image.source` to connect the package to the repository |
| `--label …revision/version/created` | Lets anyone find the exact commit and build time with `docker image inspect` |
| Build context `backend` | The last argument; filtered by `backend/.dockerignore` |
| `$GITHUB_OUTPUT` | How a step publishes a value (`steps.build.outputs.image-id`) |
| `outputs.image-id` | Passes the ID to `publish` through `needs.image.outputs.image-id` |
| Save/upload only on `main` | Pull requests do not need the 140 MB tar; saves time and storage |

### 3.4 Job `publish`

```yaml
  publish:
    name: Publish image to GHCR
    needs: image
    if: github.event_name == 'push' && github.ref == 'refs/heads/main' && !github.event.repository.fork
    runs-on: ubuntu-24.04
    timeout-minutes: 15
    permissions:
      contents: read
      packages: write
    concurrency:
      group: ghcr-publish-${{ github.repository }}
      cancel-in-progress: false
```

| Element | Why |
| --- | --- |
| `if: … push … main …` | Pull requests, other branches and `workflow_dispatch` never publish |
| `!github.event.repository.fork` | A fork with Actions enabled will not publish to its own namespace by accident |
| `permissions: packages: write` | The only job allowed to push packages |
| Job-level `concurrency` | Only one publication at a time, so the forward-only check cannot race. GitHub keeps at most one *waiting* job per group: a third arrival cancels the older waiting one ([06 Scenario 12](06_Daily_Workflow_and_Version_Management.md#scenario-12--multiple-developers-merge-changes-close-together)) |

Steps:

1. **Checkout with `fetch-depth: 0`:** the full Git history is needed to answer "is commit A an ancestor of commit B?".
2. **Download + load + verify ID:**

   ```bash
   docker load --input "$RUNNER_TEMP/capsuleai-backend-image.tar"
   loaded_id="$(docker image inspect --format '{{.Id}}' "$CANDIDATE_IMAGE")"
   if [ "$loaded_id" != "$EXPECTED_IMAGE_ID" ]; then
     echo "::error::Loaded image $loaded_id is not the smoke-tested image $EXPECTED_IMAGE_ID"
     exit 1
   fi
   ```

   This is the "publish exactly what was tested" guarantee.
3. **Image name:** `echo "IMAGE=ghcr.io/${GITHUB_REPOSITORY_OWNER,,}/capsuleai-backend" >> "$GITHUB_ENV"`. `${VAR,,}` is bash for "lowercase". Registry names must be lowercase, GitHub owner names need not be, and the owner is not hard-coded.
4. **Login:** `docker/login-action` with `username: ${{ github.actor }}` and `password: ${{ secrets.GITHUB_TOKEN }}`. The action also logs out when the job ends.
5. **Push the commit tag** `sha-<full sha>`, then read the digest and the revision label **back from the registry** to confirm what GHCR now serves.
6. **Move `main` forward only:**

   ```bash
   if current="$(docker buildx imagetools inspect "$IMAGE:main" \
       --format '{{ index .Image.Config.Labels "org.opencontainers.image.revision" }}' 2>&1)"; then
     :
   elif grep -qiE 'not found|manifest unknown' <<<"$current"; then
     current=""          # first publication
   else
     exit 1              # registry problem: fail rather than guess
   fi
   move=false
   if [ -z "$current" ] || [ "$current" = "<no value>" ]; then move=true
   elif ! git cat-file -e "$current^{commit}" 2>/dev/null; then move=true   # unknown commit (rewritten history)
   elif git merge-base --is-ancestor "$current" "$GITHUB_SHA"; then move=true
   else echo "::notice::main already points to $current, which is newer …"
   fi
   ```

   Two runs can finish out of order, and someone can re-run an old run. `main` therefore moves only if the commit it points to now is this commit or an **ancestor** of it. This was verified locally against a throwaway registry for all five cases (first publication, newer, older re-run, same-commit re-run, unknown commit).
7. **Summary:** writes the commit, tags, digest, whether `main` moved, and pull commands to `$GITHUB_STEP_SUMMARY` (shown on the run page).

```mermaid
flowchart TD
    push["Push to main"] --> v["verify"]
    v --> i["image: build, smoke test,<br/>docker save, upload artifact"]
    i --> p1["publish: download, docker load"]
    p1 --> idc{"Loaded image ID equals<br/>smoke-tested image ID?"}
    idc -->|"no"| fail(["Fail, nothing pushed"])
    idc -->|"yes"| login["docker login ghcr.io with GITHUB_TOKEN"]
    login --> sha["push sha-COMMIT, read back digest and revision"]
    sha --> anc{"Current main revision is<br/>this commit or an ancestor?"}
    anc -->|"yes or no main yet"| move["push main"]
    anc -->|"no, main is newer"| keep["leave main unchanged"]
    move --> sum["Write run summary"]
    keep --> sum
```

```mermaid
flowchart LR
    subgraph pr["pull_request event"]
        v1["verify"] --> i1["image"]
        i1 -.-> p1["publish: skipped"]
    end
    subgraph main["push to main"]
        v2["verify"] --> i2["image"]
        i2 --> p2["publish"]
    end
```

---

## 4. GitHub Actions YAML keywords used

★★★★☆ — Very important.

| Keyword | Meaning | Example from `backend-ci.yml` |
| --- | --- | --- |
| `name` | Display name of the workflow, job or step | `name: Backend CI/CD`; `name: Publish image to GHCR` |
| `on` | Events that start the workflow | `on: push / pull_request` |
| `push` / `pull_request` | Event types | `push: branches: [main]` |
| `branches` | Branch filter (globs allowed); for `pull_request` it filters the **target** branch | `[main, "sprint_*"]` |
| `permissions` | `GITHUB_TOKEN` scopes (workflow or job level) | `packages: write` in `publish` |
| `jobs` | Map of job IDs to job definitions | `verify`, `image`, `publish` |
| `runs-on` | Runner type | `ubuntu-24.04` |
| `needs` | Jobs that must succeed first; also gives access to their outputs | `needs: image` → `needs.image.outputs.image-id` |
| `if` | Condition; the job/step is skipped when false | `if: github.event_name == 'push' && …` |
| `steps` | Ordered list of steps in a job | — |
| `uses` | Run a published action | `uses: docker/login-action@8aa58… # v4.8.0` |
| `run` | Run shell commands | `run: bash ops/ci/container-smoke-test.sh "$CANDIDATE_IMAGE"` |
| `with` | Inputs for an action | `with: registry: ghcr.io` |
| `env` | Environment variables (workflow, job or step level) | `env: EXPECTED_IMAGE_ID: ${{ needs.image.outputs.image-id }}` |
| `shell` | Interpreter for `run` | `pwsh` (verify), `bash` (image, publish) |
| `working-directory` | Directory for `run` steps | `backend` in `verify` |
| `timeout-minutes` | Cancel a job that runs too long | `20`, `20`, `15` |
| `concurrency` | Limit simultaneous runs in a group | Workflow level and in `publish` |
| `outputs` | Values a job exposes to dependent jobs | `image-id` |
| `defaults.run` | Default `shell`/`working-directory` for all `run` steps of a job | — |
| `id` | Step identifier for `steps.<id>.outputs` | `id: build`, `id: commit-tag` |

**Expressions and contexts.** `${{ … }}` is evaluated by GitHub, not by the shell. Contexts used: `github` (`github.sha`, `github.ref`, `github.event_name`, `github.event.repository.fork`, `github.actor`, `github.repository`), `secrets` (`secrets.GITHUB_TOKEN`), `steps`, `needs`, `runner` (`runner.temp`).

**Default environment variables** (set by GitHub inside every step, readable by the shell): `GITHUB_SHA`, `GITHUB_REF`, `GITHUB_EVENT_NAME`, `GITHUB_REPOSITORY`, `GITHUB_REPOSITORY_OWNER`, `GITHUB_SERVER_URL`, `RUNNER_TEMP`, `GITHUB_ACTIONS=true`, and the special files `GITHUB_OUTPUT`, `GITHUB_ENV`, `GITHUB_STEP_SUMMARY`.

> **Tip:** inside `run:` scripts prefer `$GITHUB_SHA` (shell variable) to `${{ github.sha }}` (text substitution). Substituting untrusted values such as pull request titles into scripts is a known injection risk; this workflow only substitutes trusted values.

**Workflow commands** printed by scripts: `::error::message`, `::warning::`, `::notice::` (annotations on the run page), `::group::`/`::endgroup::` (collapsible log sections), `::add-mask::value` (replace a value with `***` in logs).

---

## 5. The Dockerfile: `backend/Dockerfile`

★★★★★ — Essential.

- **Purpose:** describes the runtime image. **Used by:** `docker build` on the runner and on your computer.
- **Design:** single stage, packages the **already verified** JAR; never compiles Java.

| Instruction (excerpt) | Explanation |
| --- | --- |
| `# syntax=docker/dockerfile:1` | Use the current stable Dockerfile syntax (needed for `COPY --chmod`, `--start-interval`) |
| `FROM eclipse-temurin:21-jre-noble` | Maintained Java 21 **JRE** (no compiler) on Ubuntu 24.04, the same OS as the CI runner, so libheif matches the tested version (1.17.6) |
| `RUN apt-get update && apt-get install --yes --no-install-recommends libheif-examples libheif-plugin-libde265 && rm -rf /var/lib/apt/lists/* && heif-info --version && heif-convert --version` | Installs the HEIF lister/decoder and the HEVC decoder plugin; removes package lists to save space; fails the build if a tool is missing. No encoder is installed. Package versions are not pinned (see the comment and §11) |
| `ENV CAPSULE_HEIF_DECODER=heif-convert CAPSULE_HEIF_INFO=heif-info` | On Ubuntu 24.04 the decoder is called `heif-convert` (`heif-dec` from libheif 1.18), exactly what CI detects |
| `ENV SERVER_ADDRESS=0.0.0.0` | **The key container override.** `application.properties` binds `127.0.0.1`. Inside a container that means "only from inside the container", so port publishing could never reach the app. Spring Boot maps `SERVER_ADDRESS` to `server.address`; environment variables override `application.properties`. Host runs are unchanged |
| `RUN groupadd --gid 10001 capsuleai && useradd --uid 10001 … --shell /usr/sbin/nologin capsuleai` | A dedicated unprivileged account |
| `WORKDIR /app` | Working directory (root-owned) |
| `COPY --chmod=0444 target/capsuleai-backend-*.jar /app/capsuleai-backend.jar` | The verified JAR, read-only; exactly one JAR must match |
| `LABEL org.opencontainers.image.title=… version="local-build" …` | Static OCI metadata; CI overrides `version` and adds source/revision/created. `version` is set because Ubuntu's base image would otherwise leak `24.04` |
| `USER 10001:10001` | The process runs as non-root |
| `EXPOSE 8080` | Documentation of the listening port (does not publish it) |
| `HEALTHCHECK … CMD ["sh","-c","curl --silent --output /dev/null --max-time 4 \"http://127.0.0.1:${SERVER_PORT:-8080}/\" \|\| exit 1"]` | No health endpoint exists; any HTTP answer (normally `401`) means Tomcat is serving, which happens only after Flyway and the application context started. `--start-interval=2s` makes "healthy" visible quickly during startup |
| `ENTRYPOINT ["java", "-jar", "/app/capsuleai-backend.jar"]` | Exec form: `java` is PID 1 and receives `SIGTERM` directly, so Spring Boot's default graceful shutdown runs (verified: exit code 143) |

**Potential mistakes:** shell-form `ENTRYPOINT java -jar …` (a shell becomes PID 1 and may not forward `SIGTERM`); copying `*.jar` (would also need to exclude `.original`); removing `SERVER_ADDRESS`; adding secrets as `ENV` or `ARG` (they stay readable in the image).

**How to modify safely:** change the base image only to another `21-jre` variant on the same Ubuntu release, or update `CAPSULE_HEIF_DECODER` together with the OS (libheif ≥ 1.18 → `heif-dec`). Then rebuild and run the smoke test (it checks the user, libheif, HEIC decoding and graceful shutdown).

---

## 6. The build context: `backend/.dockerignore`

★★★★☆ — Very important.

**Build context** = the set of files the Docker client sends to the builder. `docker build … backend` makes `backend/` the context; `COPY` can only see files inside it. **`.dockerignore`** filters the context *before* it is sent.

```text
**
!target/capsuleai-backend-*.jar
```

| Without `.dockerignore` | With this allowlist |
| --- | --- |
| Context = all of `backend/` (sources, `target/` with ~7 MB of reports, `capsuleai.log`, IDE files, possibly a stray `.env`) | Context = one ~41 MB JAR |
| A careless `COPY . .` could put source or secrets into the image | Nothing else *can* be copied |
| Any changed file invalidates the build cache | Only a changed JAR rebuilds the JAR layer |

The root `.git`, `.github`, `.env`, `docs/` and the developer `compose.yaml` are outside `backend/` and therefore never in the context at all. Verified: the image's `/app` contains only `capsuleai-backend.jar`, and `.jar.original` is excluded.

---

## 7. The smoke test: `ops/ci/container-smoke-test.sh`

★★★★★ — Essential.

- **Purpose:** prove that the image works **as a container with its real neighbours**, before publication.
- **Executed by:** the `image` job (`bash ops/ci/container-smoke-test.sh "$CANDIDATE_IMAGE"`) and by you locally (Git Bash or WSL).
- **Key idea:** it runs the **teammate's own `compose.yaml`** with the candidate image, so CI also tests the file your teammate uses.

### 7.1 The 18 checks

| # | Check | What a failure would mean |
| --- | --- | --- |
| 1 | docker, curl, Compose v2, image exist | Environment problem |
| 2 | Image `USER` is not root | Dockerfile lost `USER` |
| 3 | `heif-convert`/`heif-info` run inside the image (no pipes, so a missing tool fails) | libheif missing or misnamed |
| 4 | HEIC fixture generated with `heif-enc` in a **throwaway** container (image unchanged) | No network to Ubuntu archive |
| 5 | Stack becomes healthy (`docker compose up --wait`) | Startup failure: configuration, database, Flyway |
| 6 | Backend answers HTTP **from outside** through the published port | `SERVER_ADDRESS` missing (the in-container health check cannot detect this) |
| 7 | Log shows profile `local` active | Wrong Spring profile |
| 8 | All 15 migration files applied, none failed (`flyway_schema_history`) | Migration problem |
| 9 | Anonymous `GET /api/v1/wardrobe/garments` → `401 AUTHENTICATION_REQUIRED` | Security chain broken |
| 10 | Register a random account → `201` | Identity/database broken |
| 11 | Log in → `200` with a Bearer access token | JWT signing broken |
| 12 | Authenticated wardrobe → `200 EMPTY_WARDROBE` | Token validation/session authority broken |
| 13 | Upload the HEIC photo → `201 READY` | libheif decoding or S3Mock storage broken |
| 14 | Read it back → `200 image/jpeg`, JPEG magic bytes | Storage read path broken |
| 15 | Create a garment with the photo → `201` | Database write broken |
| 16 | Wardrobe → `200 HAS_RESULTS` | Persistence broken |
| 17 | Password-reset request → email arrives in Mailpit | SMTP configuration broken |
| 18 | `docker compose stop backend` → exit code 143 (not 137) | No graceful shutdown |

### 7.2 Safety and secrets

```bash
project="capsuleai-smoke-$(random_hex 4)"          # unique Compose project per run
…
POSTGRES_PASSWORD="$(random_hex 24)"
CAPSULE_JWT_SIGNING_SECRET="$(head -c 48 /dev/urandom | base64 | tr -d '\n')"
mask "$POSTGRES_PASSWORD"                          # ::add-mask:: in GitHub Actions
…
BACKEND_HOST_PORT=0                                # Docker picks a free port
…
trap cleanup EXIT                                  # always: docker compose down --volumes for THIS project only
```

- Secrets are generated per run, passed as environment variables, masked in GitHub logs and never printed. Passwords travel to `curl` through stdin and the token through a header file, never on a command line.
- Port `0` + `127.0.0.1` → no clash with anything running on your computer.
- `--env-file` points to a generated file, so a developer's own `ops/teammate/.env` is never read.
- `cleanup` runs on success, failure or Ctrl+C and removes only the `capsuleai-smoke-<random>` project and temporary files. Verified: zero leftover containers, volumes and networks after passing and failing runs.

### 7.3 Portability

`MSYS_NO_PATHCONV=1` and the `host_path` helper (uses `cygpath -m` when present) make the same script work on the Ubuntu runner, WSL, Linux and Git Bash on Windows. `.gitattributes` forces LF line endings for `*.sh` (CRLF would break bash).

---

## 8. The teammate stack: `ops/teammate/`

★★★★★ — Essential.

### 8.1 `compose.yaml`

```mermaid
flowchart LR
    subgraph host["Teammate computer"]
        browser["Browser / frontend / Postman"]
        pgadmin["pgAdmin (optional)"]
    end
    subgraph net["Compose network capsuleai-teammate_default"]
        backend["backend<br/>ghcr.io/.../capsuleai-backend<br/>listens 0.0.0.0:8080"]
        postgres[("postgres:5432<br/>volume pgdata")]
        mailpit["mailpit<br/>SMTP 1025, UI 8025"]
        s3mock[("s3mock:9090<br/>volume s3mockdata")]
    end
    browser -->|"127.0.0.1:8080"| backend
    browser -->|"127.0.0.1:8025 inbox"| mailpit
    pgadmin -->|"127.0.0.1:5434"| postgres
    backend -->|"jdbc:postgresql://postgres:5432"| postgres
    backend -->|"SMTP mailpit:1025"| mailpit
    backend -->|"http://s3mock:9090"| s3mock
```

| Section | Purpose |
| --- | --- |
| `name: capsuleai-teammate` | Project name → resources such as `capsuleai-teammate_pgdata`; distinct from your developer stack `capsuleai-dev` |
| `x-logging` | Bounded container logs (3 × 10 MB) |
| `postgres` | Same version as the developer stack; health check `pg_isready`; volume `pgdata`; optional host port `127.0.0.1:5434` |
| `mailpit` | Captures emails; UI on `127.0.0.1:8025`; SMTP only inside the network |
| `s3mock` | Photo storage; `COM_ADOBE_TESTING_S3MOCK_STORE_ROOT=/s3mockroot` + `RETAIN_FILES_ON_EXIT=true` + volume `s3mockdata` keep photos across restarts (verified: survives stop/start and container re-creation). Not published to the host |
| `backend.image` | `${CAPSULEAI_BACKEND_IMAGE}:${CAPSULEAI_BACKEND_TAG}`; tag defaults to `main` |
| `backend.depends_on` | Starts after PostgreSQL and Mailpit are healthy and S3Mock started |
| `backend.environment` | `local` profile plus service-name overrides (see §9) |
| `backend.ports` | `${BACKEND_BIND_ADDRESS:-127.0.0.1}:${BACKEND_HOST_PORT:-8080}:8080` |
| `stop_grace_period: 45s` | Longer than Spring Boot's 30-second graceful phase |
| `volumes` | Named volumes `pgdata`, `s3mockdata` |

**`localhost` vs. service names:** inside the backend container, `localhost` is the backend container itself. That is why `CAPSULE_DB_URL` uses `postgres:5432`, mail uses `mailpit:1025` and storage uses `http://s3mock:9090`. Docker's embedded DNS resolves service names on the Compose network.

```mermaid
flowchart TB
    subgraph pc["Teammate computer (host)"]
        lh["localhost / 127.0.0.1"]
    end
    subgraph c["backend container"]
        app["Spring Boot on 0.0.0.0:8080"]
        clh["its own localhost<br/>NOT the host, NOT postgres"]
    end
    lh -->|"published 127.0.0.1:8080 to 8080"| app
    app -->|"DNS name postgres"| pg["postgres container :5432"]
    app -.->|"localhost:5432 would fail"| clh
```

### 8.2 `.env.example` and `.env`

The template contains every variable the Compose file reads, with safe defaults and empty secrets. `capsuleai.ps1 init` copies it to `.env` and fills `POSTGRES_PASSWORD` (48 hex characters) and `CAPSULE_JWT_SIGNING_SECRET` (Base64 of 48 random bytes). Compose reads `.env` from the folder of `compose.yaml` automatically. `.env` is Git-ignored by the existing `.gitignore` rule `.env`.

### 8.3 `capsuleai.ps1`

Commands: `init`, `start`, `stop`, `restart`, `status`, `logs`, `update`, `use <tag>`, `version`, `down`, `reset-data`, `help`. Each command prints the `docker compose …` command it runs. Notable implementation choices, each found and fixed during testing:

- Windows PowerShell 5.1 compatible (ASCII only, no PowerShell 7 syntax).
- `.env` written as UTF-8 **without BOM** (Compose needs plain UTF-8; 5.1's `Set-Content` would add a BOM).
- Docker probes relax `$ErrorActionPreference` (5.1 turns redirected native stderr into exceptions).
- `version` reads labels as JSON because 5.1 strips the double quotes from docker `--format` templates.
- `reset-data` requires typing `DELETE`.

---

## 9. Configuration flow

★★★★☆ — Very important.

```mermaid
flowchart LR
    envfile[".env (teammate, private)<br/>POSTGRES_PASSWORD<br/>CAPSULE_JWT_SIGNING_SECRET<br/>CAPSULEAI_BACKEND_TAG"] --> compose["compose.yaml interpolation<br/>VAR or default"]
    compose --> cenv["Container environment<br/>SPRING_PROFILES_ACTIVE=local<br/>CAPSULE_DB_URL=...postgres:5432...<br/>CAPSULE_MAIL_HOST=mailpit"]
    image["Image ENV<br/>SERVER_ADDRESS=0.0.0.0<br/>CAPSULE_HEIF_DECODER=heif-convert"] --> spring
    cenv --> spring["Spring Boot property resolution"]
    jarprops["Inside the JAR<br/>application.properties<br/>application-local.properties<br/>placeholders like CAPSULE_DB_URL with defaults"] --> spring
    spring --> app["Effective configuration"]
```

Precedence (highest first) for what CapsuleAI uses: **container environment variables** → image `ENV` (also environment variables) → `application-local.properties` → `application.properties`. The properties files contain placeholders such as `${CAPSULE_DB_URL:jdbc:postgresql://localhost:5433/capsuleai_dev}`: the environment variable wins, otherwise the default after `:` applies.

> **Pitfall avoided:** an environment variable that exists but is **empty** replaces the default with an empty value. That is why the Compose file always gives non-empty defaults, for example `${CAPSULE_CORS_ALLOWED_ORIGINS:-https://editor.swagger.io}`.

| Variable | Set where | Value in the teammate stack |
| --- | --- | --- |
| `SPRING_PROFILES_ACTIVE` | compose | `local` |
| `SERVER_ADDRESS` | Dockerfile | `0.0.0.0` |
| `CAPSULE_DB_URL` / `_USER` / `_PASSWORD` | compose from `.env` | `jdbc:postgresql://postgres:5432/capsuleai`, `capsuleai`, generated |
| `CAPSULE_JWT_SIGNING_SECRET` | compose from `.env` | generated |
| `CAPSULE_MAIL_HOST` / `_PORT` | compose | `mailpit` / `1025` |
| `CAPSULE_PHOTO_ENDPOINT` / `_BUCKET` | compose | `http://s3mock:9090` / `capsuleai-photos-local` |
| `CAPSULE_CORS_ALLOWED_ORIGINS` | `.env` | Swagger Editor, `http://localhost:5173`, `http://localhost:3000` |
| `CAPSULE_WEATHER_ENABLED` | compose | `false` (provider terms not reviewed) |
| `CAPSULE_HEIF_DECODER` / `_INFO` | Dockerfile | `heif-convert` / `heif-info` |

---

## 10. Other modified files

- **`.gitattributes`**: added `*.sh text eol=lf`.
- **`backend/README.md`** §13: describes the three jobs, `sprint_*`, the 20-minute timeout and links here. The earlier text listed `sprint_02`/`sprint_03` only.
- **Not modified:** the root `compose.yaml`, all Java code, migrations, tests, `pom.xml`, `application*.properties`. Host-based development works exactly as before.

---

## 11. Design decisions and alternatives

★★★★☆ — Very important.

| Decision | Chosen | Alternative considered | Why |
| --- | --- | --- | --- |
| Dockerfile style | Single stage, copy verified JAR | Multi-stage: build with Maven inside Docker | See below |
| Base image | `eclipse-temurin:21-jre-noble` | Alpine (musl), Ubuntu 26.04, distroless | Same Ubuntu + libheif as the CI tests; distroless has no package manager for libheif |
| apt version pins | Not pinned (documented ignore) | Exact `=1.17.6-…` pins | Ubuntu deletes superseded versions → pins break builds and block security fixes |
| Image transfer between jobs | `docker save`/`load` artifact + ID check | Rebuild in `publish`; build+push in one job | A rebuild is a different image; one job would need `packages: write` on pull requests too |
| Build tool in workflow | Plain `docker build` | `docker/build-push-action` + `metadata-action` | Same command as locally, transparent for learning; no attestation/index surprises |
| Tag strategy | `main` + `sha-<full sha>` | SemVer releases, `latest` | Enough for one teammate; SemVer can be added later |
| `main` ordering | Ancestry check + serialized publish | Workflow-wide serialization only | Also safe against re-runs of old runs |
| Smoke environment | Teammate `compose.yaml` | Separate `docker run` commands | Tests what the teammate runs; no duplicated service definitions |
| Health check | `curl` any HTTP status | Add Spring Boot Actuator | No Java dependency or security change needed |
| Action references | Full commit SHA + version comment | `@v7` tags | Tags are mutable; SHAs are not |

**Single-stage vs. multi-stage.** A multi-stage Dockerfile would start from a JDK + Maven image, copy the sources, run `mvn package` inside Docker, then copy the JAR into a JRE stage.

| | Single-stage (chosen) | Multi-stage |
| --- | --- | --- |
| Tests | Ran once, in `verify`, with Docker available for Testcontainers | Usually skipped inside Docker (Testcontainers needs a Docker socket), or run twice |
| Build once, promote same artifact | Yes: the tested JAR is the image's JAR | No: a second compilation produces a different JAR |
| Build time in CI | ~1 minute (no Maven) | Maven again (minutes) |
| Self-contained (`docker build` from a clean clone) | No: needs `mvnw package` first | Yes |
| Build tools in final image | None | None (if done correctly) |

Multi-stage is excellent when the image is the *only* build. CapsuleAI already has a thorough Maven verification job, so packaging its output is simpler and stronger.

**Possible future improvements:** Spring Boot layered JAR extraction (smaller downloads on update), multi-architecture images (`linux/arm64`), build provenance attestations, Dependabot for actions and the base image, SemVer release tags, and the concurrency option `queue: max` for `publish` once GitHub documents it for job-level concurrency ([06 Scenario 12](06_Daily_Workflow_and_Version_Management.md#scenario-12--multiple-developers-merge-changes-close-together)).

---

## 12. Review questions

<details>
<summary>1. Why does the Dockerfile set SERVER_ADDRESS instead of changing application.properties?</summary>

Changing the properties file would make host runs listen on all interfaces, a security regression for development. The environment variable overrides the file only inside the container.
</details>

<details>
<summary>2. What would happen if the publish job had no ID comparison after docker load?</summary>

Usually nothing, but there would be no proof that the pushed image is the tested one (a corrupted or wrong artifact would be published). The check turns "should be the same" into "verified to be the same".
</details>

<details>
<summary>3. Why can't the container's own HEALTHCHECK detect the server.address problem?</summary>

It runs inside the container and calls 127.0.0.1, which works even when the app listens only on the container's loopback. Only a request from outside through the published port (smoke check 6) detects it. This was demonstrated with a deliberately broken image.
</details>

<details>
<summary>4. You create branch sprint_06. Must you edit the workflow?</summary>

No. Pull requests targeting it match `"sprint_*"`.
</details>

<details>
<summary>5. Why is the main tag not simply pushed every time?</summary>

Two runs can finish out of order, and an old run can be re-run. Without the ancestry check, `main` could move back to an older commit.
</details>

## 13. Key takeaways

- The workflow has one verification job (unchanged checks), one image job (build from the verified JAR + smoke test) and one publish job (main only, write permission, same image).
- The Dockerfile only packages; the one container-specific override is `SERVER_ADDRESS=0.0.0.0`.
- `.dockerignore` is an allowlist: only the JAR enters the build.
- The smoke test runs the teammate's real Compose stack, isolated and cleaned up every time.
- Inside containers, use service names, never `localhost`, to reach other services.

**Official references:** [Workflow syntax](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax) · [Contexts](https://docs.github.com/en/actions/reference/workflows-and-actions/contexts) · [Workflow commands](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-commands) · [Dockerfile reference](https://docs.docker.com/reference/dockerfile/) · [Build context and .dockerignore](https://docs.docker.com/build/concepts/context/) · [Compose file reference](https://docs.docker.com/reference/compose-file/) · [Spring Boot externalized configuration](https://docs.spring.io/spring-boot/reference/features/external-config.html)
