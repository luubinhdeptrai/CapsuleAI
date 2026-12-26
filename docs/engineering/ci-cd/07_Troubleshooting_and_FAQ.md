# 07 — Troubleshooting and FAQ

> **Goal:** find and fix problems quickly. Each issue lists **symptoms → likely causes → how to investigate → diagnostic commands → solution → prevention**.
> **Terminal:** PowerShell unless stated. Commands for the teammate stack run in the folder with `compose.yaml` (`ops/teammate/` or the teammate's own folder).
> **Never paste secrets into issues or chats.** Several diagnostic commands can show environment values; the commands below filter out passwords and secrets.

## Table of contents

- [How to use this guide](#how-to-use-this-guide)
- [CI failure decision flow](#ci-failure-decision-flow)
- [Part A — GitHub Actions, Maven and tests (issues 1–10)](#part-a--github-actions-maven-and-tests)
- [Part B — Docker image build (issues 11–14)](#part-b--docker-image-build)
- [Part C — Running containers and configuration (issues 15–26)](#part-c--running-containers-and-configuration)
- [Part D — GHCR, versions and images (issues 27–35)](#part-d--ghcr-versions-and-images)
- [FAQ](#faq)
- [Key takeaways](#key-takeaways)

---

## How to use this guide

★★★★☆ — Very important.

1. Find **where** it failed: which job and step on GitHub, which `FAIL` line in the smoke test, or which container on the teammate's computer.
2. Follow the decision flow below to the issue number.
3. Read the **first** error in the log, not the last. Later errors are usually consequences.

| Signal | Where to look |
| --- | --- |
| Red job on GitHub | Run page → job → red step; annotations on the Summary page ([03 §16](03_GitHub_Actions_and_GHCR_Setup.md#16-inspect-failed-runs)) |
| Test failure | Artifact `backend-test-reports`, or `backend\target\surefire-reports\` / `failsafe-reports\` |
| Smoke test `FAIL` | The `FAIL` line, then the **Container diagnostics** group printed below it |
| Teammate stack | `.\capsuleai.ps1 status`, `.\capsuleai.ps1 logs`, `.\capsuleai.ps1 version` |

## CI failure decision flow

★★★★★ — Essential.

```mermaid
flowchart TD
    s["Something failed"] --> w{"Where?"}
    w -->|"no run appeared"| a12["Issues 1-2"]
    w -->|"verify job"| v{"Which step?"}
    v -->|"Java or Maven startup"| a35["Issues 3-5"]
    v -->|"tests"| t{"Which kind?"}
    t -->|"*Test (Surefire)"| a6["Issue 6"]
    t -->|"*IT (Failsafe) or Docker errors"| a78["Issues 7-8"]
    v -->|"report guard"| a9["Issue 9"]
    v -->|"HEIF installation"| a10["Issue 10"]
    w -->|"image job"| i{"Build or smoke test?"}
    i -->|"docker build"| b["Issues 11-14"]
    i -->|"smoke test FAIL line"| c["Issues 15-26"]
    w -->|"publish job"| d["Issues 28, 31"]
    w -->|"teammate computer"| m["See the second diagram"]
```

```mermaid
flowchart LR
    m["Teammate problem"] --> q{"What happens?"}
    q -->|"docker login fails"| d27["Issue 27"]
    q -->|"pull: denied"| d29["Issue 29"]
    q -->|"pull: unauthorized"| d30["Issue 30"]
    q -->|"pull: manifest unknown"| d31["Issue 31"]
    q -->|"platform warning or exec format error"| d32["Issue 32"]
    q -->|"container exits or unhealthy"| c15["Issues 15-21"]
    q -->|"runs, but unreachable or browser errors"| c22["Issues 22-24"]
    q -->|"emails or photos fail"| c25["Issues 25-26"]
    q -->|"runs an old version"| d33["Issues 33-34"]
    q -->|"errors after selecting an older version"| d35["Issue 35"]
```

---

## Part A — GitHub Actions, Maven and tests

### 1. GitHub Actions workflow does not trigger

- **Symptoms:** no **Backend CI/CD** run appears on the **Actions** tab; the pull request shows no checks.
- **Likely causes:**
  - You pushed a feature branch without a pull request. This is by design: only pull requests and `main` pushes trigger.
  - The pull request targets a branch that matches neither `main` nor `sprint_*` (`sprint-06` or `develop` do not match).
  - The pull request has **merge conflicts**: GitHub does not run `pull_request` workflows until the conflicts are resolved.
  - The workflow file is invalid (issue 2), or Actions is disabled ([03 §1](03_GitHub_Actions_and_GHCR_Setup.md#1-check-that-github-actions-is-enabled)).
  - Public repositories only: a first-time contributor's fork pull request is waiting for approval.
- **Investigate:** the pull request's base branch and its **Checks** tab; **Settings → Actions → General**.
- **Commands:**

  ```powershell
  git branch --show-current
  gh pr view --json baseRefName,mergeable      # optional, GitHub CLI
  gh run list --workflow backend-ci.yml --limit 5
  ```

- **Solution:** open a pull request to `main` or a `sprint_*` branch; resolve conflicts; enable Actions.
- **Prevention:** name sprint branches `sprint_<n>…`; keep branches up to date with their base.

### 2. Invalid workflow YAML

- **Symptoms:** the run fails at once with **Invalid workflow file** and a line number, or the workflow vanishes from the list.
- **Likely causes:** indentation with tabs or wrong depth; unquoted `*` (`sprint_*` must be quoted); a misspelled key (`needs`, `runs-on`); broken `${{ }}` expression.
- **Investigate:** the error message on the run page names the line.
- **Commands** (repository root; lints all workflows, including the shell code in `run:` blocks):

  ```powershell
  docker run --rm --volume "${PWD}:/repo" --workdir /repo rhysd/actionlint:latest -color
  ```

- **Solution:** fix the reported line; re-run actionlint until it prints nothing.
- **Prevention:** run actionlint before pushing workflow changes. The VS Code *GitHub Actions* extension also highlights errors.

### 3. Java version mismatch

- **Symptoms:** `error: release version 21 not supported`, `invalid target release: 21`, or at runtime `UnsupportedClassVersionError … class file version 65.0` (65 = Java 21).
- **Likely causes:** `JAVA_HOME` or `PATH` points to an older JDK; an IDE uses a different JDK than the terminal.
- **Commands:**

  ```powershell
  java -version
  $env:JAVA_HOME
  Set-Location 'D:\CapsuleAI\backend'; .\mvnw.cmd --version
  ```

- **Solution:** install JDK 21; set `JAVA_HOME` to it; reopen VS Code. CI uses `actions/setup-java` with Temurin 21; the image uses the Temurin 21 JRE.
- **Prevention:** keep Java 21 everywhere (`pom.xml`, workflow `java-version`, Dockerfile base image) and change them together.

### 4. Maven build failure

- **Symptoms:** `BUILD FAILURE` before tests run: `COMPILATION ERROR`, plugin errors, or the wrapper cannot download Maven.
- **Likely causes:** compile errors; generated sources out of date; network blocking the wrapper's download of Maven 3.9.16.
- **Commands:**

  ```powershell
  .\mvnw.cmd --batch-mode --no-transfer-progress -e clean compile   # -e prints the full stack trace
  ```

- **Solution:** fix the first error reported (file and line). If the wrapper download fails, check the network/proxy, then retry.
- **Prevention:** compile and run `test` locally before pushing.

### 5. Missing Maven dependencies

- **Symptoms:** `Could not resolve dependencies`, `Could not transfer artifact … from/to central`, `Non-resolvable parent POM`.
- **Likely causes:** network or Maven Central outage; a corporate proxy; a broken partial download in `%USERPROFILE%\.m2\repository` (`*.lastUpdated` files); a dependency version that does not exist.
- **Investigate:** the error names the exact artifact (`group:artifact:version`).
- **Commands:**

  ```powershell
  .\mvnw.cmd --batch-mode dependency:resolve
  Get-ChildItem "$HOME\.m2\repository" -Recurse -Filter '*.lastUpdated' | Select-Object -First 10 FullName
  ```

- **Solution:** retry (CI: **Re-run failed jobs**). If one artifact is corrupt, delete **only that artifact's folder** under `.m2\repository\…` and build again. A cache miss in CI is harmless: Maven downloads again.
- **Prevention:** commit `pom.xml` changes only after a successful local build.

### 6. Unit test failure

- **Symptoms:** Surefire prints `Tests run: …, Failures: 1` and `There are test failures`; the `verify` job fails in **Build and run required verification**.
- **Likely causes:** a real regression; a test that depends on time zone, locale, line endings or execution order; an outdated assertion after an intended change.
- **Investigate:** the failing test name and assertion message; the report `target\surefire-reports\<Class>.txt`, or the `backend-test-reports` artifact.
- **Commands:**

  ```powershell
  .\mvnw.cmd '-Dtest=GarmentEntryValidatorTest' test
  .\mvnw.cmd '-Dtest=GarmentEntryValidatorTest#methodName' test       # a single method
  ```

- **Solution:** fix the code, or update the test only if the behaviour change is intended and reviewed. **Never** disable, skip or weaken tests to get green.
- **Prevention:** run `test` while developing and `clean verify` before pushing.

### 7. Integration test failure

- **Symptoms:** Failsafe reports failures (`*IT`) in the `verify` phase; or `There are test failures` after packaging.
- **Likely causes:** real regressions in persistence, security or API behaviour; a migration that breaks a schema test; timing assumptions on slower CI runners; tests relying on data left by other tests.
- **Investigate:** `target\failsafe-reports\<Class>.txt` and `-output.txt` (contains application logs).
- **Commands:**

  ```powershell
  .\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=BulkImportApiIT' verify
  ```

- **Solution:** fix the cause. If it only fails in CI, compare environments ([04 §1](04_Local_Build_and_Verification.md#1-local-verification-vs-github-actions)). `HeifDecodingIT` runs only where libheif is installed.
- **Prevention:** each test creates its own data; avoid fixed sleeps; use the controllable clock the test support provides.

### 8. Testcontainers cannot connect to Docker

- **Symptoms:** `Could not find a valid Docker environment`, `Previous attempts to find a Docker environment failed`; in CI the **Verify Docker availability** step fails first.
- **Likely causes:** Docker Desktop not running or still starting; Docker in Windows-containers mode; a custom `~/.testcontainers.properties` pointing elsewhere; an outdated Testcontainers library (`client version … is too old` with Docker Engine 29). The project's Testcontainers 2.0.5 worked with Docker Engine 29.4 in December 2026.
- **Commands:**

  ```powershell
  docker info --format '{{.OSType}} {{.ServerVersion}}'
  Test-Path "$HOME\.testcontainers.properties"
  ```

- **Solution:** start Docker Desktop (Linux containers) and wait for *Engine running*; remove or fix a stray `.testcontainers.properties`.
- **Prevention:** start Docker Desktop before running `verify`.

### 9. Required test reports are missing

- **Symptoms:** the guard step fails with `Missing report: target/…/TEST-….xml` or `Required checks missing, failed or skipped: …`.
- **Likely causes:** a test class was renamed, moved or deleted; a class no longer ends in `Test`/`IT`; tests were **skipped** (assumptions, `@Disabled`); fewer tests than the guard's minimum ran.
- **Investigate:** the path in the message → does the class still exist under that package and name?
- **Commands:**

  ```powershell
  Get-ChildItem 'D:\CapsuleAI\backend\src\test\java' -Recurse -Filter 'NameOfClass*.java'
  Select-String -Path 'D:\CapsuleAI\backend\target\failsafe-reports\TEST-*.xml' -Pattern 'skipped="[1-9]' -List
  ```

- **Solution:** restore the test, or, if a rename was intended, update the guard list in `.github/workflows/backend-ci.yml` **in the same pull request** so a reviewer sees it. Never lower minimum counts to hide skipped tests.
- **Prevention:** search the workflow for a class name before renaming it.

### 10. HEIF tools are missing

- **Symptoms:**
  - CI: the HEIF installation step fails, or `HeifDecodingIT` fails because `CAPSULEAI_REQUIRE_HEIF=true` makes a missing decoder an error.
  - Image build: `heif-info --version` or `heif-convert --version` fails in the `RUN` step.
  - Smoke test: `FAIL  libheif tools do not run inside the image: …`.
  - At runtime: HEIC photo uploads answer `503 TEMPORARILY_UNAVAILABLE`.
- **Likely causes:** Ubuntu package names changed; a newer libheif (≥ 1.18) renamed the decoder to `heif-dec`; the base image moved to another Ubuntu release.
- **Commands:**

  ```powershell
  docker run --rm --network none --entrypoint sh capsuleai-backend:local -c 'for t in heif-info heif-convert heif-dec; do command -v $t || echo $t: not installed; done; heif-info --version | head -n 1'
  ```

  **Example output** for the current image: `/usr/bin/heif-info`, `/usr/bin/heif-convert`, `heif-dec: not installed`, `1.17.6`. That is correct: libheif 1.17 names the decoder `heif-convert`.

  > Windows PowerShell 5.1 removes double quotes inside arguments passed to programs, so the shell snippet above deliberately contains none.

- **Solution:** keep the base image on Ubuntu 24.04 (`-noble`), or update the packages and `CAPSULE_HEIF_DECODER` in `backend/Dockerfile` together with the workflow's HEIF installation. Locally on Windows, a skipped `HeifDecodingIT` is expected.
- **Prevention:** the smoke test checks the tools and decodes a real HEIC photo on every pull request.

---

## Part B — Docker image build

### 11. Docker build failure

- **Symptoms:** `docker build` stops with an error.
- **Likely causes:**
  - No network to Docker Hub or the Ubuntu archive: `failed to resolve source metadata for docker.io/docker/dockerfile:1`, `Temporary failure resolving 'archive.ubuntu.com'`.
  - Docker Hub pull limit reached locally: `toomanyrequests`.
  - Syntax errors after editing the Dockerfile.
- **Commands:**

  ```powershell
  docker build --progress=plain --file backend/Dockerfile --tag capsuleai-backend:local backend
  docker run --rm --volume "${PWD}:/repo" --workdir /repo hadolint/hadolint:latest hadolint backend/Dockerfile
  ```

- **Solution:** retry after network problems; `docker login` to Docker Hub with a free account raises the limit; fix the line hadolint reports.
- **Prevention:** lint Dockerfile changes and run the smoke test before pushing.

### 12. Executable JAR cannot be found

- **Symptoms:** `COPY failed: no source files were specified`/`lstat … target: no such file`; CI: `Expected exactly one target/capsuleai-backend-*.jar, found 0` (or `found 2`); container log: `no main manifest attribute`.
- **Likely causes:** no `package`/`verify` before `docker build`; a stale second JAR after a version change without `clean`; the wrong JAR copied (`.jar.original`).
- **Commands:**

  ```powershell
  Get-ChildItem 'D:\CapsuleAI\backend\target\*.jar*' | Select-Object Name, Length
  ```

- **Solution:** `.\mvnw.cmd --batch-mode --no-transfer-progress clean verify`, then build again.
- **Prevention:** always build after `clean verify`; keep the `capsuleai-backend-*.jar` pattern consistent with `artifactId` in `pom.xml`.

### 13. Incorrect Docker build context

- **Symptoms:** `transferring context` is tiny (a few kB) and `COPY` fails, or it is hundreds of MB.
- **Likely causes:** `docker build .` from the repository root (context = whole repository, no `.dockerignore` there, and `target/` is not at `backend/target`); building from inside `backend` with `--file backend/Dockerfile`.
- **Solution:** run from the repository root with context `backend`: `docker build --file backend/Dockerfile --tag capsuleai-backend:local backend`. The context transfer should be about 41 MB.
- **Prevention:** copy the exact command from [04 §10](04_Local_Build_and_Verification.md#10-build-the-docker-image). Note that a repository-root context would also send your root `.env` to the builder.

### 14. Incorrect .dockerignore configuration

- **Symptoms:** `COPY` fails although the JAR exists; or the context suddenly becomes large.
- **Likely causes:** the allowlist line `!target/capsuleai-backend-*.jar` was removed or no longer matches (renamed `artifactId`); the `**` line was removed (everything is sent again).
- **Solution:** restore the two lines:

  ```text
  **
  !target/capsuleai-backend-*.jar
  ```

- **Prevention:** treat `.dockerignore` as security-relevant; review changes to it.

---

## Part C — Running containers and configuration

### 15. Container exits immediately

- **Symptoms:** `status` shows `Exited (1)` or the backend keeps restarting; `start` reports it unhealthy.
- **Likely causes:** startup errors, see issues 16–21; exit code `137` = killed (out of memory or forced stop).
- **Commands:**

  ```powershell
  docker compose ps --all
  docker compose logs backend --tail 100
  docker inspect --format '{{.State.ExitCode}} OOMKilled={{.State.OOMKilled}}' capsuleai-teammate-backend-1
  ```

- **Solution:** find the first `ERROR`/`APPLICATION FAILED TO START` block in the log and go to the matching issue. For `OOMKilled=true`, give Docker Desktop more memory (**Settings → Resources**).
- **Prevention:** start with `capsuleai.ps1 start`, which waits for health and points to the logs.

### 16. Application cannot connect to PostgreSQL

- **Symptoms:** log: `Connection to localhost:5432 refused`, `UnknownHostException: postgres`, `HikariPool-1 - Connection is not available`.
- **Likely causes:** `CAPSULE_DB_URL` points to `localhost` (inside a container that is the backend itself); PostgreSQL not healthy; the backend started with `docker run` outside the Compose network.
- **Commands:**

  ```powershell
  docker compose ps postgres
  docker compose exec postgres pg_isready --username capsuleai
  docker compose exec backend getent hosts postgres
  ```

- **Solution:** use the unmodified `compose.yaml` (`jdbc:postgresql://postgres:5432/…`); start through Compose.
- **Prevention:** never use `localhost` for container-to-container connections.

### 17. Database authentication failure

- **Symptoms:** log: `FATAL: password authentication failed for user "capsuleai"`.
- **Likely causes:** `.env` was recreated, so `POSTGRES_PASSWORD` changed, but the database volume was initialised with the **old** password. PostgreSQL reads `POSTGRES_PASSWORD` only when it creates a new database.
- **Solution (pick one):**
  - Put the old password back into `.env` (from a backup of the file), then `start`.
  - Keep the new `.env` and set the database password to it. Open `psql` inside the container and use its hidden-input prompt, so the password never appears in your command history:

    ```powershell
    docker compose exec postgres psql --username capsuleai --dbname capsuleai
    # at the psql prompt:  \password capsuleai   (paste the POSTGRES_PASSWORD value from .env twice), then \q
    ```

  - If the data is disposable: `.\capsuleai.ps1 reset-data` (deletes all data).
- **Prevention:** never regenerate `.env` for an existing stack (`init` refuses to overwrite it); back it up privately.

### 18. Flyway migration failure

- **Symptoms:** backend exits; log contains `FlywayException`, `Migration V16__….sql failed`, `Validate failed: Migrations have failed validation`, `Migration checksum mismatch for migration version …`, or `Detected applied migration not resolved locally`.
- **Likely causes:** invalid SQL in a new migration; an applied migration was edited (checksum) or deleted; data that violates a new constraint.
- **Commands:**

  ```powershell
  docker compose logs backend | Select-String -Pattern 'Flyway|Migrat' | Select-Object -Last 20
  docker compose exec postgres psql --username capsuleai --dbname capsuleai -c 'select installed_rank, version, description, success from flyway_schema_history order by installed_rank'
  ```

- **Solution:**
  - Checksum mismatch: restore the original migration file and put the change in a **new** migration.
  - Failed new migration: fix it in a new build. On PostgreSQL a failed migration is rolled back, so the database stays at the previous version.
  - Constraint violations: add the default/backfill in the migration.
  - Do not delete rows from `flyway_schema_history` by hand.
- **Prevention:** [06 §2.3](06_Daily_Workflow_and_Version_Management.md#23-rules-for-writing-migrations-in-capsuleai); integration tests migrate a fresh database on every run.

### 19. Missing JWT signing secret

- **Symptoms:**
  - Compose refuses to start: `required variable CAPSULE_JWT_SIGNING_SECRET is missing a value: CAPSULE_JWT_SIGNING_SECRET is empty. Run "capsuleai.ps1 init" or set it in .env`.
  - `capsuleai.ps1`: `CAPSULE_JWT_SIGNING_SECRET is empty in .env`.
  - Backend log: `capsuleai.identity.access-token.signing-secret must decode to at least 32 bytes`.
- **Likely causes:** `.env` missing or created by hand without the secret; a value that is not Base64 or is too short.
- **Solution:** `.\capsuleai.ps1 init` (new `.env`), or generate a value and paste it into `.env`:

  ```powershell
  $b = New-Object byte[] 48; [System.Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($b); [Convert]::ToBase64String($b) | Set-Clipboard
  ```

  Changing the secret logs everyone out (existing tokens become invalid); data is unaffected.
- **Prevention:** use `init`; never share or commit `.env`.

### 20. Invalid Spring profile

- **Symptoms:** log: `No active profile set, falling back to 1 default profile: "default"`, followed by datasource errors (`Failed to determine a suitable driver class`).
- **Likely causes:** `SPRING_PROFILES_ACTIVE` removed or misspelled in a modified `compose.yaml`. Only `local` supplies the environment-variable-based configuration.
- **Commands:**

  ```powershell
  docker compose logs backend | Select-String -Pattern 'profile'
  ```

- **Solution:** restore `SPRING_PROFILES_ACTIVE: local` in `compose.yaml`. Expected log line: `The following 1 profile is active: "local"`.
- **Prevention:** the smoke test checks this log line on every pull request.

### 21. Incorrect environment variables

- **Symptoms:** unexpected behaviour; Compose warns `The "X" variable is not set. Defaulting to a blank string.`; a setting in `.env` seems ignored.
- **Likely causes:**
  - A **variable in your terminal session** overrides `.env`: Compose gives shell environment variables precedence. Example: an old `$env:CAPSULEAI_BACKEND_TAG`.
  - Typos in names (`CAPSULE_DB_URl`).
  - Empty values, which replace defaults with an empty string.
  - Edits not applied, because `docker compose restart` was used instead of `up`.
- **Commands** (names and non-secret values only):

  ```powershell
  Get-ChildItem Env: | Where-Object Name -Match '^(CAPSULE|POSTGRES|BACKEND|MAILPIT)' | Select-Object Name
  docker compose config --quiet                       # validates; prints nothing when OK
  docker compose exec backend env | Select-String -NotMatch 'PASSWORD|SECRET|TOKEN' | Select-String 'CAPSULE|SPRING|SERVER'
  ```

- **Solution:** remove stray terminal variables (`Remove-Item Env:\CAPSULEAI_BACKEND_TAG`) or open a new terminal; fix names; apply with `.\capsuleai.ps1 restart`.
- **Prevention:** keep settings in `.env` only. Do not share the full `docker compose config` output: it contains the resolved secrets.

### 22. Backend is inaccessible through localhost

- **Symptoms:** `curl: (7) Failed to connect`, `curl: (52) Empty reply from server`, or browser `ERR_CONNECTION_REFUSED` / `ERR_EMPTY_RESPONSE`.
- **Likely causes:**
  - The container is not running or not healthy yet.
  - The wrong port: `BACKEND_HOST_PORT` differs.
  - `SERVER_ADDRESS` was overridden to `127.0.0.1`: the app then listens only inside the container, so the request gets an empty reply. The smoke test detects this.
  - `https://` instead of `http://`.
  - The call comes from inside another container ([05 §9](05_Teammate_Setup_and_Usage.md#9-connect-your-frontend)).
  - `localhost` resolves to IPv6 `::1` while the port is published on IPv4 `127.0.0.1`.
- **Commands:**

  ```powershell
  docker compose ps backend
  docker compose port backend 8080
  curl.exe --verbose http://127.0.0.1:8080/
  Test-NetConnection 127.0.0.1 -Port 8080
  ```

- **Solution:** wait for `(healthy)`; use the port shown by `docker compose port`; try `http://127.0.0.1:8080`; remove any `SERVER_ADDRESS` override. (The smoke test reports this case as `No HTTP answer from … The application probably listens on 127.0.0.1 inside the container: check that SERVER_ADDRESS=0.0.0.0 is set in the image.`)
- **Prevention:** keep `SERVER_ADDRESS=0.0.0.0` from the Dockerfile; check `status` before testing.

### 23. Port is already allocated

- **Symptoms:**
  - `Bind for 127.0.0.1:8080 failed: port is already allocated`.
  - Or `ports are not available: … An attempt was made to access a socket in a way forbidden by its access permissions`.
- **Likely causes:**
  - Another program or container uses the port. Typical: your own `mvnw spring-boot:run` on 8080, or the developer stack's Mailpit on 8025.
  - Windows has reserved the port range for Hyper-V/WSL.
- **Commands:**

  ```powershell
  Get-NetTCPConnection -LocalPort 8080 -State Listen -ErrorAction SilentlyContinue | ForEach-Object { Get-Process -Id $_.OwningProcess }
  docker ps --filter publish=8080 --format '{{.Names}}'
  netsh interface ipv4 show excludedportrange protocol=tcp
  ```

- **Solution:** stop the other program, or change `BACKEND_HOST_PORT` / `MAILPIT_UI_HOST_PORT` / `POSTGRES_HOST_PORT` in `.env`, then `start`.
- **Prevention:** the teammate stack's defaults (`8080`, `8025`, `5434`) avoid the developer stack's PostgreSQL port `5433`, but Mailpit's `8025` is shared. Do not run both stacks on one computer without changing a port.

### 24. CORS configuration failure

- **Symptoms:** browser console: `has been blocked by CORS policy: Response to preflight request doesn't pass access control check`; the preflight `OPTIONS` request answers `403`.
- **Likely causes:**
  - The page's origin is not in `CAPSULE_CORS_ALLOWED_ORIGINS`.
  - `http://127.0.0.1:5173` and `http://localhost:5173` are **different** origins.
  - A trailing slash in the configured origin.
  - The setting was not applied (`docker compose restart` instead of `up`).
- **Commands** (replace the origin with your frontend's):

  ```powershell
  curl.exe --silent --output NUL --write-out '%{http_code}' --request OPTIONS --header 'Origin: http://localhost:5173' --header 'Access-Control-Request-Method: GET' http://localhost:8080/api/v1/wardrobe/garments
  ```

  `200` = allowed, `403` = not allowed.
- **Solution:** add the exact origin (scheme, host and port, no trailing slash) to `CAPSULE_CORS_ALLOWED_ORIGINS` in `.env`, then `.\capsuleai.ps1 restart`.
- **Prevention:** CORS concerns browsers only; Postman, curl and native mobile apps are not affected.

### 25. Mailpit is unreachable

- **Symptoms:** the password-reset request answers `202` but no email appears; `http://localhost:8025` does not load; backend log: `MailConnectException` / `Couldn't connect to host`.
- **Likely causes:**
  - The email address is not registered (the API answers `202` anyway, so it does not reveal which accounts exist).
  - Too many requests: by default at most 3 reset requests per email in 15 minutes.
  - `CAPSULE_MAIL_HOST` changed from `mailpit`.
  - Port 8025 is taken by **another** Mailpit (the developer stack), so you see the wrong inbox.
- **Commands:**

  ```powershell
  docker compose ps mailpit
  docker compose logs backend | Select-String -Pattern 'Mail' | Select-Object -Last 10
  docker compose port mailpit 8025
  ```

- **Solution:** register the address first; wait 15 minutes after repeated requests; restore `CAPSULE_MAIL_HOST: mailpit`; change `MAILPIT_UI_HOST_PORT` if 8025 is shared.
- **Prevention:** the smoke test checks email delivery on every pull request.

### 26. S3Mock bucket configuration failure

- **Symptoms:** photo uploads answer `503 TEMPORARILY_UNAVAILABLE`; backend log: `NoSuchBucket` or connection errors to the photo endpoint.
- **Likely causes:** `CAPSULE_PHOTO_BUCKET` differs from S3Mock's `COM_ADOBE_TESTING_S3MOCK_STORE_INITIAL_BUCKETS` (both `capsuleai-photos-local`); `CAPSULE_PHOTO_ENDPOINT` uses `localhost` instead of `http://s3mock:9090`; S3Mock not running.
- **Commands:**

  ```powershell
  docker compose ps s3mock
  docker compose logs s3mock --tail 30
  docker compose exec backend curl --silent http://s3mock:9090/
  ```

  The last command lists the buckets as XML; `capsuleai-photos-local` must appear.
- **Solution:** restore both values from the original `compose.yaml`, then `start`.
- **Prevention:** change the bucket name in both places or not at all.

---

## Part D — GHCR, versions and images

### 27. GHCR authentication failure

- **Symptoms:** `docker login ghcr.io` fails: `denied: denied` or `unauthorized`; or `error getting credentials` from the credential helper.
- **Likely causes:**
  - A **fine-grained** token (not supported by GHCR).
  - Your GitHub password typed instead of a token.
  - A missing `read:packages` scope.
  - An expired or deleted token.
  - A wrong username.
- **Investigate:** GitHub → **Settings → Developer settings → Personal access tokens → Tokens (classic)**: does the token exist, is it unexpired, and does it have `read:packages`?
- **Commands:**

  ```powershell
  docker logout ghcr.io
  docker login ghcr.io -u <your-github-username>
  ```

- **Solution:** create a new classic token with `read:packages` ([05 §3](05_Teammate_Setup_and_Usage.md#3-github-access-and-your-personal-access-token)). For credential-helper errors, restart Docker Desktop.
- **Prevention:** note the token's expiry date; renew before it expires.

### 28. permission_denied: write_package

- **Symptoms:** the `publish` job fails at the push: `denied: permission_denied: write_package`.
- **Likely causes:**
  - The package already existed before the workflow published it (for example from a manual push), so the repository's workflow has no write access.
  - `packages: write` was removed from the `publish` job.
- **Solution:** **Package settings → Manage Actions access → Add repository** → `CapsuleAI` → role **Write** ([03 §14](03_GitHub_Actions_and_GHCR_Setup.md#14-workflow-access-to-an-existing-package)); restore the job permissions; re-run.
- **Prevention:** never push images manually; review permission changes in the workflow.

### 29. denied: permission_denied

- **Symptoms:** a logged-in teammate's `docker pull` / `capsuleai.ps1 update` fails with `denied` or `denied: permission_denied`.
- **Likely causes:** their account has no access to the package; the invitation was not accepted; the token lacks `read:packages`.
- **Investigate:** the developer checks **Package settings → Manage access**: is the teammate listed with **Read**?
- **Solution:** grant Read access ([03 §13](03_GitHub_Actions_and_GHCR_Setup.md#13-grant-your-teammate-read-access)); the teammate accepts the invitation; log in again with a correct token.
- **Prevention:** grant access right after the first publication.

### 30. unauthorized

- **Symptoms:** `unauthorized: authentication required` when pulling.
- **Likely causes:** not logged in to `ghcr.io` on this computer; credentials removed (`docker logout`, Docker Desktop reset); a private package pulled anonymously.
- **Commands:**

  ```powershell
  docker login ghcr.io -u <your-github-username>
  ```

- **Solution:** log in, then retry the pull.
- **Prevention:** log in once per computer; renew expired tokens.

### 31. manifest unknown

- **Symptoms:** `manifest unknown`, `…:sha-1a2b3c4: not found`.
- **Likely causes:**
  - A typo in the tag.
  - A **short** commit id. Tags use the full 40-character id: `sha-<40 hex>`.
  - That commit was never published: pull request builds and `sprint_*` merges do not publish, and a waiting publish job may have been cancelled ([06 Scenario 12](06_Daily_Workflow_and_Version_Management.md#scenario-12--multiple-developers-merge-changes-close-together)).
  - The version was deleted from the package.
- **Commands:**

  ```powershell
  docker buildx imagetools inspect ghcr.io/luubinhdeptrai/capsuleai-backend:main
  git rev-parse <short-id>          # developer: expand a short id to the full id
  ```

- **Solution:** use `main` or a tag copied from the run summary or the package page; re-run the run whose publish was cancelled.
- **Prevention:** always copy tags; never type them.

### 32. Docker image architecture mismatch

- **Symptoms:** `The requested image's platform (linux/amd64) does not match the detected host platform (linux/arm64/v8)`; very slow startup; or `exec format error`.
- **Likely causes:** an Apple Silicon Mac or Windows on Arm; the image is built for `linux/amd64` only.
- **Commands:**

  ```powershell
  docker info --format '{{.Architecture}}'
  docker image inspect ghcr.io/luubinhdeptrai/capsuleai-backend:main --format '{{.Os}}/{{.Architecture}}'
  ```

- **Solution:** Docker Desktop emulates amd64. On Apple Silicon, enabling Docker Desktop's Rosetta emulation setting makes it faster. Expect a slower startup; the healthcheck allows 180 seconds.
- **Prevention / future work:** publish a multi-architecture image (`linux/amd64,linux/arm64`). That requires a different hand-over between jobs than `docker save`/`load`, and longer builds.

### 33. Teammate receives an outdated image

- **Symptoms:** `update` reports the same `Source revision`; new features missing.
- **Likely causes:**
  - The change was merged into a `sprint_*` branch, not `main`; only `main` publishes.
  - The `publish` job failed, or was cancelled while waiting.
  - `.env` pins a `sha-…` tag.
  - A terminal variable overrides the tag (issue 21).
- **Commands:**

  ```powershell
  powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 version
  Select-String -Path .\.env -Pattern '^CAPSULEAI_BACKEND_TAG='
  ```

  Developer: `git log origin/main -1 --format=%H` and the latest `main` run on the Actions tab.
- **Solution:** merge to `main`, or fix the failed publish; `.\capsuleai.ps1 use main`.
- **Prevention:** announce new versions with their `sha-…` tag after `publish` succeeds.

### 34. A new image is downloaded but the old container keeps running

- **Symptoms:** `docker pull` succeeded, but the behaviour is unchanged; `version` warns: `A different image for … has been downloaded, but the container still runs the old one.`
- **Likely causes:** `docker pull` / `docker compose pull` without `up`; or `docker compose start`/`restart`, which do not recreate containers.
- **Commands:**

  ```powershell
  docker inspect --format '{{.Image}}' capsuleai-teammate-backend-1
  docker image inspect --format '{{.Id}}' ghcr.io/luubinhdeptrai/capsuleai-backend:main
  ```

  Different IDs = old container.
- **Solution:** `.\capsuleai.ps1 start` (runs `docker compose up`, which recreates the backend).
- **Prevention:** use `update`, which pulls **and** recreates.

### 35. A previous image is incompatible with the current database schema

- **Symptoms:** after `use sha-<older>`, some requests fail with `500`; log: `PSQLException: ERROR: column "…" does not exist`, `null value in column "…" violates not-null constraint`; Flyway warns that the schema is newer than the latest available migration.
- **Likely causes:** newer migrations were not backward compatible (renamed/dropped columns, new `NOT NULL` columns without defaults).
- **Commands:**

  ```powershell
  docker compose exec postgres psql --username capsuleai --dbname capsuleai -c 'select version, description from flyway_schema_history order by installed_rank desc limit 5'
  git ls-tree --name-only <older-commit> backend/src/main/resources/db/migration/      # developer
  ```

- **Solution:** return to `main` (`use main`); or restore a backup taken before the newer version ([05 §13.3](05_Teammate_Setup_and_Usage.md#133-back-up-and-restore-the-database)); or fix forward with a compatible migration.
- **Prevention:** expand → migrate → contract ([06 §2.3](06_Daily_Workflow_and_Version_Management.md#23-rules-for-writing-migrations-in-capsuleai)); back up before switching versions.

---

## FAQ

★★★☆☆ — Important.

<details>
<summary>Do I have to start the pipeline manually?</summary>

No. Opening or updating a pull request to `main`/`sprint_*` runs `verify` and `image`; every push to `main` also runs `publish`.
</details>

<details>
<summary>Can I push an image to GHCR from my laptop to save time?</summary>

Don't. It bypasses all verification, the image would lack the CI labels, and a package created by a manual push may block the workflow from publishing (issue 28).
</details>

<details>
<summary>Does merging into sprint_05 publish an image?</summary>

No. Pull requests into `sprint_*` are verified, but only pushes to `main` publish.
</details>

<details>
<summary>Why is there no `latest` tag?</summary>

`latest` is ambiguous (latest of what?). `main` says exactly what it is: the newest verified build of the `main` branch. `sha-…` tags identify exact versions.
</details>

<details>
<summary>Why does GET http://localhost:8080/ return 401?</summary>

Every endpoint except registration, login, refresh and password reset requires a token, and there is no public health endpoint. 401 proves the server and its security chain are running; the container health check relies on exactly that.
</details>

<details>
<summary>How big are downloads?</summary>

The first pull is about 140 MB compressed for the backend plus the PostgreSQL, Mailpit and S3Mock images. Updates usually download only the changed application layer (the ~41 MB JAR, compressed in transit); the operating system and Java layers are reused.
</details>

<details>
<summary>Is my data safe when I update?</summary>

Yes. `update` recreates only the backend container; the database and photos live in volumes. Migrations change the schema forward; back up before updates that contain migrations.
</details>

<details>
<summary>Are any secrets inside the image?</summary>

No. The image contains the JAR, Java, libheif and non-secret settings (`SERVER_ADDRESS`, HEIF tool names). Database passwords and the JWT signing secret are supplied at runtime from `.env`.
</details>

<details>
<summary>Does CI touch my development database or Docker volumes?</summary>

No. CI runs on GitHub's machines. Locally, the smoke test uses its own randomly named Compose project and removes only that project's resources.
</details>

<details>
<summary>How long are images kept?</summary>

Until someone deletes them. Container storage on GHCR is currently free. Old versions can be deleted on the package page if you wish; keep any version a teammate might still use.
</details>

<details>
<summary>Can I run Docker commands from WSL?</summary>

Only if Docker Desktop's WSL integration is enabled for that distribution (**Docker Desktop → Settings → Resources → WSL integration**). PowerShell works without it.
</details>

<details>
<summary>Can the teammate run two backend versions at the same time?</summary>

Yes, with a second folder, different host ports in its `.env`, and a different project name: `docker compose --project-name capsuleai-teammate2 up --detach --wait`. Each project has its own volumes.
</details>

<details>
<summary>What happens if GitHub Actions or GHCR is down?</summary>

Nothing is published until it is back; re-run the run afterwards. The teammate's running backend is unaffected, because images are already downloaded.
</details>

## Key takeaways

- Read the **first** error; locate the job/step or the smoke test's `FAIL` line, then use the decision flow.
- Most container problems are configuration: `localhost` vs service names, shell variables overriding `.env`, a changed `POSTGRES_PASSWORD`, CORS origins.
- `denied` = no permission, `unauthorized` = not logged in, `manifest unknown` = no such tag.
- After pulling, recreate (`update`/`start`); after an older image, remember the database stays newer.

**Official references:** [Troubleshooting workflows](https://docs.github.com/en/actions/how-tos/monitor-workflows) · [Container registry](https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-container-registry) · [Docker Compose: environment variable precedence](https://docs.docker.com/compose/how-tos/environment-variables/envvars-precedence/) · [Flyway](https://documentation.red-gate.com/flyway) · [Testcontainers: supported Docker environments](https://java.testcontainers.org/supported_docker_environment/)
