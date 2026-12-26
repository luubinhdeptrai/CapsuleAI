# 01 — CI/CD Fundamentals and Architecture

> **Goal of this chapter:** understand, from first principles, every concept the CapsuleAI pipeline uses, and see where each one appears in this repository.
> **Prerequisites:** you know Java, Spring Boot, basic Linux, networking and Docker fundamentals.
> **Next:** [02 Implementation Walkthrough](02_Implementation_Walkthrough.md) explains the actual files line by line.

## Table of contents

1. [How to read this chapter](#1-how-to-read-this-chapter)
2. [DevOps and the software delivery pipeline](#2-devops-and-the-software-delivery-pipeline)
3. [CI, Continuous Delivery and Continuous Deployment](#3-ci-continuous-delivery-and-continuous-deployment)
4. [From source code to an executable JAR](#4-from-source-code-to-an-executable-jar)
5. [Automated testing as a gate](#5-automated-testing-as-a-gate)
6. [Docker images, containers and registries](#6-docker-images-containers-and-registries)
7. [GitHub Actions concepts](#7-github-actions-concepts)
8. [Artifacts and caches](#8-artifacts-and-caches)
9. [Secrets, variables, permissions and GITHUB_TOKEN](#9-secrets-variables-permissions-and-github_token)
10. [Publishing and pulling images](#10-publishing-and-pulling-images)
11. [The complete CapsuleAI journey](#11-the-complete-capsuleai-journey)
12. [Review questions](#12-review-questions)
13. [Key takeaways](#13-key-takeaways)

---

## 1. How to read this chapter

Each major concept follows the same structure:

| Heading | What it gives you |
| --- | --- |
| **What is it?** | A plain definition, often with an analogy first |
| **Why do we need it?** | The problem it solves |
| **How does it work?** | The mechanism |
| **Where in CapsuleAI?** | The exact file or job |
| **If missing or wrong** | The symptom you would see |
| **Remember** | The one or two facts to keep |
| **Check yourself** | A quick question to test your understanding |

The stars at the start of each section tell you how deeply to study it for your goal (implementing, operating and troubleshooting this pipeline):
★★★★★ essential · ★★★★☆ very important · ★★★☆☆ important · ★★☆☆☆ useful · ★☆☆☆☆ optional.

> **Conceptual vs. executable.** This chapter is conceptual. Commands appear only as illustrations. Executable step-by-step instructions are in [04](04_Local_Build_and_Verification.md) and [05](05_Teammate_Setup_and_Usage.md).

---

## 2. DevOps and the software delivery pipeline

### 2.1 DevOps

★★★☆☆ — Important.

- **What is it?** DevOps (Development + Operations) is a way of working where the people who write software also take responsibility for building, testing, releasing and running it, supported by automation. It is a culture and a set of practices, not a tool.
- **Why do we need it?** Without it, "it works on my machine" is where the developer's responsibility ends. Hand-offs are slow and errors are found late, by someone else.
- **How does it work?** Small, frequent changes; automation of every repeatable step (build, test, package, publish); fast feedback when something breaks; configuration kept in version control ("Infrastructure as Code").
- **Where in CapsuleAI?** You write the backend *and* the workflow that tests and packages it. The pipeline definition, Dockerfile and teammate Compose file live in Git next to the Java code.
- **If missing:** your teammate would need your laptop's exact Java, Maven, libheif and database setup, plus your instructions, to run the backend.
- **Remember:** DevOps = shared ownership + automation + fast feedback.
- **Check yourself:** Why is the `ops/teammate/compose.yaml` file an example of Infrastructure as Code? *(Answer: it describes the runtime environment as a reviewed, versioned text file instead of manual setup steps.)*

### 2.2 Software delivery pipeline

★★★★★ — Essential.

- **What is it?** An automated sequence of stages that every code change passes through, from commit to a usable product. Think of an **airport security line**: every bag goes through the same scanners in the same order, and a bag that fails a check never reaches the plane.
- **Why do we need it?** Humans forget steps, skip tests when in a hurry, and do things slightly differently each time. A pipeline does the same thing every time and records the result.
- **How does it work?** Stages run in order. Each stage consumes the previous stage's output and adds a guarantee. If any stage fails, the later ones do not run.
- **Where in CapsuleAI?** `.github/workflows/backend-ci.yml`: `verify` → `image` → `publish`.
- **If missing:** an image could be published from code that does not compile, or from a JAR whose tests failed.
- **Remember:** later stages trust earlier stages *only because* a failure stops the pipeline.
- **Check yourself:** If `verify` fails, does `publish` run? *(No: `image` needs `verify`, and `publish` needs `image`.)*

```mermaid
flowchart LR
    code["Source code<br/>in Git"] --> build["Build<br/>compile + package"]
    build --> test["Test<br/>unit, architecture,<br/>integration"]
    test --> pkg["Package<br/>Docker image"]
    pkg --> smoke["Verify package<br/>container smoke test"]
    smoke --> pub["Publish<br/>container registry"]
    pub --> use["Use<br/>teammate pulls and runs"]
    test -. "any failure stops everything after it" .-> stop(["Pipeline stops"])
```

---

## 3. CI, Continuous Delivery and Continuous Deployment

★★★★★ — Essential.

### 3.1 Continuous Integration (CI)

- **What is it?** Every developer integrates (merges) their work into a shared branch frequently, and **every integration is verified automatically** by building and testing it.
- **Why do we need it?** Integration problems grow with time. Two branches that diverge for weeks produce painful merges and surprising failures. CI keeps the shared branch always buildable and tested.
- **How does it work?** A server (here: GitHub Actions) watches the repository. On every push or pull request it checks out the code, builds it and runs the test suite, then reports pass/fail back to the pull request.
- **Where in CapsuleAI?** The `verify` job: `bash ./mvnw --batch-mode --no-transfer-progress clean verify` plus the guard that requires the named test reports.
- **If missing:** a pull request could be merged although `ConcurrentBulkImportIT` fails; `main` would be broken for everyone.
- **Remember:** CI answers "is this change safe to integrate?"
- **Check yourself:** Is running tests only on your laptop CI? *(No. CI means automatic verification of every integration on a shared, neutral machine.)*

### 3.2 Continuous Delivery

- **What is it?** Every change that passes the pipeline produces a **releasable artifact** that *could* be deployed at any time, but a human decides when (and whether) to deploy it.
- **Why do we need it?** Releasing becomes boring and safe because the release candidate already exists and has been verified.
- **How does it work?** After CI passes, the pipeline packages the application in its final form and stores it in an artifact repository.
- **Where in CapsuleAI?** The `image` and `publish` jobs: a verified Docker image is stored in GHCR. Your teammate decides when to pull it.

### 3.3 Continuous Deployment

- **What is it?** Every change that passes the pipeline is **automatically deployed** to a running environment (often production) without human approval.
- **Where in CapsuleAI?** **Nowhere, by design.** The task scope excludes servers, AWS, Kubernetes and automatic deployment to the teammate's computer.

### 3.4 Comparison

| | Continuous Integration | Continuous Delivery | Continuous Deployment |
| --- | --- | --- | --- |
| Question answered | Is the change correct? | Is a release candidate ready? | Is it running for users? |
| Output | Test results | A stored, verified artifact | A running new version |
| Human step | Review and merge | Decide when to deploy/pull | None |
| CapsuleAI | `verify` job | `image` + `publish` jobs → GHCR | Not implemented |

> **Boundaries vary.** Organizations draw these lines differently. Some call "build the Docker image" part of CI; others call only "deploy to staging" Continuous Delivery. **In this repository:** CI = `verify` (code and tests); Continuous Delivery = `image` (package + verify the package) and `publish` (store it in GHCR). Delivery ends in the registry.

---

## 4. From source code to an executable JAR

★★★★☆ — Very important.

### 4.1 Source code, build and compilation

- **Source code** is the human-readable Java in `backend/src/main/java` plus resources such as `application.properties` and the Flyway migrations in `backend/src/main/resources/db/migration`.
- **Compilation** turns `.java` files into `.class` bytecode that the Java Virtual Machine (JVM) executes. `javac` does this; Maven runs it for you.
- **Build** is the whole process of producing something runnable from source: resolve dependencies, compile, copy resources, run tests, package.

### 4.2 Maven and the Maven Wrapper

- **What is it?** Maven is the build tool; it follows a fixed **lifecycle** of phases. The **Maven Wrapper** (`mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`) downloads and runs the exact Maven version the project pins (3.9.16), so every machine builds the same way.
- **Why?** "Works with my Maven version" problems disappear. CI and your laptop run identical Maven.
- **Where in CapsuleAI?** `backend/mvnw` (CI runs `bash ./mvnw`), `backend/mvnw.cmd` (Windows).

```mermaid
flowchart TB
    src["src/main/java<br/>src/main/resources"] --> compile["compile<br/>javac to .class"]
    compile --> testc["test-compile"]
    testc --> test["test<br/>Surefire runs *Test<br/>unit + architecture"]
    test --> package["package<br/>spring-boot-maven-plugin<br/>builds executable JAR"]
    package --> it["integration-test<br/>Failsafe runs *IT<br/>Testcontainers PostgreSQL"]
    it --> verify["verify<br/>Failsafe fails the build<br/>if any IT failed"]
    verify --> jar[("target/capsuleai-backend-<br/>0.0.1-SNAPSHOT.jar")]
```

Running a phase runs **all earlier phases**. `clean verify` first deletes `target/`, then runs everything up to `verify`. That is why CI uses it: no stale output, every test runs.

### 4.3 JAR packaging and the executable JAR

- **What is it?** A JAR (Java ARchive) is a ZIP file of classes and resources. Spring Boot's plugin creates an **executable ("fat") JAR**: your classes *plus every dependency* (Spring, Tomcat, PostgreSQL driver, AWS SDK, …) and a launcher, so `java -jar app.jar` is enough to run it.
- **Where in CapsuleAI?** `backend/target/capsuleai-backend-0.0.1-SNAPSHOT.jar` (~41 MB). The small `…jar.original` next to it is the plain JAR without dependencies; it is not executable and is excluded from the image.
- **If wrong:** copying the `.original` JAR into the image would fail at startup with "no main manifest attribute".
- **Remember:** the executable JAR is the **build artifact** everything else is built from.

### 4.4 Build artifacts

- **What is it?** Any file a build produces that is used later: the JAR, test reports, the Docker image.
- **Principle — build once, promote the same artifact:** build the JAR once, test it, and use *that exact file* for the image; then publish *that exact image*. Rebuilding later could produce something different from what was tested.
- **Where in CapsuleAI?** `verify` uploads the JAR; `image` downloads it and builds from it; `image` saves the tested image; `publish` loads it and checks its ID before pushing.

---

## 5. Automated testing as a gate

★★★★☆ — Very important.

| Test kind | Runner | Example in CapsuleAI | Needs Docker? |
| --- | --- | --- | --- |
| Unit tests (`*Test`) | Maven Surefire, phase `test` | `GarmentEntryValidatorTest` | No |
| Architecture tests | Surefire | `ArchitectureDependencyTest`, `PersistenceOwnershipSqlTest` | No |
| Integration tests (`*IT`) | Maven Failsafe, phases `integration-test` + `verify` | `BulkImportApiIT`, `DatabaseSchemaOwnershipIT` | Yes (Testcontainers) |
| Container smoke test | `ops/ci/container-smoke-test.sh` | Register, log in, upload HEIC, create garment | Yes (Compose) |

- **Testcontainers** starts real, disposable PostgreSQL (and S3Mock/Mailpit) containers for integration tests, so tests use the real database engine instead of a fake. That is why the CI runner must have Docker.
- **Database migration compatibility** is tested twice: every IT starts from an empty database and runs all Flyway migrations, and the smoke test checks that all 15 migrations were applied in the container.
- **The report guard** in `verify` requires specific report files with minimum test counts and zero failures/errors/skips. It catches the silent failure mode where a test class stops running at all.
- **Remember:** tests are the gate. The pipeline is only as trustworthy as the tests behind it, which is why none were weakened.

---

## 6. Docker images, containers and registries

★★★★★ — Essential.

### 6.1 Docker image

- **What is it?** An immutable, layered package containing everything needed to run a program: a minimal operating system, the Java runtime, native libraries and your JAR, plus metadata (default command, user, environment). Analogy: a **frozen, sealed meal kit**: same contents every time it is opened.
- **Why?** It removes "install Java 21, install libheif, set these variables" from your teammate's to-do list. The environment *is* the package.
- **How does it work?** A `Dockerfile` lists instructions. Each filesystem-changing instruction creates a **layer**. Layers are stacked, cached and shared between images.
- **Where in CapsuleAI?** `backend/Dockerfile`. Layers: Ubuntu 24.04 + Temurin 21 JRE (base), libheif tools (8.4 MB), an app user, the JAR (41.5 MB).
- **If missing/wrong:** without libheif in the image, HEIC uploads answer `503`; with the wrong `server.address`, the API is unreachable.
- **Remember:** an image is a template; it does nothing until you run it.
- **Check yourself:** Is your `.env` file inside the image? *(No, and it must never be: configuration is supplied when a container starts.)*

### 6.2 Docker container

- **What is it?** A running (or stopped) instance of an image: a process with its own filesystem view, network interface and environment variables. Analogy: the meal kit, **opened and being cooked**.
- **How does it work?** Linux namespaces isolate the process; a thin writable layer sits on top of the read-only image layers. On Windows, Docker Desktop runs these Linux containers inside a lightweight VM (WSL 2).
- **Where in CapsuleAI?** `capsuleai-teammate-backend-1`, `capsuleai-teammate-postgres-1`, … on the teammate's computer; `capsuleai-smoke-<random>-backend-1` during CI.
- **Remember:** deleting a container deletes its writable layer. Data that must survive lives in **volumes** (here `pgdata` and `s3mockdata`).

### 6.3 Container registry

- **What is it?** A server that stores images and serves them over HTTPS, like **Maven Central for Docker images**. GitHub Container Registry (GHCR) at `ghcr.io` is GitHub's registry.
- **Why?** Your teammate needs a place to download the image from, with access control.
- **Where in CapsuleAI?** `ghcr.io/luubinhdeptrai/capsuleai-backend`, private by default.

### 6.4 Image names, tags, IDs and digests

★★★★★ — Essential (you will use these daily).

```text
ghcr.io / luubinhdeptrai / capsuleai-backend : sha-876181ebb800c6c46f17d54e3cf393fddaed2b76
└─┬───┘   └─────┬──────┘   └──────┬───────┘   └──────────────────┬───────────────────────┘
registry    namespace        repository name                    tag
           (GitHub owner)
```

| Term | Meaning | CapsuleAI example | Can it change? |
| --- | --- | --- | --- |
| Registry | Server hostname | `ghcr.io` | — |
| Namespace | Owner inside the registry | `luubinhdeptrai` (lowercase) | — |
| Repository | The image's name | `capsuleai-backend` | — |
| Tag | A human-friendly **pointer** to one image | `main`, `sha-<40-hex>` | **Yes**: a tag can be moved |
| Mutable tag | A tag the pipeline moves on purpose | `main` | Moves to each newer verified build |
| Immutable-by-convention tag | A tag the pipeline never moves | `sha-<commit>` | No (by our convention) |
| Git commit SHA | 40-hex ID of a source revision | `876181eb…` | Never |
| Image ID | Local identifier of an image: the hash of its configuration (classic image store) or of its manifest (containerd image store, the default in current Docker Desktop) | `sha256:9810a9…` | Never for the same content |
| Digest | Content hash of the image manifest **in a registry** | `sha256:4462…` | Never: content-addressed |

- **Content-addressed reference:** `ghcr.io/luubinhdeptrai/capsuleai-backend@sha256:<digest>` always means exactly the same bytes, forever. A tag is a bookmark; a digest is a fingerprint.
- **Version selection:** use `main` for "newest verified", `sha-<commit>` for "this exact source revision", a digest for "these exact bytes".
- **Rollback:** pick an older `sha-<commit>` tag. Images can go back; **databases do not** go back automatically ([06](06_Daily_Workflow_and_Version_Management.md)).

---

## 7. GitHub Actions concepts

★★★★★ — Essential.

### 7.1 The vocabulary

| Concept | What it is | CapsuleAI |
| --- | --- | --- |
| **Workflow** | A YAML file in `.github/workflows/` describing automation | `backend-ci.yml`, named "Backend CI/CD" |
| **Event** | Something that happens on GitHub and can start a workflow | `push` to `main`; `pull_request` to `main` or `sprint_*` |
| **Job** | A group of steps that runs on one fresh machine | `verify`, `image`, `publish` |
| **Step** | One command (`run:`) or one action (`uses:`) inside a job | "Build and run required verification" |
| **Runner** | The virtual machine executing a job | GitHub-hosted `ubuntu-24.04` |
| **Action** | A reusable, published step | `actions/checkout`, `docker/login-action` |
| **Expression** | `${{ … }}` evaluated by GitHub before/while running | `${{ github.event_name == 'pull_request' }}` |
| **Context** | Data available to expressions | `github`, `needs`, `steps`, `secrets`, `runner` |

### 7.2 Workflow, event and job

- **What is it?** A **workflow** is a recipe; an **event** is the doorbell that starts it; **jobs** are the cooks, each in a separate, clean kitchen (runner).
- **How does it work?** When you push, GitHub reads the workflow file *from that commit*, checks whether the event matches `on:`, and starts the jobs. Jobs run **in parallel by default**; `needs:` makes them wait for each other. Each job starts on a **brand-new VM**: nothing on disk survives from a previous job, which is why we pass files with artifacts.
- **Where in CapsuleAI?** `image` has `needs: verify`; `publish` has `needs: image` and an `if:` that allows only `main` pushes.
- **If wrong:** without `needs`, `publish` could run in parallel with `verify` and push an untested image.
- **Check yourself:** Can the `image` job read `backend/target/` produced by `verify`? *(No. Different VM. It downloads the `backend-executable-jar` artifact instead.)*

```mermaid
sequenceDiagram
    actor Dev as Developer
    participant Git as Local Git
    participant GH as GitHub
    participant GA as GitHub Actions
    Dev->>Git: commit on a feature branch
    Dev->>GH: git push, open pull request to main or sprint_05
    GH->>GA: pull_request event
    GA->>GA: verify, then image (no publish)
    GA-->>GH: check results on the pull request
    Dev->>GH: merge the green pull request
    GH->>GA: push event on main
    GA->>GA: verify, image, publish
    GA-->>GH: run summary with image tags and digest
```

### 7.3 Runner

- **What is it?** A machine that executes jobs. GitHub-hosted runners are fresh VMs with many tools preinstalled (Docker, Docker Compose, Java, PowerShell 7, `jq`, …) and are destroyed after the job.
- **Where in CapsuleAI?** `runs-on: ubuntu-24.04` everywhere. Ubuntu 24.04 was chosen to match the image's OS so libheif behaves the same in tests and in the container.

### 7.4 Action

- **What is it?** A packaged step someone else wrote, referenced with `uses: owner/repo@ref`.
- **Security:** an action runs with your job's permissions. CapsuleAI **pins each action to a full commit SHA** (a tag such as `v7` can be moved by its owner; a SHA cannot), with the human-readable version in a comment: `actions/checkout@3d3c42e…  # v7.0.1`.

### 7.5 Pull request verification workflow

```mermaid
flowchart TD
    pr["Pull request to main or sprint_*"] --> v["verify<br/>Maven clean verify + report guard"]
    v -->|"fails"| red1["Red check on the PR<br/>fix and push again"]
    v -->|"passes"| i["image<br/>build image from the verified JAR<br/>run the 18-check smoke test"]
    i -->|"fails"| red2["Red check on the PR"]
    i -->|"passes"| green["Green checks<br/>ready for review"]
    green --> skip["publish: skipped<br/>pull requests never publish"]
```

---

## 8. Artifacts and caches

★★★★☆ — Very important.

| | Artifact | Cache |
| --- | --- | --- |
| **What** | Files a job uploads for later jobs or for humans | Files reused to make *future runs* faster |
| **Example** | `backend-executable-jar`, `capsuleai-backend-image`, `backend-test-reports` | `~/.m2/repository` (Maven dependencies) |
| **Created by** | `actions/upload-artifact` | `actions/setup-java` with `cache: maven` |
| **Guaranteed?** | Yes, within its retention period | No: a cache miss just means a slower build |
| **Correctness depends on it?** | Yes (it *is* the thing being promoted) | Never |
| **Retention** | JAR and image: 1 day; test reports: repository default | Evicted when unused for 7 days or over 10 GB per repository |

- **Why artifacts exist:** jobs run on separate VMs, so an artifact is the only way to hand the verified JAR to `image` and the tested image to `publish`.
- **Why the short retention:** on private repositories Actions artifacts share a storage quota with GitHub Packages ([03 §19](03_GitHub_Actions_and_GHCR_Setup.md#19-usage-limits-and-costs)). The handed-over files are only needed during the run.

```mermaid
flowchart LR
    jar[("backend/target/<br/>capsuleai-backend-*.jar")] --> ctx["Docker build context<br/>backend/ filtered by .dockerignore<br/>only the JAR passes"]
    ctx --> df["backend/Dockerfile"]
    base["eclipse-temurin:21-jre-noble"] --> df
    df --> img["Image capsuleai-backend:candidate<br/>+ OCI labels: source, revision, version"]
    img --> smoke["Smoke test"]
    smoke --> tar[("capsuleai-backend-image.tar<br/>artifact, main only")]
```

---

## 9. Secrets, variables, permissions and GITHUB_TOKEN

★★★★★ — Essential.

### 9.1 Secrets and variables

- **Secret:** an encrypted value (password, token) stored in GitHub (Settings → Secrets and variables → Actions) and injected into a workflow as `${{ secrets.NAME }}`. GitHub masks it in logs.
- **Variable:** a non-secret configuration value (`${{ vars.NAME }}`), visible in logs.
- **CapsuleAI needs neither.** The only credential is `GITHUB_TOKEN`, which GitHub creates automatically. The smoke test generates its own throwaway database password and JWT signing key for each run.

### 9.2 Permissions and GITHUB_TOKEN

- **What is it?** At the start of every job, GitHub creates a temporary token (`GITHUB_TOKEN`) scoped to this repository. It expires when the job ends (or after 24 hours at most). The workflow's `permissions:` key decides what it may do.
- **Why?** You never need to put your personal token into GitHub. If a job's token leaked, it would be short-lived and limited.
- **How does it work?** CapsuleAI sets `permissions: contents: read` for the whole workflow. Only the `publish` job raises it to `contents: read` + `packages: write`. Pull requests from forks never receive write permissions regardless of the workflow.
- **Where in CapsuleAI?** `docker/login-action` receives `password: ${{ secrets.GITHUB_TOKEN }}` in the `publish` job.
- **If wrong:** without `packages: write` the push fails with `denied: permission_denied: write_package`; with write permission on every job, a malicious pull request could try to push images.
- **Remember:** least privilege: read everywhere, write in one job that runs only on `main`.
- **Check yourself:** Why doesn't your teammate use `GITHUB_TOKEN`? *(It exists only inside workflow jobs. A person uses their own personal access token.)*

### 9.3 Configuration categories

| Category | Example | Where it lives |
| --- | --- | --- |
| Build-time configuration | Base image, libheif packages, `SERVER_ADDRESS=0.0.0.0` | `backend/Dockerfile` (in Git, inside the image) |
| CI verification configuration | `CAPSULEAI_REQUIRE_HEIF=true`, generated smoke-test secrets | Workflow file and smoke script (secrets generated per run) |
| Image publishing credentials | `GITHUB_TOKEN` with `packages: write` | Created by GitHub per job; never stored |
| Container runtime configuration | `CAPSULE_DB_URL`, `CAPSULE_JWT_SIGNING_SECRET` | Environment variables when the container starts |
| Developer local configuration | Root `.env`, `CAPSULE_DB_PASSWORD` in your terminal | Your computer only, Git-ignored |
| Teammate local configuration | `ops/teammate/.env` | Teammate's computer only, Git-ignored |

---

## 10. Publishing and pulling images

★★★★★ — Essential.

- **Publishing (push):** uploading an image's layers and manifest to a registry under a name and tag. Only layers the registry does not already have are uploaded.
- **Pulling:** downloading an image (only missing layers) to the local Docker image store.

```mermaid
sequenceDiagram
    participant Pub as publish job (runner)
    participant GHCR as ghcr.io
    participant Mate as Teammate Docker Desktop
    Pub->>GHCR: docker login with GITHUB_TOKEN
    Pub->>GHCR: docker push capsuleai-backend:sha-COMMIT
    GHCR-->>Pub: digest sha256 of the manifest
    Pub->>GHCR: docker push capsuleai-backend:main (only if newer)
    Note over GHCR: Package stays private<br/>access: repository + invited users
    Mate->>GHCR: docker login with own classic PAT (read:packages)
    Mate->>GHCR: docker compose pull backend
    GHCR-->>Mate: manifest + missing layers
    Mate->>Mate: docker compose up recreates the backend container
```

---

## 11. The complete CapsuleAI journey

★★★★★ — Essential.

```mermaid
flowchart TD
    a["1 You edit Java code in VS Code"] --> b["2 Local check: mvnw clean verify"]
    b --> c["3 git push, open pull request"]
    c --> d["4 verify job: compile, 1,174 tests, report guard, JAR artifact"]
    d --> e["5 image job: docker build from that JAR"]
    e --> f["6 smoke test: PostgreSQL, Mailpit, S3Mock, register, login, HEIC, garment, email, graceful stop"]
    f --> g["7 Review and merge into main"]
    g --> h["8 Same pipeline again on main, then publish job"]
    h --> i["9 ghcr.io: sha-COMMIT tag, main tag moved forward"]
    i --> j["10 Teammate: capsuleai.ps1 update"]
    j --> k["11 Docker pulls new layers, recreates backend container"]
    k --> l["12 Flyway migrates the teammate database, backend serves localhost:8080"]
```

| Step | Runs on |
| --- | --- |
| 1–3 | Your Windows computer (VS Code, PowerShell, Git) |
| 4–6, 8 | GitHub-hosted Ubuntu runner (step 5 inside Docker's build environment, step 6 inside containers) |
| 9 | GitHub Container Registry |
| 10–12 | Teammate's computer (PowerShell, Docker Desktop, containers) |

---

## 12. Review questions

<details>
<summary>1. What is the difference between Continuous Delivery and Continuous Deployment, and which one does CapsuleAI implement?</summary>

Continuous Delivery produces a verified, releasable artifact and lets a human decide when to use it. Continuous Deployment deploys automatically. CapsuleAI implements Continuous Delivery: verified images are stored in GHCR and the teammate chooses when to pull. There is no automatic deployment.
</details>

<details>
<summary>2. Why does the image job download a JAR instead of running Maven again?</summary>

"Build once, promote the same artifact." The JAR from `verify` is the one all 1,174 tests ran against. Building again would cost time and could produce a different JAR (different dependency resolution, different time, different runner), which would then be untested.
</details>

<details>
<summary>3. A tag and a digest both identify an image. When would you use each?</summary>

A tag (`main`, `sha-…`) is a readable, movable pointer: good for "newest" or "this commit". A digest (`@sha256:…`) is a content hash that can never point to anything else: use it when you must be certain the bytes are identical, for example when reproducing a bug.
</details>

<details>
<summary>4. Why does the pipeline need artifacts at all?</summary>

Each job runs on a separate, fresh virtual machine. Files do not carry over. Artifacts are the mechanism to hand the JAR from `verify` to `image`, and the tested image from `image` to `publish`.
</details>

<details>
<summary>5. Which job has write access to packages, and why only that one?</summary>

Only `publish`, which runs only for pushes to `main` in the upstream repository. Least privilege: pull requests (which can contain untrusted code) never get a token that can publish.
</details>

<details>
<summary>6. Is a Maven dependency cache required for a correct build?</summary>

No. A cache only speeds up later runs. On a cache miss Maven downloads dependencies again; the result is the same.
</details>

## 13. Key takeaways

- A pipeline is a sequence of gates; a failure stops everything after it.
- CI = verify every change. Continuous Delivery = keep a verified artifact ready. CapsuleAI stops at the registry.
- Build the JAR once; build the image once; publish the image that was tested.
- Images are templates, containers are running instances, volumes keep data, registries distribute images.
- Tags are pointers (`main` moves, `sha-…` does not); digests are fingerprints.
- `GITHUB_TOKEN` is temporary and scoped; only `publish` may write packages.

**Official references:** [Understanding GitHub Actions](https://docs.github.com/en/actions/get-started/understand-github-actions) · [Docker overview](https://docs.docker.com/get-started/docker-overview/) · [Maven lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html) · [Spring Boot executable JARs](https://docs.spring.io/spring-boot/specification/executable-jar/index.html) · [Testcontainers](https://java.testcontainers.org/) · [OCI image spec annotations](https://github.com/opencontainers/image-spec/blob/main/annotations.md)
