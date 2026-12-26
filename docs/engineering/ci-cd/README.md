# CapsuleAI Backend CI/CD — Start Here

> **Audience:** the CapsuleAI backend developer (you) and, for the teammate chapter, the teammate who runs the backend image.
> **Scope:** Continuous Integration and Continuous Delivery of the backend Docker image to GitHub Container Registry (GHCR). There is **no deployment** to any server.

## Table of contents

1. [Purpose](#1-purpose)
2. [System overview](#2-system-overview)
3. [Architecture diagram](#3-architecture-diagram)
4. [Technology stack](#4-technology-stack)
5. [Prerequisites](#5-prerequisites)
6. [Recommended reading order](#6-recommended-reading-order)
7. [Quick start](#7-quick-start)
8. [Who is responsible for what](#8-who-is-responsible-for-what)
9. [Current limitations](#9-current-limitations)
10. [First-time setup checklist](#10-first-time-setup-checklist)
11. [Key takeaways](#11-key-takeaways)

---

## 1. Purpose

★★★★★ — Essential.

This documentation explains the automated pipeline that turns every change to the CapsuleAI backend into a **tested Docker image** that your teammate can download and run, without Java, Maven or the source code.

The pipeline answers three questions automatically, every time code changes:

| Question | Answered by |
| --- | --- |
| Does the code compile and do all 1,174 automated tests pass? | The `verify` job (Maven `clean verify`) |
| Does the packaged application actually start and work inside a container? | The `image` job (Docker build + container smoke test) |
| Can my teammate get exactly this version? | The `publish` job (push to `ghcr.io`), for `main` only |

## 2. System overview

★★★★★ — Essential.

```text
You push code / open a PR
        │
        ▼
GitHub Actions: verify ──► image ──► publish (main only) ──► ghcr.io/luubinhdeptrai/capsuleai-backend
        │                     │                                          │
   1,174 tests,          Docker image built from the           Teammate: docker login, then
   executable JAR        verified JAR + 18 container          capsuleai.ps1 start / update / use
                         smoke checks
```

The important files (all explained in [02 Implementation Walkthrough](02_Implementation_Walkthrough.md)):

| File | Role |
| --- | --- |
| [`.github/workflows/backend-ci.yml`](../../../.github/workflows/backend-ci.yml) | The pipeline definition (three jobs) |
| [`backend/Dockerfile`](../../../backend/Dockerfile) | How the verified JAR becomes a runtime image |
| [`backend/.dockerignore`](../../../backend/.dockerignore) | Lets only the JAR into the Docker build |
| [`ops/ci/container-smoke-test.sh`](../../../ops/ci/container-smoke-test.sh) | Starts the image with its services and tests real API calls |
| [`ops/teammate/`](../../../ops/teammate/README.md) | Everything the teammate needs: Compose file, `.env` template, PowerShell helper, README |

## 3. Architecture diagram

★★★★★ — Essential.

```mermaid
flowchart TB
    dev["Backend developer<br/>VS Code, PowerShell, Docker Desktop"]
    gh["GitHub repository<br/>luubinhdeptrai/CapsuleAI"]
    subgraph actions["GitHub Actions: Backend CI/CD workflow"]
        direction LR
        verify["verify<br/>Maven clean verify<br/>1,174 tests + report guard"]
        image["image<br/>Docker build from verified JAR<br/>container smoke test"]
        publish["publish<br/>main pushes only<br/>packages: write"]
    end
    ghcr[("GitHub Container Registry<br/>ghcr.io/luubinhdeptrai/capsuleai-backend")]
    mate["Teammate computer<br/>Docker Desktop + ops/teammate"]

    dev -->|"git push / pull request"| gh
    gh -->|"triggers"| actions
    verify -->|"executable JAR artifact"| image
    image -->|"tested image artifact"| publish
    actions -->|"publish: docker push, main + sha tags"| ghcr
    ghcr -->|"docker pull"| mate
```

Pull requests stop after `image`: they verify everything but **never publish**. Only a push to `main` (normally a merged pull request) reaches `publish`.

## 4. Technology stack

★★★☆☆ — Important.

| Technology | Version used | Role in the pipeline |
| --- | --- | --- |
| Java (Eclipse Temurin) | 21 | Compiles and runs the backend |
| Spring Boot | 4.1.1 | Application framework; produces the executable JAR |
| Maven Wrapper | Maven 3.9.16 via `mvnw` | Build and test lifecycle |
| JUnit, Testcontainers, ArchUnit | See `backend/pom.xml` | Unit, integration and architecture tests |
| Docker / Docker Compose v2 | Docker Desktop / runner Docker | Image build, smoke test, teammate runtime |
| Base image | `eclipse-temurin:21-jre-noble` (Ubuntu 24.04) | Java runtime inside the container |
| libheif | 1.17 (Ubuntu 24.04 package) | HEIC/HEIF photo decoding inside the image |
| PostgreSQL | `postgres:17.11-bookworm` | Database (teammate stack, smoke test) |
| Mailpit | `axllent/mailpit:v1.27.11` | Captures password-reset emails locally |
| S3Mock | `adobe/s3mock:5.1.0` | Local S3-compatible photo storage |
| GitHub Actions | Hosted `ubuntu-24.04` runners | Runs the pipeline |
| GitHub Container Registry | `ghcr.io` | Stores published images (private by default) |

Pinned GitHub Actions (full commit SHAs, version in a comment): `actions/checkout` v7.0.1, `actions/setup-java` v6.3.0, `actions/upload-artifact` v7.0.2, `actions/download-artifact` v8.0.2, `docker/login-action` v4.8.0.

## 5. Prerequisites

★★★★☆ — Very important.

**Backend developer (you):** Windows 11, PowerShell, JDK 21, Docker Desktop (Linux containers), Git, VS Code, and admin rights on the GitHub repository. Optional: WSL Ubuntu or Git Bash for running the smoke test script locally.

**Teammate:** Docker Desktop, a GitHub account with Read access to the `capsuleai-backend` package, and a classic personal access token with only `read:packages`. Nothing else.

## 6. Recommended reading order

★★★★★ — Essential.

| # | Document | Read it when | Priority |
| --- | --- | --- | --- |
| 1 | This README | Now | ★★★★★ |
| 2 | [01 CI/CD Fundamentals and Architecture](01_CI_CD_Fundamentals_and_Architecture.md) | Before changing anything; concepts from first principles | ★★★★★ |
| 3 | [03 GitHub Actions and GHCR Setup](03_GitHub_Actions_and_GHCR_Setup.md) | Before the first merge to `main` (manual GitHub settings) | ★★★★★ |
| 4 | [04 Local Build and Verification](04_Local_Build_and_Verification.md) | Before opening a pull request | ★★★★★ |
| 5 | [02 Implementation Walkthrough](02_Implementation_Walkthrough.md) | When you want to understand or modify a file | ★★★★☆ |
| 6 | [05 Teammate Setup and Usage](05_Teammate_Setup_and_Usage.md) | Send to your teammate; read it once yourself | ★★★★☆ |
| 7 | [06 Daily Workflow and Version Management](06_Daily_Workflow_and_Version_Management.md) | After the first successful publication | ★★★★☆ |
| 8 | [07 Troubleshooting and FAQ](07_Troubleshooting_and_FAQ.md) | Whenever something fails | ★★★☆☆ (reference) |

The teammate's short version is [ops/teammate/README.md](../../../ops/teammate/README.md).

## 7. Quick start

★★★★★ — Essential.

**You (once, before the first publication):** complete [the checklist in section 10](#10-first-time-setup-checklist).

**You (every change):**

```powershell
# Windows PowerShell, repository root
Set-Location 'D:\CapsuleAI\backend'
.\mvnw.cmd --batch-mode --no-transfer-progress clean verify   # all tests, ~12 minutes
# then push your branch and open a pull request; GitHub Actions does the rest
```

**Teammate (once):**

```powershell
# in the folder that contains compose.yaml, .env.example and capsuleai.ps1
docker login ghcr.io -u <their-github-username>          # password: their classic PAT (read:packages)
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 init
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 start
```

The backend then answers at `http://localhost:8080` and test emails appear at `http://localhost:8025`.

## 8. Who is responsible for what

★★★★☆ — Very important.

| Backend developer (you) | GitHub Actions (automatic) | Teammate |
| --- | --- | --- |
| Write code and tests; run `clean verify` locally | Run `verify` on every pull request and `main` push | Install Docker Desktop |
| Open pull requests; fix failing checks | Build the image from the verified JAR | Create their own classic PAT (`read:packages`) |
| Merge only green pull requests into `main` | Smoke-test the image with PostgreSQL, Mailpit and S3Mock | `docker login ghcr.io` with their own account |
| One-time GitHub settings (see 03) | Publish `sha-<commit>` and move `main` forward (main only) | Keep their `.env` private |
| Grant the teammate Read access to the package | Write a run summary with pull commands | `update` to receive new versions; `use` to pick one |
| Tell the teammate about migrations and breaking API changes | Refuse to publish if anything above failed | Report bugs with the image tag/revision (`version`) |

## 9. Current limitations

★★★☆☆ — Important.

- **No deployment.** The pipeline ends at GHCR by design. Nothing runs on a server.
- **One architecture.** The image is `linux/amd64`. On Apple Silicon or Windows on Arm it runs through emulation (slower). See [07 Troubleshooting](07_Troubleshooting_and_FAQ.md#32-docker-image-architecture-mismatch).
- **No semantic versions.** Versions are `main` (moving) and `sha-<commit>` (fixed). Releases such as `v1.0.0` can be added later.
- **Local services only.** The teammate stack uses Mailpit and S3Mock, never real email or Amazon S3, and the weather provider is off.
- **Database rollbacks are manual.** An older image does not undo migrations made by a newer one ([06 Scenario 10–11](06_Daily_Workflow_and_Version_Management.md#scenario-10--i-need-to-return-to-a-previous-backend-image)).
- **First run on GitHub is unverified until you merge.** Everything was verified locally (see the final implementation report); the GitHub-hosted run and the first GHCR publication need the manual checks in [03](03_GitHub_Actions_and_GHCR_Setup.md).

## 10. First-time setup checklist

★★★★★ — Essential. Details for every item are in [03 GitHub Actions and GHCR Setup](03_GitHub_Actions_and_GHCR_Setup.md).

- [ ] **VS Code / PowerShell:** run `.\mvnw.cmd clean verify` and the local image build + smoke test once ([04](04_Local_Build_and_Verification.md)).
- [ ] **GitHub:** Settings → Actions → General: Actions allowed ([03 §1](03_GitHub_Actions_and_GHCR_Setup.md#1-check-that-github-actions-is-enabled)); Workflow permissions = the restricted, read-only option ([03 §2](03_GitHub_Actions_and_GHCR_Setup.md#2-configure-repository-actions-permissions)).
- [ ] **GitHub:** open a pull request with these changes; confirm `verify` and `Build and smoke-test image` pass and that `Publish image to GHCR` is **skipped**.
- [ ] **GitHub:** merge into `main`; confirm `Publish image to GHCR` succeeds and the run summary shows the image.
- [ ] **GitHub:** find the package under your profile → **Packages** → `capsuleai-backend`; confirm it is **Private** and linked to the repository.
- [ ] **GitHub:** package settings → grant your teammate the **Read** role ([03 §13](03_GitHub_Actions_and_GHCR_Setup.md#13-grant-your-teammate-read-access)).
- [ ] **GitHub (recommended):** add a branch ruleset for `main` requiring the two checks ([03 §18](03_GitHub_Actions_and_GHCR_Setup.md#18-recommended-branch-protection)).
- [ ] **Send the teammate** the four files in `ops/teammate/` (not your `.env`) and [05 Teammate Setup](05_Teammate_Setup_and_Usage.md).
- [ ] **Teammate:** create a classic PAT with `read:packages`, `docker login ghcr.io`, `init`, `start`.

## 11. Key takeaways

- Pull requests **verify**; only `main` **publishes**. Nothing is deployed.
- The JAR is built **once**, tested, and the **same** JAR becomes the image; the **same** image is published.
- `sha-<commit>` tags never change; `main` always points to the newest verified `main` build and never moves backwards.
- Publishing uses GitHub's temporary `GITHUB_TOKEN`. Nobody shares personal tokens, `.env` files or secrets.

**Official references:** [GitHub Actions documentation](https://docs.github.com/en/actions) · [Working with the Container registry](https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-container-registry) · [Docker documentation](https://docs.docker.com/) · [Docker Compose](https://docs.docker.com/compose/)
