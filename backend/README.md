# CapsuleAI Backend

## 1. Project overview

CapsuleAI helps users understand their wardrobe, choose outfits and evaluate wardrobe improvements. This backend is its Java/Spring Boot business core, organized as one **Modular Monolith**.

The **Pre-Sprint Engineering Baseline is implemented and merged into `main`** through [PR #1](https://github.com/luubinhdeptrai/CapsuleAI/pull/1). It provides the application/build foundation, six documented module boundaries, PostgreSQL configuration, Flyway migrations, automated smoke/dependency tests and GitHub Actions verification.

**Sprint 1 Identity authentication is implemented** (US-AUTH-001–004): registration, login, persistent login sessions with HS256 JWT access tokens, refresh-token rotation with reuse detection and current-session logout, under `/api/v1/auth` ([OpenAPI contract](../docs/05-api/openapi.yaml)). **Sprint 2 adds email password recovery** (US-AUTH-005) under `/api/v1/auth/password-reset/*`, delivered through SMTP, and **manual garment creation** (US-GAR-001) with all 13 approved properties under `/api/v1/wardrobe/garments`. **Browsing the current wardrobe** (US-WAR-001) and **inspecting one owned garment** (US-WAR-002) use the same path; the overview returns cursor pages, newest first (`limit` 1–100, default 20; send `nextCursor` back as `cursor`). Garment editing/removal/images, outfits, Wear/history, Coverage/Multiplier, shopping and other real provider integrations remain selected-story work. This is not a production deployment or a completed product Increment; story completion follows the Definition of Done.

## 2. Technology stack

Versions come from [pom.xml](pom.xml), [Wrapper configuration](.mvn/wrapper/maven-wrapper.properties), [Compose](../compose.yaml) and Boot's [4.1.1 dependency BOM](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-dependencies/4.1.1/spring-boot-dependencies-4.1.1.pom).

| Technology | Adopted version | Purpose |
| --- | --- | --- |
| Java | 21 | Compilation/runtime |
| Spring Boot / servlet MVC | 4.1.1 | Application configuration and embedded HTTP server |
| Spring Security (OAuth2 resource server, JOSE, crypto) | 7.1.1 | Bearer JWT authentication and password hashing |
| Spring Boot Mail (Jakarta Mail) | Managed by Boot 4.1.1 | SMTP delivery of password-reset instructions |
| Mailpit | `axllent/mailpit:v1.27.11` image | Local SMTP sink (Compose) and real-SMTP integration tests |
| Maven / Maven Wrapper | 3.9.16 / 3.3.4 | Reproducible build; Wrapper uses `only-script` |
| PostgreSQL | `17.11-bookworm` image | Development and integration-test databases |
| Flyway / PostgreSQL JDBC | 12.4.0 / 42.7.13 | Migrations and connectivity |
| JUnit Jupiter | 6.0.3 | Test execution |
| AssertJ / Mockito | 3.27.7 / 5.23.0 | Assertions and test doubles |
| Testcontainers | 2.0.5 | Disposable real PostgreSQL |
| ArchUnit | 1.5.1 | Compiled-class dependency checks |
| Surefire / Failsafe | 3.5.6 | Fast/architecture and integration test runners |
| Docker Compose / GitHub Actions | Installed Compose CLI / committed workflow | Local database lifecycle and hosted verification |

Boot manages library/plugin versions except the explicit ArchUnit pin. Keep managed versions compatible when upgrading. JPA/ORM, cache and broker dependencies are not included.

## 3. Architecture overview

One Spring Boot application and one Maven project contain six logical business owners. **Clean Architecture** keeps domain policy independent of infrastructure. Application use cases coordinate domain behavior through necessary **ports**; outer **adapters** implement database, transport or provider access.

The [Implementation View](../docs/04-architecture/views/implementation-view.puml) defines the following role conventions. Identity contains the Sprint 1 roles; the other owners still contain only `package-info.java` documentation. Add roles/classes when actual selected work requires them.

| Role inside an owner | Responsibility |
| --- | --- |
| `api` | Narrow, framework-free contract published to other owners |
| `domain` | Business invariants; no Spring, persistence, HTTP/JSON or provider dependencies |
| `application` / `application.ports` | Use-case coordination and required persistence/integration/neighbor outcomes; dependencies point inward |
| `adapter.in` / `adapter.out` | Incoming translation and implementations of required ports |
| `configuration` | Outer framework wiring of that owner's private implementations |

Cross-module business collaboration uses the supplier's published `api`, not private domain/application/repository/entity types. This local Java contract differs from an HTTP controller. Module configuration wires its own internals; root bootstrap delegates assembly. One PostgreSQL database does not grant unrestricted access to another owner's persistence.

**One schema per owner (AR-01–AR-08):**

- Inside the single database, each owner that persists state has its own PostgreSQL schema, named after its package (`identity`, `wardrobe`, `personal_context`, …).
- Its tables are named `<schema>_<name>` and are always written schema-qualified, for example `identity.identity_session`.
- No owner joins, reads, writes or references another owner's tables by foreign key; it calls that owner's published `api`.
- Flyway's default schema (`public`) holds only `flyway_schema_history`.

The application uses one database role, so these rules are enforced by tests at build time (Section 11), not by database privileges. The rules and the owner list are in [backend conventions §2](../docs/engineering/backend-conventions.md#2-each-persistence-owner-has-its-own-postgresql-schema).

A separate private Python analysis runtime and authorized private object storage are selected architectural boundaries, with integration deferred to relevant stories. No internal HTTP, business microservices, dedicated cache, broker, gateway or Kubernetes is required initially. Future extraction still needs contract, authorization, consistency and data-migration design.

See [Selected Decisions](../docs/04-architecture/selected-architecture-decisions.md), [ADD](../docs/04-architecture/ADD.md) and [Logical View](../docs/04-architecture/views/logical-view.puml) for authoritative detail.

## 4. Business modules

These responsibilities are documented boundaries. So far only Identity's registration and login-session lifecycle are implemented.

| Owner / package below `com.capsuleai` | Responsibility | PostgreSQL schema |
| --- | --- | --- |
| Identity — `identity` | Account identity, authentication/session/reset authority and recovery lifecycle | `identity` (in use) |
| Personal Context — `personalcontext` | Declared preferences/needs, selected location and weather/context meaning | `personal_context` (not yet created) |
| Wardrobe — `wardrobe` | Confirmed garments, membership, unevaluated recommendation eligibility, confirmation/correction and analysis/media lifecycle | `wardrobe` (not yet created) |
| Outfit Advice and Use — `outfitadviceanduse` | Advice, Shuffle, feedback, Wear/history and published outfit-evaluation semantics | `outfit_advice_and_use` (not yet created) |
| Wardrobe Intelligence — `wardrobeintelligence` | Coverage/Gaps, hypothetical utility, result states and shopping support | `wardrobe_intelligence` (not yet created) |
| Product Measurement — `productmeasurement` | Purpose-limited measurement/lifecycle, independent of core acceptance | `product_measurement` (not yet created) |

`CapsuleAiApplication` remains at the parent package `com.capsuleai` for component scanning. Package documentation and Java `public` visibility do not enforce architectural boundaries by themselves.

## 5. Project structure

System-wide documentation stays outside `backend`. This tree shows actual engineering files; `target` is generated.

```text
CapsuleAI/
├── .env.example                         # Nonsecret template; real .env is ignored
├── .gitignore / .gitattributes           # Exclusions and Wrapper line endings
├── compose.yaml                         # Development PostgreSQL
├── .github/workflows/backend-ci.yml
├── docs/                                # Requirements, architecture, Scrum, testing, setup guide
├── Initial files/                       # Canonical Scrum workflow and historical sources
└── backend/
    ├── README.md
    ├── pom.xml
    ├── mvnw / mvnw.cmd
    ├── .mvn/wrapper/maven-wrapper.properties
    ├── src/main/
    │   ├── java/com/capsuleai/
    │   │   ├── CapsuleAiApplication.java
    │   │   ├── identity/                    # Sprint 1: api, domain, application(.ports), adapter.in/out/jwt, configuration
    │   │   ├── personalcontext/package-info.java
    │   │   ├── wardrobe/package-info.java
    │   │   ├── outfitadviceanduse/package-info.java
    │   │   ├── wardrobeintelligence/package-info.java
    │   │   └── productmeasurement/package-info.java
    │   └── resources/
    │       ├── application.properties
    │       ├── application-local.properties
    │       └── db/migration/                # V1 foundation; V2–V5 Identity tables
    ├── src/test/java/com/capsuleai/
    │   ├── foundation/                      # HarnessSmokeTest, DatabaseSmokeIT
    │   ├── architecture/ArchitectureDependencyTest.java
    │   ├── architecturefixture/             # Deliberate violations for the ArchUnit detectors
    │   └── identity/                        # Unit, PostgreSQL, security-chain and contract tests
    ├── src/test/resources/application-test.properties   # Disposable test-only signing key
    └── target/                          # Ignored classes, JAR and reports
```

Do not create empty role directories or placeholder services merely to reproduce a diagram.

## 6. Prerequisites

Use **Windows PowerShell**, adapting `D:\CapsuleAI` below to your checkout.

- JDK **21**; align `JAVA_HOME`, compiler, Maven runtime and the editor's Java runtime.
- Docker Desktop with a reachable **Linux-container engine** and `docker compose`.
- Git; VS Code with Java language/debug/test/Maven extensions is recommended.
- Network access for initial Maven/dependency/image downloads.

Global Maven is optional: use the committed Wrapper. Host `psql` is optional; the commands below use PostgreSQL's container client.

From repository root:

```powershell
Set-Location 'D:\CapsuleAI'
java --version
javac --version
.\backend\mvnw.cmd --version
docker info --format '{{.ServerVersion}} {{.OSType}}'
docker compose version
git status --short
```

Java/compiler/Wrapper should agree on Java 21; Docker should report Linux. Run **Maven project commands from `backend`** and **Compose commands from root**. Stop on failure and inspect the first useful error; check `$LASTEXITCODE` after native commands.

## 7. Local development setup

Verify secret exclusions and create private configuration only if absent:

```powershell
Set-Location 'D:\CapsuleAI'
git check-ignore -v .env
if (-not (Test-Path -LiteralPath '.\.env')) {
    Copy-Item -LiteralPath '.\.env.example' -Destination '.\.env'
}
git ls-files -- .env
```

The first command should identify an ignore rule; the last must print nothing. Edit `.env` privately and set a development password. Preserve existing credentials/data if it already exists.

The committed template contains:

```dotenv
POSTGRES_DB=capsuleai_dev
POSTGRES_USER=capsuleai_dev
POSTGRES_PASSWORD=
POSTGRES_HOST_PORT=5433
```

Compose rejects an empty password. Do not commit real credentials or publish resolved configuration/screenshots. For special dotenv characters, follow [Compose interpolation/quoting rules](https://docs.docker.com/compose/how-tos/environment-variables/variable-interpolation/).

**Compose's `.env` does not configure Spring Boot automatically.** Section 9 supplies Spring's separate `CAPSULE_DB_*` variables. Changed database names/users/ports must agree across both configurations. Existing shell `POSTGRES_*` variables can override Compose interpolation.

## 8. Running PostgreSQL

From root:

```powershell
Set-Location 'D:\CapsuleAI'
docker compose --env-file .env config --quiet
docker compose --env-file .env up -d --wait --wait-timeout 60 postgres
docker compose --env-file .env ps
docker compose --env-file .env port postgres 5432
```

Quiet validation avoids displaying resolved credentials. Startup waits for service health and leaves PostgreSQL running in the background.

With the example database/user names:

```powershell
docker compose --env-file .env exec postgres pg_isready -U capsuleai_dev -d capsuleai_dev
docker compose --env-file .env exec postgres psql -U capsuleai_dev -d capsuleai_dev -c 'SELECT current_database(), current_user, version();'
Test-NetConnection -ComputerName localhost -Port 5433
```

Adapt names/port if changed. The host-run backend connects through `localhost:5433` to container port `5432`. Service DNS `postgres` applies inside the Compose network. Container readiness/SQL and TCP reachability do not establish host JDBC authentication; Boot startup checks that separately.

The named `pgdata` volume preserves development data at PostgreSQL 17's `/var/lib/postgresql/data`. Initialization variables apply to an empty data directory: editing `.env` does not update an existing database's password.

Stop without deleting data:

```powershell
docker compose --env-file .env stop postgres
```

Repeat the startup command for later sessions. Do not remove volumes/reinitialize data to bypass an unexplained authentication or migration problem.

## 9. Running Spring Boot

Start PostgreSQL first. In the **same terminal that will launch Boot**, set the connection and enter the actual database password:

```powershell
Set-Location 'D:\CapsuleAI\backend'
$env:CAPSULE_DB_URL = 'jdbc:postgresql://localhost:5433/capsuleai_dev'
$env:CAPSULE_DB_USER = 'capsuleai_dev'
$dbPassword = Read-Host 'Local database password' -AsSecureString
$env:CAPSULE_DB_PASSWORD = [System.Net.NetworkCredential]::new('', $dbPassword).Password
```

Adapt URL/user to the private Compose configuration. The prompt avoids a password literal in shell history; JDBC still receives a plaintext child-process value.

**Configuration caveat:** current `application-local.properties` includes an instructional literal password fallback. Always supply `CAPSULE_DB_PASSWORD` explicitly; the fallback is not your configured database credential.

Startup also **requires an access-token signing secret** (Base64 of at least 32 random bytes) and deliberately has no default. In the same terminal:

```powershell
$secretBytes = New-Object byte[] 32
[System.Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($secretBytes)
$env:CAPSULE_JWT_SIGNING_SECRET = [Convert]::ToBase64String($secretBytes)
```

A new secret on each start only invalidates earlier access tokens, which is fine for development. Never commit or share the value.

**Password-reset email (US-AUTH-005).** The `local` profile sends reset instructions to the Mailpit service in [Compose](../compose.yaml) (SMTP `127.0.0.1:1025`); nothing leaves the machine. Start it from the repository root and read received mail at <http://localhost:8025>:

```powershell
Set-Location 'D:\CapsuleAI'
docker compose --env-file .env up -d mailpit
```

To use a real SMTP provider instead, set its values in the launching terminal before starting Boot (prompt for the password as for the database password). `CAPSULE_PASSWORD_RESET_LINK` is the link the mobile app opens; the reset secret is appended as `#token=…`. Outside local development it must be an `https` address on the verified domain that the Android App Links and iOS Universal Links of the app are associated with (OPEN-S2-02); a custom scheme such as `capsuleai://` starts only where `capsuleai.identity.password-reset.development-custom-scheme-allowed=true` (the `local` profile sets it):

```powershell
$env:CAPSULE_MAIL_HOST = 'smtp.example.com'
$env:CAPSULE_MAIL_PORT = '587'
$env:CAPSULE_MAIL_USERNAME = 'apikey-or-user'
$mailPassword = Read-Host 'SMTP password' -AsSecureString
$env:CAPSULE_MAIL_PASSWORD = [System.Net.NetworkCredential]::new('', $mailPassword).Password
$env:CAPSULE_MAIL_SMTP_AUTH = 'true'
$env:CAPSULE_MAIL_STARTTLS = 'true'
$env:CAPSULE_MAIL_FROM = 'no-reply@your-domain.example'
$env:CAPSULE_PASSWORD_RESET_LINK = 'capsuleai://reset-password'
```

**Recovery protection and retention (US-AUTH-005).** `capsuleai.identity.password-reset.protection.*` sets the attempt limits: requests per normalized email (default 3), requests per client address (20), and link checks/completions per client address (30), each per 15-minute window. It also sets the minimum response time of a successful request (250 ms). These are conservative technical defaults (TD-S2-26), counted in PostgreSQL, so they hold across restarts and instances. The client address is the servlet `remoteAddr`. Behind a reverse proxy, enable Spring Boot's forwarded-header support (`server.forward-headers-strategy=native`) and restrict `server.tomcat.remoteip.internal-proxies` to the real proxy; otherwise every user shares the proxy's address. A scheduled Identity job deletes reset interactions 30 days after they end (`capsuleai.identity.password-reset.cleanup.*`).

**Before release (OPEN-S2-09).** Mailpit proves the SMTP adapter, not delivery. A release requires:

- A real production-capable provider.
- A sender domain with SPF, DKIM and DMARC.
- STARTTLS or SMTPS (`CAPSULE_MAIL_STARTTLS=true` or the provider's TLS port).
- Recorded evidence that a reset email reached a real mailbox.

Choose **one** startup method in that terminal.

**Maven plugin:**

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=local'
```

**Executable JAR alternative:**

```powershell
.\mvnw.cmd package
if ($LASTEXITCODE -ne 0) { throw 'Packaging failed; inspect the Maven output.' }
java -jar .\target\capsuleai-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
```

Expect logs for `CapsuleAiApplication`, profile `local`, PostgreSQL/Flyway and **127.0.0.1:8080**. No-profile startup lacks a datasource URL for this JDBC application.

From a second terminal:

```powershell
Test-NetConnection -ComputerName localhost -Port 8080
Get-NetTCPConnection -LocalPort 8080 -State Listen |
    Select-Object LocalAddress, OwningProcess
```

Correlate the listener with the application's logged Java PID. `GET /` returning **401** with an `AUTHENTICATION_REQUIRED` problem body is expected: every route except registration, login and refresh requires a bearer access token, and no health endpoint exists. The [OpenAPI contract](../docs/05-api/openapi.yaml) lists the available operations.

Stop Boot with **Ctrl+C** before switching methods. Clear the launching terminal's temporary settings when finished:

```powershell
$env:CAPSULE_DB_PASSWORD = $null
$dbPassword = $null
$env:CAPSULE_DB_URL = $null
$env:CAPSULE_DB_USER = $null
$env:CAPSULE_JWT_SIGNING_SECRET = $null
$secretBytes = $null
$env:CAPSULE_CORS_ALLOWED_ORIGINS = $null
$env:CAPSULE_MAIL_PASSWORD = $null
$mailPassword = $null
```

See [Boot profiles](https://docs.spring.io/spring-boot/reference/features/profiles.html) and [Maven plugin options](https://docs.spring.io/spring-boot/maven-plugin/run.html).

### Browser access (CORS)

A browser lets a page read responses from another origin only if the server grants that origin. The backend grants **only the exact origins in `capsuleai.cors.allowed-origins`**, which `CAPSULE_CORS_ALLOWED_ORIGINS` sets as a comma-separated list:

| Configuration | Allowed browser origins |
| --- | --- |
| Base configuration (any deployment) | None until `CAPSULE_CORS_ALLOWED_ORIGINS` lists them |
| `local` profile | `https://editor.swagger.io`, unless `CAPSULE_CORS_ALLOWED_ORIGINS` replaces the list |

Write each entry exactly as the browser sends it, `scheme://host[:port]`: no path, trailing slash, wildcard or default port (`:443`, `:80`). Startup fails on anything else. Native Android/iOS apps send no `Origin` header and need no entry.

A granted origin may use `GET`, `POST`, `PATCH` (garment edits, US-GAR-002) and `DELETE` (cancelling a staged photo, US-GAR-003) with the `Authorization`, `Content-Type`, `Accept` and `Idempotency-Key` request headers; browsers may cache a granted preflight for 30 minutes. Credentials mode (cookies) stays off: send the access token as `Authorization: Bearer …`. CORS only lets the page *read* responses. Every request is still authenticated exactly as from any other client, and an unlisted origin gets `403 Invalid CORS request` with no grant.

To also allow a browser frontend during development, list its real dev-server origin next to the editor in the launching terminal, then start Boot (`5173` is only an example):

```powershell
$env:CAPSULE_CORS_ALLOWED_ORIGINS = 'https://editor.swagger.io,http://localhost:5173'
```

In production, set only the deployed web client's origins, for example `https://app.example.com`. Do not list the Swagger Editor or development origins there.

Check a preflight from a second terminal. Expect `200`, `Access-Control-Allow-Origin: https://editor.swagger.io` and `Access-Control-Allow-Methods: GET,POST,PATCH,DELETE`; an unlisted origin returns `403` without those headers:

```powershell
curl.exe -i -X OPTIONS http://localhost:8080/api/v1/auth/login `
    -H 'Origin: https://editor.swagger.io' `
    -H 'Access-Control-Request-Method: POST' `
    -H 'Access-Control-Request-Headers: content-type'
```

**Swagger Editor.** Open `https://editor.swagger.io` in a browser on the machine that runs Boot (it listens on `127.0.0.1` only) and paste the [OpenAPI contract](../docs/05-api/openapi.yaml), whose server is `http://localhost:8080`. Use **Try it out** to register and log in, then **Authorize** with the returned `accessToken` for logout. Chrome and Edge ask once whether the editor may access apps on this device ([Local Network Access](https://developer.chrome.com/blog/local-network-access)). Allow it; a denied prompt blocks requests in the browser before they reach the backend.

### Browsing the current wardrobe

`GET /api/v1/wardrobe/garments` (US-WAR-001) returns the authenticated account's current garments, newest first, one page at a time. It requires `Authorization: Bearer <access token>`. The owner always comes from the token, never from the request.

| Query parameter | Meaning |
| --- | --- |
| `limit` | Garments per page, from 1 to 100. Default 20. |
| `cursor` | The `nextCursor` of the previous page, sent back unchanged. Omit it for the first page. |

The body is `{"garments": [...], "nextCursor": "..."}`. To load every garment, repeat the request with `cursor=<nextCursor>` until `nextCursor` is `null`. The cursor is opaque: do not build, parse or keep it. A garment added while paging appears when you start again from the first page, a removed garment disappears, and no current garment is repeated or skipped.

| Outcome | Response |
| --- | --- |
| Genuinely empty wardrobe | `200` with `garments: []` and `nextCursor: null` |
| `limit` outside 1–100 or not an integer, or an unusable `cursor` | `400 VALIDATION_FAILED` with `fieldErrors` for `limit` or `cursor`; start again from the first page |
| Missing, invalid, expired or revoked access | `401 AUTHENTICATION_REQUIRED` |
| Database unavailable | `503 TEMPORARILY_UNAVAILABLE`, never an empty list; retry the same request |

Focused tests, from `backend` (the second command needs Docker):

```powershell
.\mvnw.cmd '-Dtest=BrowseWardrobeServiceTest,WardrobeCursorTest,WardrobePageRequestTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=BrowseWardrobeApiIT,CurrentWardrobePageIT,WardrobeFailureIT,IdentityOpenApiContractIT' verify
```

Each summary identifies a garment by Category, Subtype, Color and Brand. Search, filters and user-selectable sorting (US-WAR-003) and images are not implemented.

### Inspecting one garment

`GET /api/v1/wardrobe/garments/{garmentId}` (US-WAR-002) returns every accepted property of one garment the authenticated account owns. It requires `Authorization: Bearer <access token>`, and the `garmentId` comes from the overview. Inspecting is read-only.

The body has the same shape as a garment-creation response: Category, Subtype, Color, `materials` and `styles` (arrays in catalogue order, `[]` when none), Pattern, the category-specific details, Brand, `price` (`amount` as an exact decimal string plus `currency`), `provenance`, `recommendationEligibility: NOT_EVALUATED` and `createdAt`. A value that was never supplied, or does not apply to the category, is `null`; nothing is filled in.

`recordedUse` is always `{"availability": "UNAVAILABLE"}`. No Wear capability exists yet, so use cannot be reported; this does not mean zero use.

| Outcome | Response |
| --- | --- |
| A current garment of this account | `200` |
| Unknown id, malformed id or another account's garment (indistinguishable) | `404 GARMENT_NOT_FOUND` |
| This account's removed garment | `410 GARMENT_NO_LONGER_CURRENT` |
| Missing, invalid, expired or revoked access | `401 AUTHENTICATION_REQUIRED` |
| Database unavailable | `503 TEMPORARILY_UNAVAILABLE`; the garment is not reported as missing or removed; retry |

Focused tests, from `backend` (the second command needs Docker):

```powershell
.\mvnw.cmd '-Dtest=InspectGarmentServiceTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=GarmentDetailApiIT,WardrobeFailureIT,IdentityOpenApiContractIT,WardrobeAccessAfterPasswordResetIT' verify
```

Removal itself is not implemented (PBI-016), so the `410` outcome currently arises only from test fixtures. Images and Wear reporting are not implemented either.

### Editing one garment

`PATCH /api/v1/wardrobe/garments/{garmentId}` (US-GAR-002) applies an explicitly confirmed edit to one current garment of the authenticated account. Send `confirmed: true`, the `expectedRevision` (the `revision` from the last creation, detail or edit response) and only the properties you change:

| In the body | Effect |
| --- | --- |
| Property omitted | Kept as accepted |
| `null` | Clears an optional property, the whole `price`, or `materials`/`styles` |
| `[]` | Clears `materials` or `styles` |
| Value | Replaces it; `price` is always replaced as a whole `{amount, currency}` |

Category and Color can be changed but not cleared. The complete resulting garment is validated with the same rules as creation. A value that no longer applies after a Category change (for example a Tops-only `fit` when the category becomes `PANTS`) is reported against its own field, and the same edit must clear or correct it; nothing is cleared automatically.

| Outcome | Response |
| --- | --- |
| Accepted | `200` with the garment and a new `revision` |
| Nothing would change | `200`, `revision` unchanged |
| Invalid, unconfirmed, missing or malformed `expectedRevision` | `400 VALIDATION_FAILED`, nothing changed |
| The garment changed since it was read | `409 REVISION_CONFLICT`, nothing changed: reload it, review, confirm again |
| Unknown, malformed or another account's garment | `404 GARMENT_NOT_FOUND` |
| This account's removed garment | `410 GARMENT_NO_LONGER_CURRENT` |
| Database unavailable | `503 TEMPORARILY_UNAVAILABLE`, outcome not confirmed: reload before retrying |

After a lost response, reload the garment. A retry that reuses the original `expectedRevision` can never apply the edit twice. A creation retried with its original `Idempotency-Key` after an edit returns `200` with the current, edited garment.

Focused tests, from `backend` (the second command needs Docker):

```powershell
.\mvnw.cmd '-Dtest=GarmentTest,ReviseGarmentServiceTest,GarmentRevisionRequestTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=ReviseGarmentApiIT,ConcurrentGarmentRevisionIT,GarmentRevisionSchemaIT,WardrobeFailureIT,IdentityOpenApiContractIT,CorsSecurityIT' verify
```

### Photo-supported garments

US-GAR-003 adds one private photo to a **new** garment in two explicit steps:

1. `POST /api/v1/wardrobe/photo-uploads`: `multipart/form-data` with the file in the part `photo`, header `Idempotency-Key` (a new UUID per intended upload). The backend checks that the bytes are genuinely JPEG, PNG or HEIC/HEIF (the file name and declared type are ignored), at most 15,000,000 bytes, with the shorter side of the original at least 512 pixels. It stores a normalized JPEG: orientation applied, all metadata including location removed, longer side at most 2048 pixels. The answer is `201` with a staged photo (`status: READY`, `expiresAt`). **Staging creates no garment.**
2. Review it with `GET /api/v1/wardrobe/photo-uploads/{id}/content`, cancel it with `DELETE /api/v1/wardrobe/photo-uploads/{id}`, or confirm the garment with the usual `POST /api/v1/wardrobe/garments` plus `"photoUploadId": "<id>"`.

Garment detail then shows `photo` (`contentType`, `width`, `height`), and `GET /api/v1/wardrobe/garments/{id}/photo` returns the image. Unconfirmed photos expire after the pending lifetime of 24 hours (approved by the Product Owner; `capsuleai.wardrobe.photo-upload.pending-ttl`) and are deleted by an in-process cleanup. Attached photos are never deleted by it.

| Outcome | Response |
| --- | --- |
| Not JPEG/PNG/HEIC/HEIF, above 15,000,000 bytes, shorter side below 512, unreadable | `422 PHOTO_UNSUPPORTED_FORMAT` / `PHOTO_TOO_LARGE` / `PHOTO_TOO_SMALL` / `PHOTO_UNREADABLE`; nothing stored |
| A HEIF file with several images | The approved target is the file's primary image, but primary-image selection is **off** by default (`capsuleai.wardrobe.photo.heif-primary-image-selection=false`) until it is verified. While it is off: `422 PHOTO_MULTIPLE_IMAGES`, nothing stored |
| Same upload key, different photo | `422 PHOTO_UPLOAD_KEY_REUSED` |
| Unknown or another account's staged photo | `404 PHOTO_UPLOAD_NOT_FOUND` |
| Cancelled, expired, still receiving, or already attached | `409 PHOTO_UPLOAD_NOT_USABLE` (a garment creation with it fails; it never falls back to a garment without a photo) |
| Garment without a photo, or its photo is missing | `404 GARMENT_PHOTO_UNAVAILABLE`; garment detail still works |
| Storage, decoder or database unavailable | `503 TEMPORARILY_UNAVAILABLE`; outcome not confirmed |

Image routes answer `Cache-Control: no-store, private`. Send `Accept: image/jpeg, application/problem+json`.

**Local setup.** `docker compose --env-file .env up -d` now also starts `s3mock` (Adobe S3Mock 5.1.0, development only) on `127.0.0.1:9090`, and the `local` profile points at it. HEIC/HEIF needs libheif's tools on the PATH: `heif-dec` and `heif-info`. Set `CAPSULE_HEIF_DECODER` or `CAPSULE_HEIF_INFO` if yours are named differently.

- Ubuntu 24.04: `sudo apt-get install libheif-examples libheif-plugin-libde265`. Its libheif 1.17 names the decoder `heif-convert` (`heif-dec` exists from libheif 1.18), so also set `CAPSULE_HEIF_DECODER=heif-convert`; CI detects the name itself.
- Windows: install libheif via MSYS2 (`pacman -S mingw-w64-ucrt-x86_64-libheif`) and add its `bin` to PATH.

Without these tools, HEIC uploads answer `503`, never "unsupported". The toolchain was approved by the Product Owner (OPEN-S3-08) but still needs verification procedure V1–V8 in the Sprint 3 decision record. Enable `capsuleai.wardrobe.photo.heif-primary-image-selection=true` in an environment only after V4 and V8 have passed there (OPEN-S3-11).

**Deployment.** Set `CAPSULE_PHOTO_BUCKET`, `CAPSULE_PHOTO_REGION` and either an IAM role (default credential chain) or `CAPSULE_PHOTO_ACCESS_KEY_ID` / `CAPSULE_PHOTO_SECRET_ACCESS_KEY` for a least-privilege user limited to `s3:PutObject`, `s3:GetObject` and `s3:DeleteObject` on the photo prefix. The bucket must block public access. AWS account, region, budget and production deployment are **not** established by this README.

Focused tests, from `backend`:

```powershell
.\mvnw.cmd '-Dtest=PhotoUploadTest,StagePhotoUploadServiceTest,PhotoBackedGarmentCreationTest,PhotoUploadLifecycleServiceTest,ImageIoPhotoInspectorTest,HeifDecoderTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=PhotoUploadApiIT,PhotoGarmentApiIT,ConcurrentPhotoConfirmationIT,PhotoUploadCleanupIT,PhotoUploadSchemaIT,S3PhotoStorageIT,HeifDecodingIT' verify
```

`HeifDecodingIT` skips locally when libheif is missing, unless `CAPSULEAI_REQUIRE_HEIF=true` (as in CI). It also runs the primary-image tests with selection enabled, which is the automated part of verification V4/V8 on that machine. Without a local libheif, run it in an Ubuntu 24.04 container with `libheif-examples`, `libheif-plugin-libde265` and `libheif-plugin-x265` installed, `CAPSULE_HEIF_DECODER=heif-convert` and `CAPSULEAI_REQUIRE_HEIF=true`.

### Personal preferences

US-PROF-001 adds the account's own declared profile styles and common-need priorities:

- `GET /api/v1/personal-context/preferences`: always `200`. Nothing declared yet means `revision: null`, `styles: []` and every need `null`. That is absent context, not a default persona.
- `PATCH /api/v1/personal-context/preferences`: send `expectedRevision` (`null` for the first declaration, otherwise the `revision` last read) and only what changes.

| In the body | Effect |
| --- | --- |
| `styles` omitted / `null` or `[]` / array | Keep / clear / replace (codes `MINIMAL`, `CASUAL`, `SMART_CASUAL`, `CLASSIC`, `STREETWEAR`, `SPORTY`, `FORMAL`) |
| `commonNeeds` omitted | Keep every need |
| `commonNeeds.<NEED>`: `null` / `0`–`3` | Unset / Not Relevant, Low, Medium, High (`EVERYDAY_CASUAL`, `WORK_PROFESSIONAL`, `SCHOOL_UNIVERSITY`, `FORMAL_SPECIAL_EVENT`, `TRAVEL`, `SPORT_ACTIVE`) |

An explicit `0` stays `0`; it is never replaced by a default. Garment Style codes are not profile styles. A stale `expectedRevision`, or a second first declaration, is `409 REVISION_CONFLICT`: reload, review and submit again. After a lost response, reload before retrying; a retry with the original `expectedRevision` is never applied twice. Nothing else (wardrobe access, garment creation) depends on preferences.

Focused tests, from `backend`:

```powershell
.\mvnw.cmd '-Dtest=DeclaredPreferencesTest,RevisePreferencesServiceTest,PreferencesRevisionRequestTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=PreferencesApiIT,ConcurrentPreferencesIT,PreferencesSchemaIT,CurrentPersonalContextIT,DatabaseSchemaOwnershipIT,IdentityOpenApiContractIT' verify
```

### Location and weather

US-CTX-001 adds `GET`/`PATCH /api/v1/personal-context/location`:

- **The selection.** One per account, `DEVICE` or `MANUAL` (a manual city needs a `label`), with its own `revision`. The server rounds it to two decimals before storing it or sending it anywhere. `selection: null` clears it.
- **The environment.** It is reported separately as `NO_SELECTION`, `CURRENT` (with the reading and both `observedAt` and `retrievedAt`), or `UNAVAILABLE` with a reason.
- **How weather is acquired.** Weather comes from Open-Meteo after the selection is committed, within one 2-second deadline. A reading is current while its `observedAt` is at most 30 minutes old.

**Weather provider switch.** The **Open-Meteo terms of use, attribution and eligibility for a deployment are not reviewed**:

- `capsuleai.personal-context.weather.enabled` defaults to `true`. Set `CAPSULE_WEATHER_ENABLED=false` to switch the provider off without a code change. The API then reports `UNAVAILABLE` / `NOT_CONFIGURED`.
- The `local` profile defaults to `false`, so a local run makes no provider request unless `CAPSULE_WEATHER_ENABLED=true` is set deliberately.
- Tests never contact the provider.

Focused tests, from `backend`:

```powershell
.\mvnw.cmd '-Dtest=LocationSelectionTest,WeatherFreshnessTest,OpenMeteoResponseTranslatorTest,OpenMeteoWeatherProviderTest,ReviseLocationServiceTest,PersonalContextWeatherPropertiesTest' test
.\mvnw.cmd '-Dtest=HarnessSmokeTest' '-Dit.test=LocationSchemaIT,LocationContextApiIT,ConcurrentLocationIT,PreferencesSchemaIT,DatabaseSchemaOwnershipIT,IdentityOpenApiContractIT' verify
```

## 10. Database migrations

The Boot Flyway starter, PostgreSQL Flyway module and JDBC driver apply real migrations on configured startup. Common properties select `classpath:db/migration` and disable Flyway clean.

`V1__foundation.sql` establishes migration plumbing. V2–V5 create and evolve the Identity tables `identity_account`, `identity_session` and `identity_refresh_token` in Flyway's default schema. `V6__move_identity_tables_into_identity_schema.sql` moves those three tables, with all their rows, indexes and constraints, into the `identity` schema (AR-01); it copies and drops nothing. `V7__create_identity_password_reset.sql` (US-AUTH-005) adds `identity.identity_password_reset`, its attempt counters `identity.identity_password_reset_attempt` and the `PASSWORD_RESET` session-revocation reason. `V8__create_wardrobe_garment.sql` (US-GAR-001) creates the `wardrobe` schema with `wardrobe.wardrobe_garment` and its two set tables, `wardrobe.wardrobe_garment_material` and `wardrobe.wardrobe_garment_style`. `V9__add_wardrobe_garment_revision.sql` (US-GAR-002) adds the optimistic `revision` column (starting at 1) to `wardrobe.wardrobe_garment`. `V10__create_wardrobe_photo_upload.sql` (US-GAR-003) creates `wardrobe.wardrobe_photo_upload`, the staged-photo lifecycle table. `V11__create_personal_context_preferences.sql` (US-PROF-001) creates the `personal_context` schema with `personal_context.personal_context_preferences` and its two set tables. Flyway maintains `flyway_schema_history`, which stays in the default schema. After successful startup, inspect it from root:

```powershell
Set-Location 'D:\CapsuleAI'
docker compose --env-file .env exec postgres psql -U capsuleai_dev -d capsuleai_dev -c 'SELECT version, description, success FROM flyway_schema_history ORDER BY installed_rank;'
```

Expect successful rows for versions `1` to `11`. Restart Boot using the same settings and confirm each remains applied once. List the Identity tables in their schema:

```powershell
docker compose --env-file .env exec postgres psql -U capsuleai_dev -d capsuleai_dev -c '\dt identity.*'
```

Query them schema-qualified, for example `SELECT count(*) FROM identity.identity_account;`. An unqualified `identity_account` no longer resolves.

**Privileges V6 needs.** `ALTER TABLE … SET SCHEMA` may only be run by the owner of the table, and `CREATE SCHEMA` needs the `CREATE` privilege on the database. Both hold when the role that runs Flyway is the role that ran V1–V5, as in every current environment. If a deployment migrates with a different role, V6 fails before changing anything (it is one transaction). Grant the privileges, or run Flyway as the owning role, and start again.

Future files follow `V<version>__<description>.sql` with **two underscores**:

- Add a new migration for selected-story changes; do not edit an already applied shared migration.
- Each migration after V6 changes exactly one owner schema and qualifies every table.
- The first story that persists a module's state creates that module's schema (`CREATE SCHEMA IF NOT EXISTS wardrobe;`).
- Do not change Flyway's `schemas`, `default-schema` or `table` settings: the schema history would move, and Flyway would try to re-apply V1–V5 on existing databases.
- Diagnose checksum mismatches rather than automatically cleaning, repairing or resetting data.

## 11. Automated testing

| Suite | Purpose | Infrastructure |
| --- | --- | --- |
| Fast foundation — `HarnessSmokeTest` | Test-only behavior with a fake, Mockito stub/call verification and AssertJ assertions | No Spring, database or Docker |
| Architecture — `ArchitectureDependencyTest` | Framework-free domain/application/API; modules use each other only through `api`; no private model in an `api`; Spring JDBC only in persistence adapters/configuration; no module cycles; every module registered in `BusinessModule`; independent inbound/outbound adapters; deliberate-violation detectors for each rule | Compiled classes; no Docker/database |
| SQL ownership — `PersistenceOwnershipSqlTest` | Production SQL uses only its own module's schema, always qualified; each migration after V6 changes one owner schema; detectors for cross-context joins, unqualified tables and cross-schema foreign keys | Source files; no Docker/database |
| Identity unit — `identity/**/*Test` | Email, password, display-name, session and rotation policies; use cases with in-memory fakes; JWT converter and error translation; CORS origin validation (`CorsPropertiesTest`) | No database or Docker |
| Integration — `DatabaseSmokeIT` | Boot wiring, real SQL and no pending migration | Docker; disposable PostgreSQL |
| Schema ownership — `DatabaseSchemaOwnershipIT` | On the migrated database: only owner schemas besides `public`; `public` holds only Flyway's history; tables in their owner's schema; no cross-schema foreign key or view | Docker; PostgreSQL catalog |
| Identity relocation — `IdentitySchemaRelocationIT` | V6 on a realistic V1–V5 database with accepted accounts, sessions and refresh tokens: rows, indexes and constraints survive, adapters work, history stays valid, a restart applies nothing; fresh databases migrate completely | Docker; a separate database per test (`IsolatedMigrationDatabase`) |
| Wardrobe unit — `wardrobe/**/*Test` | Vocabularies checked against the approved property catalogue, Brand/Price rules, field-by-field entry validation, idempotent addition with fakes | No database or Docker |
| Wardrobe integration — `wardrobe/**/*IT` | V8 constraints, schema placement and upgrade, every vocabulary value round-trip, protected API, owner isolation, retries/concurrency, injected failures | Docker; real application, filter chain and PostgreSQL |
| Identity integration — `identity/**/*IT` | Schema constraints; registration/login/logout/refresh APIs; security chain; cross-origin browser access (`CorsSecurityIT`); concurrency; session-authority outage (`SessionAuthorityOutageIT`); OpenAPI contract (`IdentityOpenApiContractIT`) | Docker; real application, filter chain and PostgreSQL |

JUnit Jupiter runs the tests; AssertJ expresses outcomes and Mockito controls selected dependencies.

From `backend`, run the fast unit/architecture tests:

```powershell
Set-Location 'D:\CapsuleAI\backend'
.\mvnw.cmd test
```

Expected: zero failures/errors/skips. Focus one class for diagnosis:

```powershell
.\mvnw.cmd '-Dtest=HarnessSmokeTest' test
.\mvnw.cmd '-Dtest=ArchitectureDependencyTest' test
```

For the complete suite, leave Docker running:

```powershell
.\mvnw.cmd --batch-mode --no-transfer-progress clean verify
```

Expected: every Surefire and Failsafe suite passes with zero failures, errors or skips; read the actual counts from the reports. To select one IT:

```powershell
.\mvnw.cmd '-Dit.test=DatabaseSmokeIT' verify
```

This still runs fast tests; `it.test` selects Failsafe's integration class.

`DatabaseSmokeIT` uses `@SpringBootTest(NONE)`, profile `test` and a Testcontainers 2.x PostgreSQL container with `@ServiceConnection`. Identity ITs extend `IdentityIntegrationTestSupport`: the full application and security chain through MockMvc, Testcontainers PostgreSQL, a controllable clock and the disposable signing key in `application-test.properties`. Boot receives temporary connection details; development Compose, private .env credentials and a fixed host port are unnecessary. Docker must remain running even if the development database is stopped.

Inspect fresh reports:

```powershell
Get-Content .\target\surefire-reports\*.txt
Get-Content .\target\failsafe-reports\*.txt
```

Surefire runs `*Test` classes during `test`. Failsafe runs `*IT` during `integration-test` and enforces results during `verify`. Thus `test`/`package` omit the database IT; do not stop verification at `integration-test`. Both plugins reject an entirely empty suite; CI additionally requires the named reports described in Section 13.

The invalid architecture fixtures belong in **test sources**. Each detector passes when its expected violation is found. The rules tolerate empty feature roles. They check dependencies, SQL text and database structure, not runtime authorization, and the single database role can still reach every schema at runtime. Extend them with real code.

Mockito can print a Java 21 self-attachment warning while tests still pass. Consult its version-specific agent guidance when maintaining the toolchain; do not skip tests to hide infrastructure failures.

## 12. Maven commands

Run project commands from `backend` using the Wrapper.

| Command | Current effect |
| --- | --- |
| `.\mvnw.cmd compile` | Compile production Java and copy resources |
| `.\mvnw.cmd test` | Compile tests and run the fast unit/architecture suites; no Docker |
| `.\mvnw.cmd package` | Run preceding phases and package the executable JAR; no database IT |
| `.\mvnw.cmd verify` | Include packaging, Failsafe IT and result enforcement |
| `.\mvnw.cmd --batch-mode --no-transfer-progress clean verify` | Remove stale target output and repeat complete unit + integration verification |
| `.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=local'` | Start the configured development application; not build/test verification |

Lifecycle phases include earlier phases. Packaging success does not prove IT execution. Linux CI uses `bash ./mvnw` for the same pinned distribution. See [Failsafe usage](https://maven.apache.org/surefire/maven-failsafe-plugin/usage.html).

## 13. Continuous integration

Root [backend-ci.yml](../.github/workflows/backend-ci.yml) ("Backend CI/CD") runs for pushes to `main` and PRs targeting `main` or any `sprint_*` branch. It has three jobs:

| Job | Runs for | Does |
| --- | --- | --- |
| `verify` | Every run | Full Maven verification and the report guard below; hands the executable JAR to `image` |
| `image` | Every run, after `verify` | Builds [Dockerfile](Dockerfile) from that JAR and runs [the container smoke test](../ops/ci/container-smoke-test.sh) against the [teammate Compose stack](../ops/teammate/compose.yaml) |
| `publish` | Pushes to `main` only, after `image` | Pushes the smoke-tested image to `ghcr.io/<owner>/capsuleai-backend` as `sha-<commit>` and (forward only) `main` |

Nothing is deployed. Teammates run the published image with [ops/teammate](../ops/teammate/README.md). The complete guide, from concepts to troubleshooting, is [docs/engineering/ci-cd](../docs/engineering/ci-cd/README.md).

The `verify` job uses Ubuntu 24.04, Temurin 21 and PowerShell run steps. It checks out source, caches Maven dependencies using the backend POM, checks Docker, then runs `bash ./mvnw --batch-mode --no-transfer-progress clean verify` from `backend`.

A guard requires a named set of Surefire/Failsafe XML reports (foundation, architecture and the Sprint 1 Identity suites, including `SessionAuthorityOutageIT` and `IdentityOpenApiContractIT`), each with at least its stated test count and no failures/errors/skips. Reports upload as `backend-test-reports` even after failure; upload success cannot erase a failed build. Paths remain relative to the repository root. Permissions are read-only (only `publish` adds `packages: write`), checkout credentials are not persisted and the `verify` timeout is 20 minutes. Testcontainers supplies PostgreSQL for the tests; the `image` job's smoke test starts a disposable Compose project and removes it afterwards.

**Baseline evidence:** [PR #1](https://github.com/luubinhdeptrai/CapsuleAI/pull/1) merged at `f0a6480`. Its [main-branch run](https://github.com/luubinhdeptrai/CapsuleAI/actions/runs/39603004558) completed successfully through Docker/build/report guard/upload, inspected on 2026-10-21. Check the latest relevant revision for later changes. Hosted CI does not verify a developer's private local credentials.

## 14. Development workflow

1. Inspect existing work, update your baseline through the normal Git process and use a scoped branch. Do not push directly to `main`.
2. Refine candidate Story/AC, feasibility and dependencies; Sprint Planning selects work **before** full implementation-level design.
3. For selected work, use **JIT / Just-Enough Design → Automated Test + Implementation → Refactor → Integration Verification → PR / CI / Review**. Selective TDD is useful; strict TDD is not mandatory.
4. Preserve ownership/private models and update affected contracts, migrations, tests and source documents when their truth changes.
5. For code/configuration changes, run focused checks and full `clean verify` before review; inspect actual counts and current CI.
6. Stage explicit intended paths and open a PR linked to relevant PBI/Story IDs. Resolve required CI/review findings before completion.

Before a commit, from root:

```powershell
Set-Location 'D:\CapsuleAI'
git status --short
git diff --check
git diff --cached --check
git diff --cached --name-only
```

Stage with `git add -- <actual-intended-path>` before inspecting the staged change. Exclude private .env, generated target output and secrets. Story AC plus the [Definition of Done](../docs/06-scrum/definition-of-done.md) govern completion; foundation completion does not mark product stories Done.

## 15. Current limitations and next steps

Production source contains Identity's Sprint 1 authentication: registration, login, JWT plus persistent session authority on every protected request, refresh rotation and current-session logout. Sprint 2 adds email password recovery with account-wide session revocation. It also adds manual garment creation. It also adds current-wardrobe browsing and garment detail. Sprint 3 adds confirmed garment editing with optimistic revisions (US-GAR-002). It also adds private photos for new garments (US-GAR-003; real AWS deployment not verified) and the account's declared styles and common needs (US-PROF-001). Garment removal, photos for existing garments and all other business endpoints, Python/media/provider integrations and production deployment remain unimplemented; recovery has been verified against Mailpit, not against a chosen production email provider, and real delivery evidence is still required before release.

Architecture tests protect module boundaries, SQL ownership and schema placement at build time; database privileges do not separate schemas at runtime. The local-password fallback noted in Section 9 remains a configuration caveat; explicitly supply private credentials and check setup on each actual environment.

After normal foundation handoff, follow **Backlog Refinement → Sprint Planning → selected-story JIT design and automated implementation**. Add only needed APIs/data detail/interaction/state models. Do not predesign the whole MVP or duplicate baseline decisions into ADR files; ADA/Selected Decisions already record them.

## 16. Troubleshooting

| Symptom | First check |
| --- | --- |
| Wrapper fails / Java mismatch | Compare Java/compiler/Wrapper and JAVA_HOME; align editor runtime. First downloads need network access. |
| Datasource URL missing | Activate `local` and supply settings in the launching terminal; .env configures Compose. |
| Startup: signing-secret not configured / too short | Set `CAPSULE_JWT_SIGNING_SECRET` in the launching terminal (Section 9): Base64 of at least 32 bytes. |
| Protected request returns 503 `TEMPORARILY_UNAVAILABLE` | PostgreSQL is unreachable, so session authority cannot be checked; the token was not found invalid. Check the database (Section 8) and retry. |
| Password authentication fails | Check intended user/database/port and private password against original initialization; editing .env does not update an existing volume. |
| Docker/Testcontainers unavailable | Check Linux engine and `docker info`; do not substitute the development database or skip the required IT. |
| Port 8080/5433 occupied | Identify its owner; stop your own earlier instance or consistently change database port/application URL. Do not kill unknown processes. |
| Integration tests did not run | `test`/`package` intentionally omit ITs; use `verify` and inspect Failsafe. |
| Invalid architecture fixture | Intentional test-only violation; its detector must find it. Production import excludes tests. |
| Root HTTP 401 | Expected: unknown routes are protected by default. |
| Startup: `password-reset.sender-address` or `instruction-link is not configured` | Run with the `local` profile (it has Mailpit defaults) or set `CAPSULE_MAIL_FROM` and `CAPSULE_PASSWORD_RESET_LINK` (Section 9). |
| Forgot Password answers 202 but no email arrives | Expected for an unregistered email. Otherwise check Mailpit at <http://localhost:8025>, then the log line "Password-reset instructions could not be handed to the mail server" and the `CAPSULE_MAIL_*` settings. The response is deliberately the same either way. |
| Startup: `capsuleai.cors.allowed-origins entry … is not an exact origin` | Fix that entry in `CAPSULE_CORS_ALLOWED_ORIGINS`: `scheme://host[:port]` only (Section 9, Browser access). |
| Browser console: blocked by CORS policy; preflight `403` | The page's origin is not listed exactly (scheme, host and port must match), or it asked for a method/header other than `GET`/`POST` and `Authorization`/`Content-Type`/`Accept`. Fix the list and restart Boot. |
| Browser: `Failed to fetch` and the backend logs nothing | Not CORS. Check that Boot runs on the server URL's port, that the browser runs on the same machine, and that the Local Network Access prompt was allowed (site settings). Use Chrome, Edge or Firefox if a browser blocks `http://localhost` from an HTTPS page as mixed content. |
| Preflight succeeds but the request returns 401 | Expected without a usable access token: log in again or renew, then **Authorize** with the new `accessToken`. CORS never authenticates a request. |
| Flyway checksum mismatch | Inspect the applied change and use a reviewed forward migration; do not reset/repair blindly. |
| `relation "identity_account" does not exist` | Since V6 the Identity tables are in the `identity` schema. Write `identity.identity_account` (all SQL is schema-qualified). |
| `PersistenceOwnershipSqlTest` fails | Read the message. It names the file and line, and either the qualified table name to use or the other module whose table was used. In the second case, use that module's published `api` instead of its table. |

Share the nonsecret command, directory and minimal error. Do not publish environment dumps, resolved Compose configuration or sensitive logs.

## 17. Authoritative references

- [Engineering Baseline Setup Guide](../docs/engineering/engineering-baseline-setup-guide.md) — detailed checkpoint learning/troubleshooting.
- [Selected Decisions](../docs/04-architecture/selected-architecture-decisions.md), [Decision Analysis](../docs/04-architecture/architecture-decision-analysis.md) and [ADD](../docs/04-architecture/ADD.md) — architecture selections/rationale/realization.
- [Logical](../docs/04-architecture/views/logical-view.puml), [Implementation](../docs/04-architecture/views/implementation-view.puml), [Deployment](../docs/04-architecture/views/deployment-view.puml) and [Data](../docs/04-architecture/views/data-view.puml) Views — canonical boundaries.
- [Test Strategy](../docs/07-testing/test-strategy.md) and [Definition of Done](../docs/06-scrum/definition-of-done.md) — verification/completion.
- [Scrum Development Workflow](../Initial%20files/CapsuleAI_Scrum_Development_Workflow.md) — process authority.

This README describes the current executable foundation; requirements, architecture and workflow retain their own authority.
