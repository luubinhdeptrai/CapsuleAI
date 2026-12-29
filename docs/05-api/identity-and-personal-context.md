# Identity & Personal Context APIs

Reference for the newly added Identity and Personal Context endpoints (implemented with `V16__add_personal_context_app_preferences.sql`). For the complete machine-readable contract covering all Sprint 1–4 and new endpoints, see [openapi.yaml](./openapi.yaml).

---

## Overview & Authentication

All endpoints documented below are **protected by default** (`IdentitySecurityConfiguration` `anyRequest().authenticated()`). Every request must send a valid, active access token:

```http
Authorization: Bearer <accessToken>
```

- Unauthenticated, malformed, expired, or logged-out requests return **`401 Unauthorized`** with `Content-Type: application/problem+json` and `code: "AUTHENTICATION_REQUIRED"`.
- Every endpoint is strictly scoped to the authenticated account (`@AuthenticationPrincipal AuthenticatedAccount`). No request accepts an owner/account identifier.
- All error responses follow **RFC 9457** (`application/problem+json`) with a stable machine-readable `code` and (for validation failures) a `fieldErrors` array of `{ "field": "<name>", "code": "<REASON>" }`. Submitted values are never echoed in error bodies.

---

## Endpoints Summary

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/api/v1/auth/me` | Return the authenticated account's basic profile and derived handle |
| `GET` | `/api/v1/personal-context/app-preferences` | Read app preferences (returns defaults with `revision: null` if never saved) |
| `PATCH` | `/api/v1/personal-context/app-preferences` | Presence-aware update of app preferences with optimistic locking |
| `GET` | `/api/v1/personal-context/locations/search` | Search curated global and Vietnamese cities (offline, diacritic-insensitive) |

---

## 1. `GET /api/v1/auth/me`

Returns the authenticated account's basic profile metadata (`AuthController#me`).

### Request

- **Headers**: `Authorization: Bearer <accessToken>` (required)
- **Parameters / Body**: None

### Response — `200 OK` (`AccountProfileResponse`)

| Field | Type | Nullable | Default / Notes |
| --- | --- | --- | --- |
| `accountId` | `string` (UUID) | No | Account identifier |
| `email` | `string` | No | Normalized account email address |
| `displayName` | `string` | Yes | User's display name, or `null` when omitted at registration |
| `handle` | `string` | No | Derived `@<slug>` from `displayName` when non-blank, otherwise email local-part (NFD diacritic stripping, `đ`/`Đ` → `d`, lowercase, non-`[a-z0-9]` collapsed to `-`, leading/trailing `-` stripped; falls back to `@user`) |
| `createdAt` | `string` (ISO-8601 UTC) | No | Account creation timestamp |

### Example Response

```json
{
  "accountId": "6f1f6e2d-4c5c-4c8d-9e3c-2f8a1e6c9a10",
  "email": "minh.tran@example.com",
  "displayName": "Trần Minh Anh",
  "handle": "@tran-minh-anh",
  "createdAt": "2026-12-01T08:30:00Z"
}
```

When `displayName` is omitted at registration:

```json
{
  "accountId": "9c21d1a8-1f2e-4f7c-b3a4-8f3e2d1c0b9a",
  "email": "style.lover@example.com",
  "displayName": null,
  "handle": "@style-lover",
  "createdAt": "2026-12-01T08:30:00Z"
}
```

### Errors

| Status | `code` | When |
| --- | --- | --- |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/expired/revoked bearer token, or account no longer exists |
| `503` | `TEMPORARILY_UNAVAILABLE` | Database unreachable / transient failure |

### `curl` Example

```bash
curl -sS "$BASE_URL/api/v1/auth/me" \
  -H "Authorization: Bearer $ACCESS_TOKEN"
```

---

## 2. `GET /api/v1/personal-context/app-preferences`

Reads the authenticated account's app preferences (`PersonalContextAppPreferencesController#viewAppPreferences`). Never returns `404`: an account that has never saved app preferences receives the defaults with `revision: null`.

Stored in `personal_context.personal_context_app_preferences` (`V16`), separately revisioned from declared style preferences (`V11`), optional context (`V13`), and location (`V14`).

### Request

- **Headers**: `Authorization: Bearer <accessToken>` (required)
- **Parameters / Body**: None

### Response — `200 OK` (`AppPreferencesResponse`)

| Field | Type | Nullable | Default (never saved) |
| --- | --- | --- | --- |
| `temperatureUnit` | `string` (`CELSIUS` \| `FAHRENHEIT`) | No | `"CELSIUS"` |
| `weatherAwareSuggestions` | `boolean` | No | `true` |
| `morningReminder` | `boolean` | No | `false` |
| `morningReminderTime` | `string` (`HH:mm`, 24-hour) | No | `"08:00"` |
| `clothingSize` | `string` | Yes | `null` |
| `fitPreference` | `string` (`SLIM` \| `REGULAR` \| `LOOSE` \| `OVERSIZED`) | Yes | `null` |
| `revision` | `string` (opaque positive integer token) | Yes | `null` |

### Example Response (defaults)

```json
{
  "temperatureUnit": "CELSIUS",
  "weatherAwareSuggestions": true,
  "morningReminder": false,
  "morningReminderTime": "08:00",
  "clothingSize": null,
  "fitPreference": null,
  "revision": null
}
```

### Errors

| Status | `code` | When |
| --- | --- | --- |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/expired/revoked bearer token |
| `503` | `TEMPORARILY_UNAVAILABLE` | Database unreachable / transient failure |

### `curl` Example

```bash
curl -sS "$BASE_URL/api/v1/personal-context/app-preferences" \
  -H "Authorization: Bearer $ACCESS_TOKEN"
```

---

## 3. `PATCH /api/v1/personal-context/app-preferences`

Applies one presence-aware change to the authenticated account's app preferences guarded by optimistic locking (`PersonalContextAppPreferencesController#reviseAppPreferences`).

### Presence-Aware Semantics & Optimistic Locking

Each field in `AppPreferencesRevisionRequest` is deserialized as a raw `JsonNode` so three states are strictly distinguished:

1. **Omitted** — keeps the current value (or default on first write).
2. **JSON `null`** —
   - For `expectedRevision`: asserts no row exists yet (first-write guard). If a row already exists, returns `409 REVISION_CONFLICT`.
   - For nullable fields (`clothingSize`, `fitPreference`): clears the stored value to `null`.
   - For non-nullable fields (`temperatureUnit`, `weatherAwareSuggestions`, `morningReminder`, `morningReminderTime`): rejected with `400 VALIDATION_FAILED` (`UNSUPPORTED_VALUE`).
3. **Explicit value** — replaces the field after validation.

Additional invariants:
- **`expectedRevision` is always required** in the JSON body. Omitting it returns `400 VALIDATION_FAILED` with `{ "field": "expectedRevision", "code": "REQUIRED" }` **before any database lookup**.
- A revision token matches `^[1-9][0-9]{0,17}$`; treat it as an opaque string. Non-string values (e.g. JSON number `1`) or non-matching strings return `400 VALIDATION_FAILED` (`INVALID_FORMAT`).
- **No-op changes write nothing**: submitting values identical to the current state keeps the existing `revision` unchanged; submitting only defaults (or only `expectedRevision: null`) for an account with no row creates no record and returns `revision: null`.
- Concurrent conflicting writes are serialized atomically in PostgreSQL (`ON CONFLICT DO NOTHING` / `WHERE revision = :expectedRevision`). The loser receives `409 REVISION_CONFLICT`.

### Request Body (`AppPreferencesRevisionRequest`)

- **Headers**: `Authorization: Bearer <accessToken>` (required), `Content-Type: application/json`

| Field | Type | Required | Nullable | Constraints |
| --- | --- | --- | --- | --- |
| `expectedRevision` | `string` \| `null` | **Yes** (key must be present) | Yes | `null` if never saved; otherwise opaque token matching `^[1-9][0-9]{0,17}$` |
| `temperatureUnit` | `string` | No (omit to keep) | No | Exact enum: `CELSIUS`, `FAHRENHEIT` |
| `weatherAwareSuggestions` | `boolean` | No (omit to keep) | No | JSON boolean only |
| `morningReminder` | `boolean` | No (omit to keep) | No | JSON boolean only |
| `morningReminderTime` | `string` | No (omit to keep) | No | Matches `^([01][0-9]|2[0-3]):[0-5][0-9]$` |
| `clothingSize` | `string` \| `null` | No (omit to keep) | Yes | `null` clears; string is trimmed, must be 1–32 chars |
| `fitPreference` | `string` \| `null` | No (omit to keep) | Yes | `null` clears; exact enum: `SLIM`, `REGULAR`, `LOOSE`, `OVERSIZED` |

### Response — `200 OK` (`AppPreferencesResponse`)

Returns the full `AppPreferencesResponse` (same schema as `GET /api/v1/personal-context/app-preferences`).

### Examples

First write:

```json
{
  "expectedRevision": null,
  "temperatureUnit": "FAHRENHEIT",
  "weatherAwareSuggestions": false,
  "morningReminder": true,
  "morningReminderTime": "07:15",
  "clothingSize": "L",
  "fitPreference": "LOOSE"
}
```

Response (`200 OK`):

```json
{
  "temperatureUnit": "FAHRENHEIT",
  "weatherAwareSuggestions": false,
  "morningReminder": true,
  "morningReminderTime": "07:15",
  "clothingSize": "L",
  "fitPreference": "LOOSE",
  "revision": "1"
}
```

Partial update clearing nullable fields while keeping everything else:

```json
{
  "expectedRevision": "1",
  "clothingSize": null,
  "fitPreference": null
}
```

Response (`200 OK`):

```json
{
  "temperatureUnit": "FAHRENHEIT",
  "weatherAwareSuggestions": false,
  "morningReminder": true,
  "morningReminderTime": "07:15",
  "clothingSize": null,
  "fitPreference": null,
  "revision": "2"
}
```

### Errors

| Status | `code` | `fieldErrors[].code` | When |
| --- | --- | --- | --- |
| `400` | `VALIDATION_FAILED` | `REQUIRED` | `expectedRevision` key omitted |
| `400` | `VALIDATION_FAILED` | `INVALID_FORMAT` | `expectedRevision` is not `null` and not a valid revision token string |
| `400` | `VALIDATION_FAILED` | `UNSUPPORTED_VALUE` | Invalid enum/time/length, wrong JSON type, or `null` on a non-nullable field |
| `400` | `MALFORMED_REQUEST` | — | Missing or invalid JSON request body |
| `401` | `AUTHENTICATION_REQUIRED` | — | Missing/invalid/expired/revoked bearer token |
| `409` | `REVISION_CONFLICT` | — | `expectedRevision` does not match stored state (`null` when row exists, or stale token) |
| `503` | `TEMPORARILY_UNAVAILABLE` | — | Database unreachable / transient failure (safe to reload and retry) |

Example `400 VALIDATION_FAILED`:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Some app preferences are missing or invalid. Correct them and submit again; nothing was saved.",
  "code": "VALIDATION_FAILED",
  "fieldErrors": [
    {
      "field": "expectedRevision",
      "code": "REQUIRED"
    }
  ]
}
```

### `curl` Example

```bash
curl -sS -X PATCH "$BASE_URL/api/v1/personal-context/app-preferences" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"expectedRevision":null,"temperatureUnit":"FAHRENHEIT","morningReminder":true,"morningReminderTime":"07:15"}'
```

---

## 4. `GET /api/v1/personal-context/locations/search`

Offline geocoding search over a curated built-in index of **57 cities** (15 Vietnamese cities + 42 major global cities) with case- and diacritic-insensitive matching (`PersonalContextLocationSearchController#search`). Never performs external network calls.

### Query Parameters

| Parameter | Type | Required | Default | Constraints / Notes |
| --- | --- | --- | --- | --- |
| `q` | `string` | No | `null` | When omitted, empty, or blank after trimming, returns `{ "results": [] }`. Normalized via NFD diacritic stripping, `đ`/`Đ` → `d`, lowercase, collapsed whitespace. Matches city, aliases (e.g. `Saigon`, `HCMC`, `NYC`, `SF`, `Bali`), `label`, and country. |
| `limit` | `integer` (parsed from query string) | No | `5` | Must be an integer in `1..10`. Non-integers or out-of-range values return `400 VALIDATION_FAILED` (`field: "limit"`, `code: "UNSUPPORTED_VALUE"`). |

Ranking order: exact city match → city prefix / exact alias → alias prefix / label prefix → city substring → alias / label substring → country substring (ties preserve curated index order).

### Response — `200 OK` (`LocationSearchResponse`)

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `results` | `LocationCandidateResponse[]` | No | Empty array `[]` when `q` is blank or nothing matches |

`LocationCandidateResponse`:

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `label` | `string` | No | Display label formatted as `"<city>, <country>"` |
| `city` | `string` | No | Canonical city name |
| `country` | `string` | No | Canonical country name |
| `latitude` | `number` (`double`) | No | City latitude |
| `longitude` | `number` (`double`) | No | City longitude |

### Example Response (`?q=Đà%20Nẵng&limit=5`)

```json
{
  "results": [
    {
      "label": "Da Nang, Vietnam",
      "city": "Da Nang",
      "country": "Vietnam",
      "latitude": 16.0544,
      "longitude": 108.2022
    }
  ]
}
```

### Errors

| Status | `code` | `fieldErrors[].code` | When |
| --- | --- | --- | --- |
| `400` | `VALIDATION_FAILED` | `UNSUPPORTED_VALUE` | `limit` is not an integer or outside `1..10` |
| `401` | `AUTHENTICATION_REQUIRED` | — | Missing/invalid/expired/revoked bearer token |

### `curl` Example

```bash
curl -sS --get "$BASE_URL/api/v1/personal-context/locations/search" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  --data-urlencode "q=Đà Nẵng" \
  --data-urlencode "limit=5"
```

---

## Frontend Integration Notes

- **Profile header / handle**: Use `GET /api/v1/auth/me` (or `GET /api/v1/profile` for combined closet/wear stats) to display `displayName` (falling back to `handle` when `null`).
- **Optimistic locking on app preferences**: Always keep the latest `revision` returned by `GET` or `PATCH` (including `null` when never saved) and send it back verbatim as `expectedRevision`. Do not convert `revision` to a number.
- **Clearing vs keeping**: Send `null` explicitly to clear `clothingSize` or `fitPreference`; omit keys you do not want to modify. Never send `null` for `temperatureUnit`, `weatherAwareSuggestions`, `morningReminder`, or `morningReminderTime`.
- **Conflict recovery**: On `409 REVISION_CONFLICT`, re-fetch `GET /api/v1/personal-context/app-preferences`, merge or prompt the user, and retry with the fresh `revision`.
- **City autocomplete**: `GET /api/v1/personal-context/locations/search` is 100% offline and diacritic-insensitive, so users can type `"da nang"`, `"Đà Nẵng"`, or `"saigon"` directly. Feed the selected candidate's `{ latitude, longitude, label }` into `PATCH /api/v1/personal-context/location` with `source: "MANUAL"`.
- **Error mapping**: Branch on `problem.code` and `problem.fieldErrors[].code` rather than matching English `detail` text.

---

## Internal Published Java `api` Contracts (Module-to-Module Only)

Framework-free JDK-only published contracts exposed for downstream modules (such as `outfitadviceanduse` and `wardrobeintelligence`):

- **`com.capsuleai.identity.api.CurrentAccountIdentity`** (wired in `IdentityConfiguration`):
  - `Optional<AccountIdentitySummary> findByAccountId(UUID accountId)`
  - `AccountIdentitySummary(UUID accountId, String email, String displayName, String handle)` (`displayName` nullable)
- **`com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot`** (wired in `PersonalContextLocationConfiguration`):
  - `PersonalContextSnapshot findSnapshot(UUID accountId)`
  - `PersonalContextSnapshot(Set<String> styleCodes, Map<String, Integer> needPriorities, String genderContext, String bodyShape, String locationLabel, String weatherStatus, String weatherCondition, Double temperatureCelsius, Double apparentTemperatureCelsius, Integer humidityPercent, Double precipitationMm, Double windSpeedKmh, String weatherAttribution, String temperatureUnit, boolean weatherAwareSuggestions, boolean morningReminder, String morningReminderTime, String clothingSize, String fitPreference)`
  - Reuses `EnvironmentalContextService` and respects `capsuleai.personal-context.weather.enabled=false` (never triggers blocking network calls when weather is disabled).
