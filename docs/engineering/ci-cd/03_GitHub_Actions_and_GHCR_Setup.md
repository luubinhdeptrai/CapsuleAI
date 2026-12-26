# 03 — GitHub Actions and GHCR Setup

> **Goal:** configure GitHub so the workflow can run and publish, find the published image, and give your teammate access, assuming you have never used GitHub Actions or GitHub Packages before.
> **Where:** almost everything here happens **on the GitHub website**. Steps marked **Manual step (GitHub website)** are things only you can do; nothing in the repository does them for you.
> Repository: `https://github.com/luubinhdeptrai/CapsuleAI` · Image: `ghcr.io/luubinhdeptrai/capsuleai-backend`

## Table of contents

0. [Overview: required vs. optional](#0-overview-required-vs-optional)
1. [Check that GitHub Actions is enabled](#1-check-that-github-actions-is-enabled)
2. [Configure repository Actions permissions](#2-configure-repository-actions-permissions)
3. [How GITHUB_TOKEN is created and used](#3-how-github_token-is-created-and-used)
4. [Do you need repository secrets?](#4-do-you-need-repository-secrets)
5. [Permissions the workflow requires](#5-permissions-the-workflow-requires)
6. [How GHCR works](#6-how-ghcr-works)
7. [Do you need to create the package manually?](#7-do-you-need-to-create-the-package-manually)
8. [The first image publication](#8-the-first-image-publication)
9. [Locate the published image](#9-locate-the-published-image)
10. [Inspect available image versions](#10-inspect-available-image-versions)
11. [Configure package visibility](#11-configure-package-visibility)
12. [Manage inherited permissions](#12-manage-inherited-permissions)
13. [Grant your teammate Read access](#13-grant-your-teammate-read-access)
14. [Workflow access to an existing package](#14-workflow-access-to-an-existing-package)
15. [Verify that the workflow published successfully](#15-verify-that-the-workflow-published-successfully)
16. [Inspect failed runs](#16-inspect-failed-runs)
17. [Re-run failed jobs](#17-re-run-failed-jobs)
18. [Recommended branch protection](#18-recommended-branch-protection)
19. [Usage limits and costs](#19-usage-limits-and-costs)
20. [Review questions](#20-review-questions)
21. [Key takeaways](#21-key-takeaways)

> GitHub occasionally renames buttons. The labels below were checked against the official documentation in December 2026. If a label differs slightly, look for the same section name.

---

## 0. Overview: required vs. optional

★★★★★ — Essential.

| # | Item | Required? | When |
| --- | --- | --- | --- |
| 1 | Actions enabled | **Required** | Before opening the pull request |
| 2 | Workflow permissions set to read-only default | Recommended (the workflow works either way) | Before opening the pull request |
| 4 | Repository secrets | **Not needed** | — |
| 7 | Create the package manually | **Not needed** (the first publication creates it) | — |
| 8, 15 | Watch the first publication | **Required** | After the first merge to `main` |
| 11 | Confirm the package is private | **Required** check | After the first publication |
| 13 | Give the teammate Read access | **Required** (unless inherited, §12) | After the first publication |
| 14 | Manage Actions access | Only if the package existed before the workflow | Only when publishing fails with `permission_denied` |
| 18 | Branch ruleset for `main` | Recommended | Any time after the first green run |

---

## 1. Check that GitHub Actions is enabled

★★★★☆ — Very important.

> **Manual step (GitHub website).**

1. Open `https://github.com/luubinhdeptrai/CapsuleAI`.
2. Click **Settings** (top bar of the repository; on narrow screens it is in the **⋯** menu).
3. In the left sidebar, click **Actions** → **General**.
4. Under **Actions permissions**, make sure Actions is **not** disabled.
   - Simplest: allow all actions and reusable workflows.
   - If you prefer a restriction, choose **Allow luubinhdeptrai, and select non-luubinhdeptrai, actions and reusable workflows**, then allow actions created by GitHub (`actions/checkout`, `actions/setup-java`, `actions/upload-artifact`, `actions/download-artifact`) and add `docker/login-action@*` to the allowed list.
5. Click **Save** if you changed anything.
6. Click the repository's **Actions** tab. If Actions is enabled, you see the list of workflow runs (or a "Get started" page if none ran yet).

**Expected result:** after you push a branch and open a pull request, a run of **Backend CI/CD** appears on the **Actions** tab within seconds.

---

## 2. Configure repository Actions permissions

★★★★☆ — Very important.

> **Manual step (GitHub website).** Recommended, not required.

Same page: **Settings → Actions → General**, scroll to **Workflow permissions**.

1. Select the **restricted** option, which gives `GITHUB_TOKEN` only **read access to `contents` and `packages`** by default.
2. Leave **Allow GitHub Actions to create and approve pull requests** **unchecked**.
3. Click **Save**.

**Why it is safe:** `backend-ci.yml` declares `permissions:` explicitly. When a workflow declares permissions, the job token receives exactly those (anything unlisted is `none`), so the repository default does not matter for this workflow. The restricted default protects you if someone adds a workflow without a `permissions:` block later.

On the same page, the **artifact and log retention** setting (the docs call it *checks, workflow run, status, artifact and log retention*) defaults to **90 days**. It applies to the `backend-test-reports` artifact; the JAR and image artifacts override it with `retention-days: 1`.

---

## 3. How GITHUB_TOKEN is created and used

★★★★★ — Essential.

- **Created:** automatically by GitHub at the start of **each job**, for this repository only.
- **Lifetime:** until the job finishes (and at most 24 hours).
- **Scopes:** whatever `permissions:` grants for that job.
- **Used by CapsuleAI:** only in the `publish` job:

  ```yaml
      - name: Log in to GitHub Container Registry
        uses: docker/login-action@8aa5831fb8d48d8f76594c7ddde61ae58019f550 # v4.8.0
        with:
          registry: ghcr.io
          username: ${{ github.actor }}
          password: ${{ secrets.GITHUB_TOKEN }}
  ```

- **You do nothing to create it.** You never see its value; it is masked in logs.

```mermaid
flowchart TB
    subgraph gh["GitHub"]
        repo["Repository CapsuleAI"]
        pkg["Package capsuleai-backend<br/>private, linked to the repository"]
        repo -. "linked, access inherited" .-> pkg
    end
    subgraph run["Workflow run on main"]
        tok["GITHUB_TOKEN<br/>publish job only<br/>contents: read, packages: write<br/>expires when the job ends"]
    end
    owner["You (owner)<br/>Admin on the package"]
    mate["Teammate<br/>Read role on the package"]
    pat["Teammate's classic PAT<br/>scope read:packages"]
    tok -->|"docker push"| pkg
    owner -->|"package settings: visibility, access"| pkg
    mate --> pat
    pat -->|"docker login ghcr.io, docker pull"| pkg
```

---

## 4. Do you need repository secrets?

★★★☆☆ — Important.

**No.** Do not create any repository secrets for this pipeline.

| Value | How it is provided |
| --- | --- |
| Registry credential | `GITHUB_TOKEN`, automatic |
| Smoke-test database password | Generated randomly per run by `ops/ci/container-smoke-test.sh`, masked |
| Smoke-test JWT signing key | Generated randomly per run, masked |
| Your personal access token | **Never** used by the workflow; never store it as a secret for this |

---

## 5. Permissions the workflow requires

★★★★☆ — Very important.

| Job | Runs on | Permissions | Reason |
| --- | --- | --- | --- |
| `verify` | Pull requests + `main` pushes | `contents: read` | Check out code |
| `image` | Pull requests + `main` pushes | `contents: read` | Check out Dockerfile, smoke script, Compose file |
| `publish` | `main` pushes only | `contents: read`, `packages: write` | Push to GHCR |

Pull requests from **forks** always receive a read-only token from GitHub, whatever the workflow requests, and `publish` never runs for pull requests anyway.

---

## 6. How GHCR works

★★★★☆ — Very important.

- **Address:** `ghcr.io/<owner>/<image>`. Here `ghcr.io/luubinhdeptrai/capsuleai-backend`. Names are always lowercase.
- **Ownership:** the package belongs to your **personal account** (`luubinhdeptrai`), not to the repository, but it is **linked** to the repository. The workflow adds the label `org.opencontainers.image.source=https://github.com/luubinhdeptrai/CapsuleAI`, and publication with `GITHUB_TOKEN` from this repository links it.
- **Authentication:**
  - Workflows: `GITHUB_TOKEN`.
  - People: a **personal access token (classic)**. GHCR does **not** support fine-grained personal access tokens. Scopes: `read:packages` to pull, `write:packages` to push, `delete:packages` to delete.
- **Visibility:** private (only people with access) or public (anyone can pull). New personal-account packages start **private**.
- **Roles on a personal-account package:** **Read** ("Can download package"), **Write** ("Can upload and download"), **Admin** ("Can upload, download, delete, and manage"). Teams cannot be added to personal-account packages; you add individual people.

---

## 7. Do you need to create the package manually?

★★★☆☆ — Important.

**No.** GHCR creates the package `capsuleai-backend` the first time an image is pushed to `ghcr.io/luubinhdeptrai/capsuleai-backend`. Do **not** push anything manually from your computer before the workflow does: a package created by a manual push is not automatically writable by the workflow (see §14).

---

## 8. The first image publication

★★★★★ — Essential.

What happens when your first pull request with these changes is merged into `main`:

1. The merge creates a push to `main` → **Backend CI/CD** starts.
2. `verify` (about 12–15 minutes) and `image` (about 3–5 minutes) run exactly as on the pull request, and `image` additionally saves the image.
3. `publish` logs in, pushes `sha-<commit>`, finds no `main` tag yet ("first publication"), and pushes `main`.
4. GHCR creates the **private** package `capsuleai-backend`, linked to the repository.

**Example output** (lines from the `publish` job log, values shortened):

```text
Image ID matches the smoke-tested image: sha256:9810a9…
Published ghcr.io/luubinhdeptrai/capsuleai-backend:sha-1a2b3c4d… (sha256:5e6f…)
No main tag exists yet: this is the first publication.
```

The run summary then reports the `main` tag as "moved to this build (previously: `none`)".

> **After the first publication, check §11 (visibility) and §13 (teammate access).**

---

## 9. Locate the published image

★★★★☆ — Very important.

Any of these:

- **Your profile:** click your profile picture → **Your profile** → **Packages** tab → `capsuleai-backend`.
- **The repository page:** right sidebar → **Packages** → `capsuleai-backend` (appears once the package is linked).
- **Direct link:** `https://github.com/users/luubinhdeptrai/packages/container/package/capsuleai-backend`
- **The run summary:** Actions tab → the `main` run → the summary shows the image, tags, digest and pull commands.

---

## 10. Inspect available image versions

★★★☆☆ — Important.

**Website:** package page → the versions list (link to view all versions). Each version shows its tags (`main`, `sha-…`) and digest.

**Command line** (PowerShell; requires `docker login ghcr.io` with your own classic PAT, see [05 §4](05_Teammate_Setup_and_Usage.md#4-sign-in-to-ghcr)):

```powershell
docker buildx imagetools inspect ghcr.io/luubinhdeptrai/capsuleai-backend:main
```

**Example output:**

```text
Name:      ghcr.io/luubinhdeptrai/capsuleai-backend:main
MediaType: application/vnd.oci.image.manifest.v1+json
Digest:    sha256:5e6f…
```

The media type may also be `application/vnd.docker.distribution.manifest.v2+json`, depending on the runner's Docker image store. Both are normal.

**Optional, GitHub CLI** (`gh` with the `read:packages` scope: `gh auth refresh --scopes read:packages`):

```powershell
gh api /users/luubinhdeptrai/packages/container/capsuleai-backend/versions --jq '.[] | {tags: .metadata.container.tags, created: .created_at}'
```

---

## 11. Configure package visibility

★★★★☆ — Very important.

> **Manual step (GitHub website).** Keep the package **private**, unless you deliberately decide otherwise.

1. Package page → **Package settings** (gear, right side).
2. Scroll to **Danger Zone**. The **Change visibility** button shows the current state.
3. **Expected:** private. Do not change it.

> **Warning:** "Once you make a package public, you cannot make it private again." (GitHub documentation). A public image exposes the full compiled backend to anyone. There is no need for this: your teammate gets access as a person (§13).

---

## 12. Manage inherited permissions

★★★☆☆ — Important.

A linked package can **inherit access from the repository**: for example, "a user who has read access to the linked repository will also have read access to the package."

- **Where:** **Package settings** → the section **Manage access** (called **Inherited access** while inheritance is on) → checkbox **Inherit access from repository (recommended)**.
- **If your teammate is already a collaborator** on `CapsuleAI`, inheritance already lets them pull. Collaborators on a personal repository can also push to the repository, so treat this as "they are trusted with the code anyway".
- **If your teammate is not a collaborator** (they only need to run the backend), leave inheritance as it is and add them directly with the **Read** role (§13). This gives the least access: they can pull the image but cannot see the source.

---

## 13. Grant your teammate Read access

★★★★★ — Essential.

> **Manual step (GitHub website).** Do this only after the first publication (the package must exist).

1. Package page → **Package settings**.
2. Under **Manage access** / **Inherited access**, click **Invite teams or people**.
3. Search for your teammate's GitHub username and select it.
4. In the **Role** drop-down, choose **Read**.
5. Your teammate receives an invitation (email / GitHub notifications). They must **accept** it before pulling works.

**Verify:** the person appears in the access list with role **Read**. Your teammate then follows [05 Teammate Setup](05_Teammate_Setup_and_Usage.md).

> **Never** share your own token. The teammate creates their own classic token with only `read:packages`.

---

## 14. Workflow access to an existing package

★★☆☆☆ — Useful (only if publishing fails with `permission_denied`).

**When needed:** the package `capsuleai-backend` was created **before** the workflow published it (for example by a manual `docker push` with your token), so the repository's workflow has no write access. The `publish` job then fails with `denied: permission_denied: write_package` or a similar `403`.

> **Manual step (GitHub website).**

1. Package page → **Package settings**.
2. Under **Manage Actions access**, click **Add repository**.
3. Search for and select `CapsuleAI`.
4. In the **Role** drop-down, choose **Write**.
5. Re-run the failed workflow (§17).

---

## 15. Verify that the workflow published successfully

★★★★★ — Essential.

1. **Actions** tab → **Backend CI/CD** → the newest run on `main`.
2. All three jobs show a green check: `verify`, `Build and smoke-test image`, `Publish image to GHCR`.
3. The run **Summary** shows a section **Backend image published to GHCR** like this (**example**, values shortened), followed by ready-to-copy pull commands:

   | Item | Value |
   | --- | --- |
   | Commit | `1a2b3c4d…` |
   | Commit tag | `ghcr.io/luubinhdeptrai/capsuleai-backend:sha-1a2b3c4d…` |
   | Digest | `sha256:5e6f…` |
   | `main` tag | moved to this build (previously: `0f9e8d7c…`) |

   If `main` reads "unchanged: it already points to the newer commit …", a newer `main` build was already published. That is correct behaviour, not an error.

4. The package page shows a new version tagged `main` and `sha-<commit>`.
5. Optional, from your computer (after `docker login ghcr.io` with **your** classic PAT that has `read:packages`):

   ```powershell
   docker pull ghcr.io/luubinhdeptrai/capsuleai-backend:main
   docker image inspect ghcr.io/luubinhdeptrai/capsuleai-backend:main --format '{{json .Config.Labels}}'
   ```

   The `org.opencontainers.image.revision` label must equal the merged commit (`git rev-parse origin/main`).

---

## 16. Inspect failed runs

★★★★☆ — Very important.

1. **Actions** tab → left sidebar **Backend CI/CD** → click the red run.
2. The **Summary** page shows the job graph (`verify` → `Build and smoke-test image` → `Publish image to GHCR`) and **annotations** (lines starting with `::error::` in our scripts appear here).
3. Click the failed job → expand the step with the red ✗. Collapsible groups such as **Container diagnostics** (smoke-test failure) contain `docker compose ps` and the last log lines.
4. For test failures: scroll to the bottom of the Summary page → **Artifacts** → download **`backend-test-reports`** (uploaded even when tests fail) and open the XML/TXT files of the failing class.

**Optional, GitHub CLI:**

```powershell
gh run list --workflow backend-ci.yml --limit 5
gh run view <run-id> --log-failed
gh run download <run-id> --name backend-test-reports --dir .\ci-reports
```

The decision tree for each failure type is in [07 Troubleshooting](07_Troubleshooting_and_FAQ.md#ci-failure-decision-flow).

---

## 17. Re-run failed jobs

★★★★☆ — Very important.

On a run's page, open the **Re-run jobs** menu:

| Option | Use it when |
| --- | --- |
| **Re-run failed jobs** | A temporary problem (network, registry hiccup) broke a job; successful jobs are kept |
| **Re-run all jobs** | You want the whole pipeline again, or the run is older than one day (see the note) |
| Re-run icon next to one job (left sidebar) | Repeat exactly one job |
| **Enable debug logging** checkbox | Adds detailed runner and step logs to the re-run |

Facts from GitHub's documentation:

- A re-run "will also use the same `GITHUB_SHA` (commit SHA) and `GITHUB_REF` (git ref) of the original event". **Re-running never picks up new code.** To test a fix, push a new commit.
- Re-runs are possible "up to 30 days after its initial run".
- Re-running an **old** `main` run is safe: `publish` re-pushes that run's `sha-…` tag but will not move `main` backwards (forward-only check).

> **Note:** the JAR and image artifacts are kept for **1 day**. If `publish` failed and more than a day has passed, **Re-run failed jobs** cannot download the image any more. Use **Re-run all jobs** instead.

---

## 18. Recommended branch protection

★★★☆☆ — Important (recommended, optional).

A branch **ruleset** makes GitHub refuse merges into `main` until the checks pass.

> **Manual step (GitHub website).**

1. **Settings** → left sidebar, under *Code, planning, and automation*: **Rules** → **Rulesets**.
2. **New ruleset** → **New branch ruleset**.
3. **Ruleset name:** `main`.
4. **Enforcement status:** change **Disabled** to **Active**.
5. **Target branches:** **Add a target** → include the default branch (`main`).
6. Under the branch rules:
   - Enable **Require a pull request before merging**. If you are the only reviewer, set required approvals to **0** (otherwise you cannot merge your own pull requests).
   - Enable **Require status checks to pass**. Add the checks **`verify`** and **`Build and smoke-test image`**: type each name and add it. A check name appears in the list only after it has run once (open the pull request first).
   - Keep **Block force pushes** enabled.
7. Click **Create**.

> **Do not** require `Publish image to GHCR`: it never runs on pull requests, so a pull request could never satisfy it.

**Verify:** open a pull request; the merge button stays disabled until both checks are green.

---

## 19. Usage limits and costs

★★★☆☆ — Important.

Figures from GitHub's official documentation as of December 2026. **Prices and quotas change**; check the linked pages before relying on them.

**First, check the repository's visibility:** the label next to the repository name shows **Public** or **Private**.

| Item | Public repository | Private repository, GitHub Free |
| --- | --- | --- |
| Actions minutes (standard GitHub-hosted runners) | Free | Included monthly amount ($12 of compute ≈ 2,000 Linux minutes); billing above it requires a payment method and budget |
| GHCR storage and bandwidth | Free | Container registry storage and bandwidth are currently free; GitHub promises at least one month's notice before this changes |
| Actions artifact storage | Free | Shares the account's 500 MB storage allowance (with other package types), measured over time (GB-hours) |
| Actions cache | 10 GB per repository; entries unused for 7 days are evicted | same |

**Rough estimate for CapsuleAI (estimate, not measured on GitHub):** a pull request run ≈ 15–20 runner minutes (`verify` + `image`); a `main` run ≈ 18–25 minutes. A new push to a pull request cancels the old run, saving minutes. Thirty pull request runs and fifteen `main` runs in a month ≈ 1,000 minutes.

**Storage notes:**

- JAR (~41 MB) and image (~140 MB) artifacts expire after 1 day, so they occupy storage only briefly.
- `backend-test-reports` (~7 MB uncompressed per run) uses the repository's retention (default 90 days). If storage becomes tight on a private repository, lower the retention in **Settings → Actions → General**.
- Watch usage at **your profile picture → Settings → Billing and licensing**.

**Other limits that matter here:**

| Limit | Value | Effect on CapsuleAI |
| --- | --- | --- |
| Job execution time | 6 hours | Our jobs time out much earlier (20/20/15 minutes) |
| Workflow run time | 35 days | Not relevant |
| Concurrent jobs (Free) | 20 | Not relevant for one repository |
| GHCR layer size | 10 GB per layer | The whole image is about 140 MB compressed |
| GHCR upload timeout | 10 minutes | A push takes seconds from a runner |
| Docker Hub pull limits | Not applied to GitHub-hosted runners pulling public images. Locally: 100 pulls per 6 hours anonymous, 200 for a free Personal account | `postgres`, `mailpit`, `s3mock` and the base image come from Docker Hub |

**Official references:** [Actions billing](https://docs.github.com/en/billing/concepts/product-billing/github-actions) · [Packages billing](https://docs.github.com/en/billing/concepts/product-billing/github-packages) · [Actions limits](https://docs.github.com/en/actions/reference/limits) · [Docker Hub usage limits](https://docs.docker.com/docker-hub/usage/)

---

## 20. Review questions

<details>
<summary>1. Which secret must you create for publishing to work?</summary>

None. `GITHUB_TOKEN` is created automatically per job, and the `publish` job requests `packages: write`.
</details>

<details>
<summary>2. Your teammate gets "denied" when pulling. You granted them Read. What do you check first?</summary>

Whether they accepted the invitation, and whether they logged in with a **classic** token that has `read:packages` (fine-grained tokens do not work with GHCR). See [07](07_Troubleshooting_and_FAQ.md).
</details>

<details>
<summary>3. Why not make the package public to save the token step?</summary>

A public package cannot be made private again, and it exposes the backend to everyone. Per-person Read access is enough.
</details>

<details>
<summary>4. You fixed a bug and clicked "Re-run all jobs" on the failed run. The failure persists. Why?</summary>

A re-run uses the original commit. Push the fix as a new commit.
</details>

<details>
<summary>5. Why must "Publish image to GHCR" not be a required status check?</summary>

It runs only for pushes to `main`, never for pull requests, so a pull request could never satisfy the requirement.
</details>

## 21. Key takeaways

- No secrets, no manual package creation: the first `main` publication creates a **private** package linked to the repository.
- After it: confirm **private**, invite the teammate with **Read**, optionally add a ruleset requiring `verify` and `Build and smoke-test image`.
- Re-runs reuse the original commit; artifacts for promotion live for one day.
- Costs: free on public repositories; on private Free repositories, watch Actions minutes and artifact storage.

**Official references:** [Managing GitHub Actions settings for a repository](https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/enabling-features-for-your-repository/managing-github-actions-settings-for-a-repository) · [GITHUB_TOKEN](https://docs.github.com/en/actions/concepts/security/github_token) · [Working with the Container registry](https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-container-registry) · [Configuring a package's access control and visibility](https://docs.github.com/en/packages/learn-github-packages/configuring-a-packages-access-control-and-visibility) · [Creating rulesets](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-rulesets/creating-rulesets-for-a-repository) · [Re-running workflows and jobs](https://docs.github.com/en/actions/how-tos/manage-workflow-runs/re-run-workflows-and-jobs)
