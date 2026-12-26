# 04 — Local Build and Verification

> **Goal:** build and test the backend, its Docker image and the container stack on your Windows computer **before** opening a pull request, so that GitHub Actions confirms rather than discovers problems.
> **Terminal:** Windows PowerShell (or PowerShell 7) in VS Code, unless stated otherwise. **Repository:** `D:\CapsuleAI`.
> **Format of each command:** terminal and directory → command → purpose and flags → example output → success → common failures.

## Table of contents

1. [Local verification vs. GitHub Actions](#1-local-verification-vs-github-actions)
2. [Required software and versions](#2-required-software-and-versions)
3. [Check Docker Desktop](#3-check-docker-desktop)
4. [Check the Java environment and Maven Wrapper](#4-check-the-java-environment-and-maven-wrapper)
5. [Compile](#5-compile)
6. [Run unit and architecture tests](#6-run-unit-and-architecture-tests)
7. [Run integration tests](#7-run-integration-tests)
8. [Full Maven verification](#8-full-maven-verification)
9. [Locate the executable JAR](#9-locate-the-executable-jar)
10. [Build the Docker image](#10-build-the-docker-image)
11. [Inspect the image, its layers and native tools](#11-inspect-the-image-its-layers-and-native-tools)
12. [Run the container smoke test (recommended)](#12-run-the-container-smoke-test-recommended)
13. [Start the image manually for exploration](#13-start-the-image-manually-for-exploration)
14. [Logs and container networking](#14-logs-and-container-networking)
15. [Verify the API from PowerShell](#15-verify-the-api-from-powershell)
16. [Test with Postman](#16-test-with-postman)
17. [Stop and remove temporary resources safely](#17-stop-and-remove-temporary-resources-safely)
18. [Pre-pull-request checklist](#18-pre-pull-request-checklist)
19. [Key takeaways](#19-key-takeaways)

---

## 1. Local verification vs. GitHub Actions

★★★★★ — Essential.

| | Your computer | GitHub Actions |
| --- | --- | --- |
| Operating system | Windows 11 (Docker Desktop runs Linux containers in WSL 2) | Ubuntu 24.04, fresh VM every job |
| Maven command | `.\mvnw.cmd …` | `bash ./mvnw …` (same pinned Maven 3.9.16) |
| HEIF decoding tests (`HeifDecodingIT`) | **Skipped** (no libheif on Windows) | **Required**: `CAPSULEAI_REQUIRE_HEIF=true` makes missing libheif a failure |
| Report guard (named reports, minimum counts) | Not run (you can read the reports yourself) | Enforced |
| Leftover state | `target/`, Maven cache, Docker images you built earlier | None: clean checkout, fresh Docker |
| Image build | `docker build` from your JAR | `docker build --pull` from the verified JAR artifact plus OCI labels |
| Smoke test | Same script, run with Git Bash | Same script |
| Publishing | **Never** from your computer | Only `main` pushes |

> **Conclusion:** local verification catches nearly everything quickly. GitHub Actions remains the authority, because it adds the HEIF tests, the report guard and a perfectly clean environment.

---

## 2. Required software and versions

★★★★☆ — Very important.

| Software | Version | Needed for |
| --- | --- | --- |
| JDK (Temurin recommended) | 21 | Maven build and tests |
| Docker Desktop | Current, Linux containers, Compose v2 | Testcontainers, image build, smoke test |
| Git for Windows (includes **Git Bash**) | Any current | Source control, running the smoke test |
| Maven | **Not needed**: `mvnw.cmd` downloads Maven 3.9.16 | — |
| curl | Built into Windows 11 as `curl.exe` | API checks |
| Postman (desktop app) | Optional | Manual API testing |

**Terminal:** PowerShell · **Directory:** any

```powershell
java -version
docker version --format '{{.Server.Version}}'
docker compose version
git --version
& "$env:ProgramFiles\Git\bin\bash.exe" --version
```

**Example output:**

```text
openjdk version "21.0.x" 2025-xx-xx LTS
OpenJDK Runtime Environment Temurin-21.0.x+x (build 21.0.x+x-LTS)
29.x.x
Docker Compose version v2.x.x
git version 2.x.x.windows.1
GNU bash, version 5.x.x(1)-release (x86_64-pc-msys)
```

**Success:** Java reports `21`, Docker prints a server version (not an error), Compose reports `v2`.

**Common failures:** `java` not recognized → install JDK 21 and reopen the terminal; `docker` prints `error during connect` → Docker Desktop is not running (§3).

> **PowerShell tip:** in Windows PowerShell 5.1, `curl` is an alias for `Invoke-WebRequest`. Always type **`curl.exe`** when you mean real curl. Likewise, plain `bash` may start **WSL** bash instead of Git Bash; this guide calls Git Bash by its full path.

---

## 3. Check Docker Desktop

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** any

```powershell
docker info --format '{{.OSType}} / {{.Architecture}} / {{.ServerVersion}}'
docker ps --format 'table {{.Names}}\t{{.Status}}'
```

- `docker info` asks the Docker **engine** (not only the CLI) to answer; `--format` prints selected fields.
- `docker ps` lists running containers; useful to see what is already running (for example your development stack `capsuleai-dev-*`).

**Example output:**

```text
linux / x86_64 / 29.x.x
NAMES                        STATUS
capsuleai-dev-postgres-1     Up 2 hours (healthy)
```

**Success:** `linux` (Linux containers mode). Any list (or an empty table) from `docker ps`.

**Failures:** `windows / …` → right-click the Docker tray icon → *Switch to Linux containers*; `error during connect` → start Docker Desktop and wait until it reports *Engine running*.

---

## 4. Check the Java environment and Maven Wrapper

★★★☆☆ — Important.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend`

```powershell
Set-Location 'D:\CapsuleAI\backend'
$env:JAVA_HOME
.\mvnw.cmd --version
```

- `mvnw.cmd` is the **Maven Wrapper**: it downloads the Maven version pinned in `.mvn/wrapper/maven-wrapper.properties` on first use, then runs it.

**Example output:**

```text
C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot
Apache Maven 3.9.16 (...)
Java version: 21.0.x, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-21...
```

**Success:** `Apache Maven 3.9.16` and `Java version: 21`.

**Failures:** `JAVA_HOME is set to an invalid directory` → set `JAVA_HOME` to the JDK 21 folder (System Properties → Environment Variables) and reopen VS Code; Maven shows Java 17 → another JDK comes first on `PATH`.

---

## 5. Compile

★★☆☆☆ — Useful.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend`

```powershell
.\mvnw.cmd --batch-mode --no-transfer-progress compile
```

| Flag | Meaning |
| --- | --- |
| `--batch-mode` | Non-interactive, no colour codes: the same output style as CI |
| `--no-transfer-progress` | Hides dependency download progress lines |
| `compile` | Lifecycle phase: compile `src/main/java`, copy resources |

**Success:** `BUILD SUCCESS`. **Failure:** `COMPILATION ERROR` with file and line → fix the code.

---

## 6. Run unit and architecture tests

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend` · Docker not needed

```powershell
.\mvnw.cmd test
.\mvnw.cmd '-Dtest=ArchitectureDependencyTest' test    # one class, for diagnosis
```

- `test` runs Surefire: every `*Test` class (unit and ArchUnit architecture tests).
- `-Dtest=…` selects classes. The single quotes stop PowerShell from splitting the argument at `=`.

**Example output:**

```text
[INFO] Tests run: 710, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

**Success:** `Failures: 0, Errors: 0`. (710 is the count measured in December 2026; it grows as tests are added.)

**Failures:** read the first failing test in the output, then `target\surefire-reports\<class>.txt`.

---

## 7. Run integration tests

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend` · **Docker Desktop must be running** (Testcontainers starts PostgreSQL, S3Mock and Mailpit containers and removes them afterwards).

```powershell
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=BulkImportApiIT,DatabaseSchemaOwnershipIT' verify
```

- `verify` runs Failsafe after packaging: `*IT` classes in `integration-test`, result check in `verify`.
- `-Dit.test=…` selects integration classes; `-Dtest=HarnessSmokeTest` limits the unit phase to one quick class (the convention used in [backend/README.md](../../../backend/README.md)).

**Success:** `Tests run: …, Failures: 0, Errors: 0` for Failsafe and `BUILD SUCCESS`.

**Failures:** `Could not find a valid Docker environment` → Docker Desktop not running (see [07](07_Troubleshooting_and_FAQ.md)). Your development database is **not** used: Testcontainers creates its own throwaway containers.

---

## 8. Full Maven verification

★★★★★ — Essential (run before every pull request).

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend` · Docker running

```powershell
.\mvnw.cmd --batch-mode --no-transfer-progress clean verify
```

- `clean` deletes `target/` so no stale classes or reports influence the result.
- `verify` runs compile, all unit tests, packaging and all integration tests.
- This is the same command the `verify` job runs (`bash ./mvnw` there).

**Example output** (measured on this computer, December 2026: 727 seconds):

```text
[INFO] Tests run: 710, Failures: 0, Errors: 0, Skipped: 0          <- Surefire
...
[INFO] Tests run: 464, Failures: 0, Errors: 0, Skipped: 0          <- Failsafe
[INFO] BUILD SUCCESS
[INFO] Total time:  12:07 min
```

**Success:** `BUILD SUCCESS` and zero failures/errors in both summaries.

> **Note:** locally, `HeifDecodingIT` reports 0 tests because Windows has no libheif; that is expected. CI installs libheif and requires at least 5 HEIF tests.

**Failures:** see [07 §6–9](07_Troubleshooting_and_FAQ.md#6-unit-test-failure). Reports: `target\surefire-reports\` and `target\failsafe-reports\`.

---

## 9. Locate the executable JAR

★★★☆☆ — Important.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI\backend`

```powershell
Get-ChildItem target\capsuleai-backend-*.jar | Select-Object Name, Length
```

**Example output:**

```text
Name                                Length
----                                ------
capsuleai-backend-0.0.1-SNAPSHOT.jar 41455364
```

**Success:** exactly **one** file (about 41 MB). The pattern does not match `….jar.original` (the small, non-executable JAR), which is what the Dockerfile and CI rely on.

**Failure:** no file → run §8 (or, for a quick local image experiment only, `.\mvnw.cmd -DskipTests package`; CI never skips tests).

---

## 10. Build the Docker image

★★★★★ — Essential.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI` (repository root)

```powershell
Set-Location 'D:\CapsuleAI'
docker build --file backend/Dockerfile --tag capsuleai-backend:local backend
```

| Argument | Meaning |
| --- | --- |
| `--file backend/Dockerfile` | Which Dockerfile to use |
| `--tag capsuleai-backend:local` | Local name:tag for the result (never pushed) |
| `backend` (last argument) | The **build context**: the folder sent to the builder, filtered by `backend/.dockerignore` (only the JAR passes) |

**Example output** (abridged; first build took 53 seconds, later builds reuse cached layers):

```text
[+] Building 53.1s (11/11) FINISHED
 => [internal] load build context              0.9s
 => => transferring context: 41.46MB           0.8s
 => [2/5] RUN apt-get update && apt-get install ... heif-convert --version
 => [5/5] COPY --chmod=0444 target/capsuleai-backend-*.jar /app/capsuleai-backend.jar
 => naming to docker.io/library/capsuleai-backend:local
```

**Success:** `FINISHED` and the context transfer is about **41 MB** (just the JAR). A context of hundreds of MB means the `.dockerignore` is not applied (wrong context folder).

**Failures:** `COPY failed: no source files were specified` → no JAR (§9); `failed to fetch … archive.ubuntu.com` → network problem, retry.

---

## 11. Inspect the image, its layers and native tools

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** any

```powershell
docker image ls capsuleai-backend
docker image inspect capsuleai-backend:local --format '{{.Config.User}}'
docker image inspect capsuleai-backend:local --format '{{json .Config.Env}}'
docker image inspect capsuleai-backend:local --format '{{json .Config.Labels}}'
docker history capsuleai-backend:local
docker run --rm --network none --entrypoint sh capsuleai-backend:local -c 'id; java -version 2>&1 | head -n 1; heif-info --version; heif-convert --version; ls -l /app'
```

| Command | Shows |
| --- | --- |
| `docker image ls` | Size (about 494 MB unpacked; about 140 MB compressed download) |
| `.Config.User` | `10001:10001` (non-root) |
| `.Config.Env` | `SERVER_ADDRESS=0.0.0.0`, `CAPSULE_HEIF_DECODER=heif-convert`, `CAPSULE_HEIF_INFO=heif-info`, Java paths, **no secrets** |
| `.Config.Labels` | OCI labels (`version` is `local-build` locally; CI sets `sha-<commit>` and the revision) |
| `docker history` | One line per layer: base image layers, libheif (~8 MB), user, JAR (~41 MB) |
| `docker run … sh -c '…'` | Runs a throwaway container (`--rm`) without network, replacing the entrypoint with a shell to check tools |

**Example output** of the last command:

```text
uid=10001(capsuleai) gid=10001(capsuleai) groups=10001(capsuleai)
openjdk version "21.0.x" 2025-xx-xx LTS
1.17.6
1.17.6
total 40488
-r--r--r-- 1 root root 41455364 ... capsuleai-backend.jar
```

**Success:** `uid=10001`, both libheif tools print `1.17.x`, the JAR is read-only and owned by root.

---

## 12. Run the container smoke test (recommended)

★★★★★ — Essential.

This runs **exactly** what the `image` job runs: an isolated Compose project with PostgreSQL, Mailpit and S3Mock, 18 checks, automatic cleanup. It never touches your development stack, its database or its volumes.

**Terminal:** PowerShell (calls Git Bash) · **Directory:** `D:\CapsuleAI` · Duration ≈ 1.5 minutes

```powershell
Set-Location 'D:\CapsuleAI'
& "$env:ProgramFiles\Git\bin\bash.exe" ops/ci/container-smoke-test.sh capsuleai-backend:local
```

Bash alternative (Git Bash or Linux, repository root): `bash ops/ci/container-smoke-test.sh capsuleai-backend:local`. In WSL this works only if Docker Desktop's WSL integration is enabled for your distribution.

Options (environment variables): `SMOKE_STARTUP_TIMEOUT` (seconds, default 300); `SMOKE_SKIP_HEIC_UPLOAD=true` skips the HEIC check when you are offline (CI never skips it).

**Example output** (abridged):

```text
==> Checking prerequisites
    PASS  docker, curl, Compose v2 and image capsuleai-backend:local are available (project capsuleai-smoke-1f2e3d4c)
==> Inspecting the image
    PASS  Image USER is 10001:10001 (not root)
    PASS  libheif decoder and heif-info run inside the image (uid=10001 heif-convert=1.17.6 heif-info=1.17.6)
==> Generating a 640x640 HEIC test photo with heif-enc (throwaway container, image left unchanged)
    PASS  HEIC fixture created (681 bytes)
==> Starting the teammate Compose stack with capsuleai-backend:local
    PASS  Stack is up and the backend is healthy after 38s
    PASS  Backend answers HTTP 401 at http://127.0.0.1:53712 through Docker port forwarding (listens on 0.0.0.0 inside)
    PASS  Spring profile 'local' is active
==> Verifying Flyway migrations in PostgreSQL
    PASS  All 15 versioned migrations applied successfully, none failed
...
==> Checking graceful shutdown
    PASS  Backend stopped on SIGTERM in 2s with exit code 143 (graceful)

==> Cleaning up capsuleai-smoke-1f2e3d4c (only resources this run created)

SMOKE TEST PASSED: 18 checks in 84s for capsuleai-backend:local
```

**Success:** `SMOKE TEST PASSED: 18 checks`.

**Failure:** the script prints `FAIL  <reason>`, then container status and recent logs, then cleans up and ends with `SMOKE TEST FAILED`. Map the reason with [07 Troubleshooting](07_Troubleshooting_and_FAQ.md).

---

## 13. Start the image manually for exploration

★★★☆☆ — Important.

When you want to click around with Postman or read logs at leisure, start your own **separate** Compose project from the teammate Compose file. The project name `capsuleai-local`, ports `8081/8026/5435` and an env file in your temp folder keep it apart from your development stack (`capsuleai-dev`, ports 5433/8025) and from any teammate stack.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI`

**Step 1: create a private env file outside the repository** (random secrets, never committed):

```powershell
Set-Location 'D:\CapsuleAI'
$envFile = Join-Path $env:TEMP 'capsuleai-local.env'
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$b = New-Object byte[] 24; $rng.GetBytes($b); $dbPassword = -join ($b | ForEach-Object { $_.ToString('x2') })
$b = New-Object byte[] 48; $rng.GetBytes($b); $jwtSecret = [Convert]::ToBase64String($b)
@"
CAPSULEAI_BACKEND_IMAGE=capsuleai-backend
CAPSULEAI_BACKEND_TAG=local
POSTGRES_PASSWORD=$dbPassword
CAPSULE_JWT_SIGNING_SECRET=$jwtSecret
BACKEND_HOST_PORT=8081
MAILPIT_UI_HOST_PORT=8026
POSTGRES_HOST_PORT=5435
"@ | Set-Content -Encoding ASCII -LiteralPath $envFile
```

**Step 2: start the stack:**

```powershell
docker compose --project-name capsuleai-local --file ops/teammate/compose.yaml --env-file $envFile up --detach --wait
```

| Flag | Meaning |
| --- | --- |
| `--project-name capsuleai-local` | Prefix for containers, network and volumes (`capsuleai-local_pgdata`, …); overrides the file's `name:` |
| `--file ops/teammate/compose.yaml` | The teammate stack definition |
| `--env-file $envFile` | Variables for `${…}` substitution (your `ops/teammate/.env`, if any, is ignored) |
| `up --detach --wait` | Create and start in the background; return only when health checks pass |

**Example output:**

```text
[+] Running 6/6
 ✔ Network capsuleai-local_default       Created
 ✔ Volume "capsuleai-local_pgdata"       Created
 ✔ Volume "capsuleai-local_s3mockdata"   Created
 ✔ Container capsuleai-local-postgres-1  Healthy
 ✔ Container capsuleai-local-mailpit-1   Healthy
 ✔ Container capsuleai-local-backend-1   Healthy
```

**Success:** backend `Healthy`. It answers at `http://localhost:8081`, Mailpit at `http://localhost:8026`.

> To avoid retyping, define a helper for this PowerShell session:
> `function Invoke-LocalStack { docker compose --project-name capsuleai-local --file ops/teammate/compose.yaml --env-file $envFile @args }` then `Invoke-LocalStack ps`, `Invoke-LocalStack logs backend`.

---

## 14. Logs and container networking

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI` (same session as §13)

```powershell
Invoke-LocalStack ps
Invoke-LocalStack logs backend --tail 40
Invoke-LocalStack logs backend --follow          # Ctrl+C stops following, not the container
Invoke-LocalStack port backend 8080
docker network inspect capsuleai-local_default --format '{{range .Containers}}{{.Name}} {{.IPv4Address}}{{println}}{{end}}'
Invoke-LocalStack exec backend getent hosts postgres mailpit s3mock
```

**Example output** (abridged):

```text
NAME                        SERVICE    STATUS                   PORTS
capsuleai-local-backend-1   backend    Up 2 minutes (healthy)   127.0.0.1:8081->8080/tcp
...
Started CapsuleAiApplication in 14.2 seconds
127.0.0.1:8081
capsuleai-local-postgres-1 172.20.0.2/16
capsuleai-local-backend-1  172.20.0.5/16
172.20.0.2      postgres
172.20.0.3      mailpit
172.20.0.4      s3mock
```

**What it teaches:** the host reaches the backend through `127.0.0.1:8081 → container 8080`; containers reach each other by **service name** through Docker's DNS on the project network (`postgres`, `mailpit`, `s3mock`). Inside a container, `localhost` is that container itself.

```mermaid
flowchart LR
    pc["Windows host<br/>curl.exe, Postman, browser"] -->|"127.0.0.1:8081"| map["Docker port mapping<br/>8081 to 8080"]
    map --> be["backend container<br/>0.0.0.0:8080"]
    pc -->|"127.0.0.1:8026"| mp["mailpit UI :8025"]
    pc -->|"127.0.0.1:5435 (optional)"| pg[("postgres :5432")]
    be -->|"postgres:5432"| pg
    be -->|"mailpit:1025"| mp
    be -->|"s3mock:9090 (not published)"| s3[("s3mock")]
```

---

## 15. Verify the API from PowerShell

★★★★☆ — Very important.

**Terminal:** PowerShell · **Directory:** any

```powershell
$base = 'http://localhost:8081'

# 1. Anonymous call to a protected endpoint: expect 401
curl.exe --silent --include "$base/api/v1/wardrobe/garments"

# 2. Register (password: 12-128 characters)
$email = "dev-$(Get-Random)@capsuleai.test"
$password = 'Local check password 2026'
$register = @{ email = $email; password = $password; confirmPassword = $password; displayName = 'Local Check' } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "$base/api/v1/auth/registrations" -ContentType 'application/json' -Body $register

# 3. Log in and keep the token in a variable (not printed)
$login = Invoke-RestMethod -Method Post -Uri "$base/api/v1/auth/login" -ContentType 'application/json' -Body (@{ email = $email; password = $password } | ConvertTo-Json)
$headers = @{ Authorization = "Bearer $($login.accessToken)" }

# 4. Protected endpoint with the token: expect resultState EMPTY_WARDROBE
Invoke-RestMethod -Uri "$base/api/v1/wardrobe/garments" -Headers $headers | Select-Object resultState
```

**Example output:**

```text
HTTP/1.1 401
Content-Type: application/json
...
resultState
-----------
EMPTY_WARDROBE
```

**Success:** 401 without a token; registration returns without an error; the authenticated call shows `EMPTY_WARDROBE`.

**Failures:** `Unable to connect` → stack not running or wrong port; `400` on registration → password shorter than 12 characters or fields missing; `409` → email already registered.

---

## 16. Test with Postman

★★★☆☆ — Important.

The API contract is [docs/05-api/openapi.yaml](../../05-api/openapi.yaml).

1. Postman desktop app → **Import** → select `D:\CapsuleAI\docs\05-api\openapi.yaml` → import as a collection.
2. The collection's base URL comes from the contract (`http://localhost:8080`). For the exploration stack use `http://localhost:8081` (collection **Variables** → `baseUrl`).
3. Send **registrations** (body: `email`, `password`, `confirmPassword`, `displayName`), then **login**; copy `accessToken` from the response.
4. On protected requests: **Authorization** tab → type **Bearer Token** → paste the token.
5. Send `GET /api/v1/wardrobe/garments` → `200`.

> Use the **desktop** app: the web version cannot reach `localhost` without Postman's desktop agent. Never save real tokens in a shared collection or workspace.

---

## 17. Stop and remove temporary resources safely

★★★★★ — Essential.

**Terminal:** PowerShell · **Directory:** `D:\CapsuleAI` (same session)

```powershell
Invoke-LocalStack down --volumes        # removes ONLY capsuleai-local containers, network and volumes
Remove-Item -LiteralPath $envFile       # delete the temporary secrets file
docker image rm capsuleai-backend:local # optional: your local test image
```

**Success:** `docker ps -a --filter name=capsuleai-local` and `docker volume ls --filter name=capsuleai-local` print nothing.

> **Warning — never use broad cleanup commands** such as `docker system prune --volumes`, `docker volume prune` or `docker rm -f $(docker ps -aq)`. They delete **every** unused volume or container on your computer, including your development database `capsuleai-dev_*` and a teammate stack's data. Always name the project (`--project-name …`) or the exact resource.

> **Note:** `down --volumes` with the project name `capsuleai-local` cannot touch `capsuleai-dev` or `capsuleai-teammate` resources; the project name scopes everything.

---

## 18. Pre-pull-request checklist

- [ ] `.\mvnw.cmd --batch-mode --no-transfer-progress clean verify` → `BUILD SUCCESS`, zero failures.
- [ ] If you changed the Dockerfile, the Compose file or anything that affects startup: `docker build …` and the smoke test → `SMOKE TEST PASSED`.
- [ ] If you added a Flyway migration: it is a **new** `V<n>__…sql` file; existing migrations unchanged; it works with data already present (see [06 Scenario 11](06_Daily_Workflow_and_Version_Management.md#scenario-11--a-new-backend-version-contains-flyway-migrations)).
- [ ] `git status` shows no `.env`, logs or `target/` files staged.
- [ ] Temporary stacks removed (§17).

## 19. Key takeaways

- `clean verify` locally ≈ the `verify` job; the smoke test locally = the `image` job's test.
- CI adds HEIF tests, the report guard and a clean machine, so it stays the authority.
- Build images from the repository root with context `backend`; a ~41 MB context proves the allowlist works.
- Explore with your own Compose **project name** and ports; clean up with `down --volumes` for that project only.

**Official references:** [Maven Wrapper](https://maven.apache.org/tools/wrapper/) · [Failsafe usage](https://maven.apache.org/surefire/maven-failsafe-plugin/usage.html) · [docker build](https://docs.docker.com/reference/cli/docker/buildx/build/) · [docker image inspect](https://docs.docker.com/reference/cli/docker/image/inspect/) · [docker compose up](https://docs.docker.com/reference/cli/docker/compose/up/) · [Testcontainers: supported Docker environments](https://java.testcontainers.org/supported_docker_environment/)
