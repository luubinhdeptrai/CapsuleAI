# 06 — Daily Workflow and Version Management

> **Goal:** know what to do, and what happens, in the everyday situations of developing with this pipeline: features, pull requests, failures, new images, updates, specific versions, bugs, rollbacks, database migrations and simultaneous merges.
> **Prerequisites:** [01](01_CI_CD_Fundamentals_and_Architecture.md) (concepts), [04](04_Local_Build_and_Verification.md) (local checks), [05](05_Teammate_Setup_and_Usage.md) (teammate commands).

## Table of contents

1. [How versions, containers, schemas and volumes relate](#1-how-versions-containers-schemas-and-volumes-relate)
2. [Database migration compatibility](#2-database-migration-compatibility)
3. [The twelve scenarios](#3-the-twelve-scenarios)
4. [Daily checklists](#4-daily-checklists)
5. [Review questions](#5-review-questions)
6. [Key takeaways](#6-key-takeaways)

---

## 1. How versions, containers, schemas and volumes relate

★★★★★ — Essential.

| Thing | Where it lives | Changes when | Goes back when you "roll back"? |
| --- | --- | --- | --- |
| **Source commit** | Git (`main`) | You merge | Only if you revert in Git |
| **Image version** (`sha-<commit>`) | GHCR, then the teammate's Docker image store | Every successful `main` pipeline | Yes: select an older tag |
| **`main` tag** | GHCR | Moves forward to each newer verified build | Never automatically; a `git revert` produces a newer build |
| **Running container** | Teammate's Docker | Recreated by `update`, `use`, `start` after a change | Yes, recreated from the selected image |
| **Database schema** (Flyway version) | Inside the `pgdata` volume | When a backend with new migrations starts | **No** |
| **Data** (accounts, garments, photos) | Volumes `pgdata`, `s3mockdata` | Through the API | **No** (only by restoring a backup) |

```mermaid
flowchart LR
    v1["Image sha-A<br/>contains migrations V1..V15"] -->|"start on empty volume"| s15[("Database at V15")]
    s15 -->|"update to sha-B<br/>(adds V16)"| s16[("Database at V16")]
    s16 -->|"use sha-A again"| still[("Database still at V16<br/>sha-A runs against a newer schema")]
```

The key point: **images are replaceable, volumes are persistent.** Switching images is instant and reversible; schema changes travel forward only.

---

## 2. Database migration compatibility

★★★★★ — Essential.

### 2.1 What happens at startup

- **What:** Spring Boot runs **Flyway** before the application starts. Flyway compares the migration files packaged in the JAR (`backend/src/main/resources/db/migration`, currently `V1__…` to `V15__…`) with the table `flyway_schema_history` in the database and applies the missing ones in order.
- **Validation:** Flyway checks that every applied migration still has the same checksum. Editing an applied migration makes startup fail ("checksum mismatch").
- **Newer database than the code:** Flyway's default `ignoreMigrationPatterns` is `*:future`, so an older image whose last migration is V15 starts against a database at V16 with a warning instead of an error. Whether the **code** then works depends on what V16 changed.

### 2.2 Why an older image does not undo migrations

1. A Flyway migration is a forward-only SQL script. The open-source Flyway used here has no automatic "undo".
2. The migration ran **inside the database**, which lives in the volume, not in the image. Replacing the image does not touch the volume.
3. An older image does not even know the newer migration exists (it is not in its JAR), so it could not reverse it.

### 2.3 Rules for writing migrations in CapsuleAI

| Rule | Why |
| --- | --- |
| Add a **new** file `V16__short_description.sql`; never edit or delete an applied one | Checksum validation; every teammate database already ran the old ones |
| Prefer **additive** changes: new tables, new nullable columns, new indexes | The previous image keeps working against the new schema (rollback stays possible) |
| For renames/removals use **expand → migrate → contract** over several releases: add the new column, write both, switch reads, drop the old column in a later release | No release needs a schema that the previous release cannot use |
| A `NOT NULL` column needs a default or a backfill in the same migration | Existing teammate data must satisfy the constraint |
| Test with existing data, not only an empty database | Teammate databases are not empty |
| Tell the teammate when a release contains a migration | They can back up before updating |

---

## 3. The twelve scenarios

### Scenario 1 — I implement a new backend feature

★★★★★ — Essential.

```powershell
# PowerShell, repository root
git switch main
git pull
git switch -c feature/us-xyz-short-name
# ... write code and tests in VS Code ...
Set-Location backend
.\mvnw.cmd --batch-mode --no-transfer-progress clean verify
Set-Location ..
git add <changed files>
git commit -m "Implement US-XYZ ..."
git push -u origin feature/us-xyz-short-name
```

- Pushing a feature branch alone does **not** start the workflow (only pull requests and `main` pushes do).
- If you changed `backend/Dockerfile`, `ops/teammate/compose.yaml`, startup configuration or added a migration, also build the image and run the smoke test locally ([04 §10–12](04_Local_Build_and_Verification.md#10-build-the-docker-image)).

### Scenario 2 — I create a pull request

★★★★★ — Essential.

1. GitHub → **Pull requests** → **New pull request** → base `main` (or a `sprint_*` branch), compare your branch → **Create pull request**.
2. The checks `verify` and `Build and smoke-test image` start automatically (about 15–20 minutes together); `Publish image to GHCR` shows as **skipped**.
3. Each new push to the branch starts a new run and **cancels** the previous run of the same pull request.

**Expected:** two green checks. Pull requests never publish an image, and their token cannot write packages.

### Scenario 3 — CI fails because a test fails

★★★★★ — Essential.

1. Open the red check → the failed job → the red step ([03 §16](03_GitHub_Actions_and_GHCR_Setup.md#16-inspect-failed-runs)).
2. Download `backend-test-reports` from the run's Summary page and open the failing class's report.
3. Reproduce locally with the single class:

   ```powershell
   Set-Location 'D:\CapsuleAI\backend'
   .\mvnw.cmd '-Dtest=GarmentEntryValidatorTest' test                              # a unit test
   .\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=BulkImportApiIT' verify         # an integration test
   ```

4. Fix the **code or the test's real cause**. Never disable, skip or weaken a test to get green.
5. Commit and push: the pull request re-runs automatically. (**Re-run** would re-test the old commit.)

If only CI fails (passes locally): common causes are libheif-dependent tests (`HeifDecodingIT` runs only in CI), time zone/locale assumptions, test order dependencies or timeouts. See [07](07_Troubleshooting_and_FAQ.md).

### Scenario 4 — CI succeeds and the pull request is merged

★★★★☆ — Very important.

Merging creates a push to `main` → the whole pipeline runs **again** on the merge result (the combination of your branch and the current `main` was never tested before), this time including `publish`.

### Scenario 5 — A new Docker image is published automatically

★★★★☆ — Very important.

After `publish` succeeds:

- `ghcr.io/luubinhdeptrai/capsuleai-backend:sha-<merge commit>` exists (fixed forever).
- `:main` points to it (if no newer build was already published).
- The run Summary lists the tags, the digest and pull commands.

**Tell your teammate**, ideally with: what changed, the `sha-…` tag, and whether there is a migration or an API change.

### Scenario 6 — My teammate wants the newest backend

★★★★★ — Essential.

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 update
```

Pulls `main`, recreates the backend, shows the source revision. Data is kept; new migrations are applied automatically. If `.env` pins an older tag, use `.\capsuleai.ps1 use main` instead.

### Scenario 7 — My teammate is running an older container

★★★★☆ — Very important.

**Symptom:** a feature that should exist answers `404`, or behaviour is old.

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 version
```

- `Source revision` older than the announced commit → run `update`.
- Warning "A different image … has been downloaded, but the container still runs the old one" → someone ran `docker pull` without recreating; run `start`.
- `Configured image` shows a `sha-…` tag → the teammate selected a fixed version earlier; run `use main`.

### Scenario 8 — My teammate wants to reproduce a bug with a specific version

★★★★☆ — Very important.

1. Identify the version: the `Source revision` from `version`, or the `sha-…` tag from the Actions summary.
2. Back up the database ([05 §13.3](05_Teammate_Setup_and_Usage.md#133-back-up-and-restore-the-database)).
3. `.\capsuleai.ps1 use sha-<full commit id>` and reproduce.
4. `.\capsuleai.ps1 use main` to return.

For **byte-exact** reproduction, use the digest from the run summary: `.\capsuleai.ps1 use main@sha256:<digest>`.

> If the selected version is **older** than migrations already applied to the database, the reproduction runs against a newer schema (Section 2). For a clean reproduction: back up, `reset-data`, `use sha-…`, reproduce, then restore the backup.

### Scenario 9 — A published image contains a bug

★★★★☆ — Very important.

```mermaid
flowchart TD
    bug["Bug found in sha-B (current main)"] --> sev{"Teammate blocked?"}
    sev -->|"no"| fix["Fix forward: branch, test, PR, merge"]
    sev -->|"yes"| prev{"Did sha-B add a migration<br/>the previous image cannot handle?"}
    prev -->|"no"| useA["Teammate: use sha-A (previous good)"]
    prev -->|"yes or unsure"| revert["Developer: git revert, PR, merge<br/>new build sha-C replaces main"]
    useA --> fix
    fix --> newmain["New build sha-C, main moves forward"]
    revert --> newmain
    newmain --> back["Teammate: use main / update"]
```

- **Do not** delete or overwrite published tags; `sha-B` stays as evidence. The pipeline cannot move `main` backwards, by design.
- The usual path is **fix forward** (or `git revert` for a quick, reviewed undo). Both create a newer commit, so `main` moves to the corrected build.

### Scenario 10 — I need to return to a previous backend image

★★★★☆ — Very important.

| Who | How | Effect |
| --- | --- | --- |
| Teammate only, temporarily | `.\capsuleai.ps1 use sha-<good commit>` | Only their computer; `main` unchanged |
| Everyone, properly | `git revert <bad commit>` → pull request → merge | New build; `main` moves forward to code equal to the good version |

**The database does not return.** If the bad version added migrations:

- Additive migrations: the older image usually works (extra tables/columns are ignored).
- Destructive or renaming migrations: the older image may fail where it touches those tables. Options: restore a backup taken before the update ([05 §13.3](05_Teammate_Setup_and_Usage.md#133-back-up-and-restore-the-database)), or fix forward.
- `git revert` of a migration file does **not** reverse it either. Write a **new** migration (`V17__…`) that changes the schema back if needed.

```mermaid
flowchart TD
    start["Need a different backend version"] --> which{"Which version?"}
    which -->|"newest verified"| m["use main / update"]
    which -->|"a specific commit"| s["use sha-COMMIT"]
    which -->|"exact bytes"| d["use main@sha256:DIGEST"]
    s --> older{"Older than migrations<br/>already in the database?"}
    d --> older
    older -->|"no"| ok["Runs normally"]
    older -->|"yes"| risk{"Were those migrations additive?"}
    risk -->|"yes"| ok2["Usually works,<br/>schema stays newer"]
    risk -->|"no"| restore["Restore a backup made before,<br/>or reset-data, or fix forward"]
```

### Scenario 11 — A new backend version contains Flyway migrations

★★★★★ — Essential.

**Developer:**

1. Add `backend/src/main/resources/db/migration/V16__<description>.sql` following Section 2.3.
2. `clean verify` locally: every integration test migrates a fresh database, and the schema ITs check the result.
3. Optionally, test against existing data: start the exploration stack from the **current** image, create data, then switch it to your new image ([04 §13](04_Local_Build_and_Verification.md#13-start-the-image-manually-for-exploration)).
4. Mention the migration in the pull request and in your message to the teammate.

**Teammate:**

1. Back up ([05 §13.3](05_Teammate_Setup_and_Usage.md#133-back-up-and-restore-the-database)).
2. `.\capsuleai.ps1 update`. The backend log shows the migration:

   ```text
   Successfully applied 1 migration to schema "public", now at version v16
   ```

3. If startup fails, the log names the failing migration ([07 §18](07_Troubleshooting_and_FAQ.md#18-flyway-migration-failure)). PostgreSQL runs each migration in a transaction, so a failed migration normally leaves no half-applied changes.

### Scenario 12 — Multiple developers merge changes close together

★★★☆☆ — Important.

Example: pull requests A, B and C are merged within a few minutes.

- Each merge starts its own `main` pipeline. `main` runs are **never cancelled** by each other at the workflow level; each one verifies its own commit.
- The `publish` jobs share the concurrency group `ghcr-publish-…`: one publishes, the others wait.
- GitHub keeps **at most one waiting job** per group. If C's publish arrives while A's is running and B's is waiting, **B's waiting publish job is cancelled** (its run shows "cancelled"). C then publishes; `main` ends at C, which contains B's changes.
- Because of the forward-only rule, `main` can never end at an older commit, even if runs finish out of order or an old run is re-run.
- If you need the exact image of B (`sha-B`), re-run B's run: **Re-run failed jobs** within a day, otherwise **Re-run all jobs**. `main` stays at C.

> **Possible improvement:** GitHub's concurrency documentation (checked December 2026) describes a newer option, `queue: max`, which keeps up to 100 waiting runs in first-in-first-out order instead of cancelling them. Its examples show it only at workflow level, and job-level support is not stated. The workflow therefore keeps the default, verified behaviour. A workflow GitHub cannot validate would fail on every event, including pull requests.

```mermaid
sequenceDiagram
    participant A as main run A
    participant B as main run B
    participant C as main run C
    participant R as GHCR
    A->>R: publish sha-A, move main to A
    Note over B: publish B waits for A
    Note over C: publish C arrives while B waits
    Note over B: GitHub cancels B's waiting publish
    C->>R: publish sha-C, main A to C (A is an ancestor)
```

---

## 4. Daily checklists

★★★★★ — Essential.

**Backend developer:**

- [ ] Start from an updated `main`; one branch per feature.
- [ ] `clean verify` before pushing; smoke test if Docker/Compose/startup changed.
- [ ] Migrations: new file only, additive where possible, tested with existing data.
- [ ] Pull request: both checks green; fix causes, never weaken tests.
- [ ] After merging: confirm `publish` succeeded and note the `sha-…` tag.
- [ ] Tell the teammate: what changed, the tag, migrations and API changes.
- [ ] Never push images manually, never share tokens or `.env`.

**Teammate:**

- [ ] Docker Desktop running; `.\capsuleai.ps1 start`.
- [ ] New version announced → back up if it has a migration → `.\capsuleai.ps1 update`.
- [ ] Something odd → `.\capsuleai.ps1 version` and `logs`; include the source revision in bug reports.
- [ ] End of day → `.\capsuleai.ps1 stop` (data kept).
- [ ] Never run `reset-data`, `down --volumes` or `prune` unless you intend to delete data.

---

## 5. Review questions

<details>
<summary>1. The teammate switches from sha-B back to sha-A. sha-B added migration V16. What is the database version afterwards?</summary>

Still V16. Images do not change the database; sha-A simply does not know V16. Flyway's default `*:future` handling lets it start, but code paths touching changed tables may fail if V16 was not additive.
</details>

<details>
<summary>2. You discover a bug in an applied migration V15. Do you edit V15?</summary>

No. Every database that already ran V15 would fail checksum validation at the next startup. Write `V16__fix_….sql` instead.
</details>

<details>
<summary>3. Why does merging a green pull request run all tests again?</summary>

The merge result (your branch plus the current `main`) is a new, untested combination. Only a verified merge result may be published.
</details>

<details>
<summary>4. Three pull requests are merged quickly. One run shows its publish job "cancelled". Is main wrong?</summary>

No. GitHub cancelled a *waiting* publish because a newer one queued behind it. `main` ends at the newest commit, which contains the cancelled run's changes. Re-run that run only if its exact `sha-` image is needed.
</details>

<details>
<summary>5. How do you move main back to an older build?</summary>

You don't move it directly: revert the bad commit in Git and merge. The revert is a new descendant commit, so its build moves `main` forward to code equal to the good version.
</details>

## 6. Key takeaways

- Images move freely between versions; database schemas only move forward.
- Write migrations additively (expand → migrate → contract) so the previous image still works.
- `update` for newest, `use sha-…` for a specific version, `use main@sha256:…` for exact bytes; back up before risky switches.
- Fix forward or revert in Git; never rewrite published tags. `main` only moves forward.
- Close merges are safe: each commit is verified; `main` ends at the newest; a cancelled waiting publish can be re-run.

**Official references:** [Flyway: migrations](https://documentation.red-gate.com/flyway/flyway-concepts/migrations) · [Spring Boot: database initialization with Flyway](https://docs.spring.io/spring-boot/how-to/data-initialization.html) · [GitHub Actions: concurrency](https://docs.github.com/en/actions/how-tos/write-workflows/choose-when-workflows-run/control-workflow-concurrency) · [git revert](https://git-scm.com/docs/git-revert)
