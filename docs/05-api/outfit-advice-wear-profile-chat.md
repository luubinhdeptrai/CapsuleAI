# Outfit Advice, Wear Events, Profile & Stylist Chat API

Reference documentation for all endpoints owned by `com.capsuleai.outfitadviceanduse` (schema `outfit_advice_and_use`, migrations `V18__create_outfit_advice_and_use.sql` and `V20__add_outfit_sharing.sql`).

> **Machine-readable contract:** [`./openapi.yaml`](./openapi.yaml) is the authoritative schema verified by `IdentityOpenApiContractIT`.

---

## 1. Overview & Cross-Cutting Rules

- **Base path:** `/api/v1`
- **Authentication:** Every endpoint in this module requires `Authorization: Bearer <accessToken>`. Missing, invalid, or logged-out tokens return `401` (`application/problem+json`).
- **Allowed HTTP methods:** `GET`, `POST`, `PATCH`, `DELETE` only (never `PUT`).
- **Validation order:** All required fields, UUID syntax, ISO-8601 dates, and controlled codes are validated **before** any DB or 404 lookup. Validation failures return HTTP `400` with RFC 9457 `application/problem+json`:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Some request fields are missing or invalid. Correct them and submit again.",
  "code": "VALIDATION_FAILED",
  "fieldErrors": [
    { "field": "title", "code": "REQUIRED" }
  ]
}
```

### Error Codes (`OutfitAdviceApiExceptionHandler`)

| HTTP | `code` | When returned |
|------|--------|---------------|
| `400` | `VALIDATION_FAILED` | Missing required field (`REQUIRED`), bad UUID/date/param type (`INVALID_FORMAT`), or invalid enum/slot (`UNSUPPORTED_VALUE`). Includes `fieldErrors: [{ field, code }]`. |
| `400` | `MALFORMED_REQUEST` | Missing or invalid JSON request body. |
| `401` | `AUTHENTICATION_REQUIRED` | Missing, expired, invalid, or revoked Bearer access token (handled by Spring Security). |
| `404` | `OUTFIT_NOT_FOUND` | Outfit ID does not exist, or belongs to another account that has not shared it. |
| `404` | `GARMENT_NOT_FOUND` | One or more `garmentIds` are missing, removed, or not owned by the authenticated account. |
| `404` | `WEAR_EVENT_NOT_FOUND` | Wear event ID does not exist or is not owned by the authenticated account. |
| `404` | `ACCOUNT_NOT_FOUND` | Account record missing during profile lookup. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Transient persistence/transaction failure. |

> **Malformed UUID path parameter behavior:** Unlike `wardrobe` endpoints that return `404` on malformed UUID path variables, `outfitadviceanduse` returns `400 VALIDATION_FAILED` (`INVALID_FORMAT`) on:
> - `GET /api/v1/outfits/by-garment/{garmentId}`
> - `DELETE /api/v1/outfits/{outfitId}`
> - `POST`/`DELETE /api/v1/outfits/{outfitId}/share`
> - `PATCH /api/v1/wear-events/{wearEventId}`
> - `DELETE /api/v1/wear-events/{wearEventId}`
>
> For `GET /api/v1/outfits/{outfitId}`, `POST /shuffle`, `POST /feedback`, `POST /save`, and `POST /try-on`, `{outfitId}` accepts either a UUID or a canonical comma-joined outfit key; an unrecognized value returns `404 OUTFIT_NOT_FOUND`.

---

## 2. Shared Response Schemas

### `OutfitPieceResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `id` | `string` (UUID) | No | Garment ID (same as `itemId`). |
| `itemId` | `string` (UUID) | No | Garment ID alias for frontend convenience. |
| `name` | `string` | No | Live garment `displayName` if current; snapshot name if removed. |
| `role` | `string` | No | Slot role: `TOP`, `DRESS`, `BOTTOM`, `OUTERWEAR`, `SHOES`, `BAG`, `HEADWEAR`. |
| `category` | `string` | No | Wardrobe `GarmentCategory` code (`TOPS`, `PANTS`, `SKIRTS`, `DRESSES_JUMPSUITS`, `OUTERWEAR`, `SHOES`, `BAGS`, `HEADWEAR`). |
| `subtype` | `string` | Yes | Wardrobe `GarmentSubtype` code if known. |
| `color` | `string` | No | Wardrobe `GarmentColor` code. |
| `brand` | `string` | Yes | Garment brand if set. |
| `hasPhoto` | `boolean` | No | `true` when the live garment currently has an attached photo (`false` if removed, and always `false` for `COMMUNITY`). |

### `OutfitResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `id` | `string` (UUID) | No | Random UUID for `USER_CREATED`; deterministic UUIDv3 derived from sorted comma-joined garment UUIDs for `GENERATED_SNAPSHOT`. |
| `title` | `string` | No | Outfit title. |
| `contextLabel` | `string` | No | Occasion/context label (e.g., `Everyday`, `Work`, `Smart Casual`, `Formal`, `Active`, `Rainy Day`). |
| `matchScore` | `integer` | No | Deterministic compatibility score clamped to `15..99`. |
| `summary` | `string` | No | Human-readable explanation of pieces, weather tuning, and completeness. |
| `origin` | `string` | No | `USER_CREATED` or `GENERATED_SNAPSHOT`. |
| `creatorName` | `string` | No | User's display name / handle for `USER_CREATED`; `"CapsuleAI"` for `GENERATED_SNAPSHOT`. For `COMMUNITY`: the creator's display name, or `"CapsuleAI member"` without one (never the email-derived handle). |
| `creatorLocation` | `string` | Yes | User's saved location label if configured. Always `null` for `COMMUNITY`. |
| `likeCount` | `integer` | No | `1` if liked by the caller, otherwise `0`. For `COMMUNITY`: likes of all users. |
| `remixCount` | `integer` | No | Currently `0`. |
| `postType` | `string` | No | `USER_OUTFIT`, `GENERATED`, or `COMMUNITY` (shared by another user). |
| `userFeedback` | `string` | Yes | `LIKE`, `DISLIKE`, or `null`. |
| `isSaved` | `boolean` | No | `true` if bookmarked in `saved_look`. |
| `isShared` | `boolean` | No | `true` while other users can see the outfit. |
| `pieces` | `OutfitPieceResponse[]` | No | Ordered by slot display order (`TOP`/`DRESS` → `BOTTOM` → `OUTERWEAR` → `SHOES` → `BAG` → `HEADWEAR`). |

### `OutfitListResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `outfits` | `OutfitResponse[]` | No | Matching outfits. |

### `CommunityOutfitPageResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `outfits` | `OutfitResponse[]` | No | One page of outfits shared by other users, all with `postType: "COMMUNITY"`. |
| `nextCursor` | `string` | Yes | Opaque; send it as `cursor` for the next page. `null` on the last page. |

### `WearEventGarmentResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `garmentId` | `string` (UUID) | No | Original garment UUID (plain identifier, no FK to `wardrobe`). |
| `name` | `string` | No | Immutable snapshot of garment name at log time. |
| `category` | `string` | No | Immutable snapshot of garment category at log time. |
| `color` | `string` | No | Immutable snapshot of garment color at log time. |

### `WearEventResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `id` | `string` (UUID) | No | Wear event ID. |
| `outfitId` | `string` (UUID) | Yes | Associated outfit ID if provided. |
| `outfitTitle` | `string` | No | Title recorded for the worn outfit. |
| `wornOn` | `string` (ISO date) | No | Date worn (`YYYY-MM-DD`). |
| `garments` | `WearEventGarmentResponse[]` | No | Immutable garment snapshots preserved even after garment removal. |
| `createdAt` | `string` (ISO instant) | No | UTC creation timestamp. |
| `updatedAt` | `string` (ISO instant) | No | UTC last update timestamp. |

### `ChatMessageResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `id` | `string` (UUID) | No | Message ID. |
| `role` | `string` | No | `USER` or `ASSISTANT`. |
| `text` | `string` | No | Message content. |
| `createdAt` | `string` (ISO instant) | No | UTC timestamp (`assistantMessage` is `userTime + 1ms` to preserve ordering). |

---

## 3. Home Feed

### `GET /api/v1/home`

Returns the personalized Home feed: weather styling summary plus up to 12 outfits (first 4 in `suggestedOutfits`, remainder up to index 12 in `moreOutfits`).

- **Weather gating rule:** Weather fields (`tempCelsius`, `feelsLikeCelsius`, `condition`) are populated **only** when `personalContext.weatherAwareSuggestions == true && "CURRENT".equals(weatherStatus)`. Otherwise those three fields are `null`, and scoring also ignores temperature/condition so recommendations stay consistent across Home, Outfits, Chat, and Insights.
- **Empty closet behavior:** Returns `isClosetEmpty: true`, `suggestedOutfits: []`, `moreOutfits: []`, and onboarding-friendly `recommendation` copy.
- **Status codes:** `200`, `401`.

#### `HomeFeedResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `weather` | `HomeWeatherResponse` | No | Weather/greeting card payload. |
| `suggestedOutfits` | `OutfitResponse[]` | No | Up to 4 top outfits (generated first, then user-created). |
| `moreOutfits` | `OutfitResponse[]` | No | Additional outfits (up to 8 more, 12 total across both lists). |
| `isClosetEmpty` | `boolean` | No | `true` when the user has 0 current garments. |

#### `HomeWeatherResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `tempCelsius` | `number` | Yes | Current temperature in °C (`null` if paused or unavailable). |
| `feelsLikeCelsius` | `number` | Yes | Apparent temperature in °C (`null` if paused or unavailable). |
| `condition` | `string` | Yes | Weather condition code (`null` if paused or unavailable). |
| `summary` | `string` | No | Short summary string (e.g., `"24°C with clear"` or paused/no-selection prompt). |
| `recommendation` | `string` | No | Actionable styling tip tailored to weather and closet state. |
| `locationLabel` | `string` | Yes | User's saved location label. |
| `weatherStatus` | `string` | No | `CURRENT`, `NO_SELECTION`, or `UNAVAILABLE`. |
| `attribution` | `string` | Yes | Weather provider attribution if configured. |
| `dateLabel` | `string` | No | Formatted UTC date (`"EEEE, MMM d"`, e.g., `"Tuesday, Dec 29"`). |
| `greetingName` | `string` | No | Display name, else email local-part, else `"there"`. |

```json
{
  "weather": {
    "tempCelsius": 29.0,
    "feelsLikeCelsius": 31.2,
    "condition": "CLEAR",
    "summary": "29°C with clear",
    "recommendation": "Reach for breathable cotton or linen pieces and skip heavy layers.",
    "locationLabel": "Ho Chi Minh City",
    "weatherStatus": "CURRENT",
    "attribution": "Open-Meteo",
    "dateLabel": "Tuesday, Dec 29",
    "greetingName": "Alice"
  },
  "suggestedOutfits": [],
  "moreOutfits": [],
  "isClosetEmpty": true
}
```

### Community feed

`/api/v1/home` and `/api/v1/outfits` only return the caller's own looks. Outfits made by **other users** come from the community feed, which also has content when the caller's closet is empty.

#### `GET /api/v1/community/outfits`

| Query | Default | Description |
|-------|---------|-------------|
| `limit` | `10` | Page size, clamped to `1..50`. |
| `cursor` | — | `nextCursor` of the previous page. Anything else returns `400` (`cursor`, `INVALID_FORMAT`). |
| `saved` | `false` | `true` returns only outfits the caller has saved. |

- Most recently shared first; the caller's own outfits are left out.
- An outfit is private until its owner shares it. It disappears for everyone else, including from saved lists, when the owner withdraws or deletes it.
- Only the outfit's own snapshot, its title and context, and the creator's display name are returned. Garment photos, location and the creator's weather are not.
- `GET /api/v1/outfits/{outfitId}`, `feedback`, `save` and `try-on` accept a shared outfit's ID. State is kept per post, never per garment set. `DISLIKE` returns `400` (`sentiment`, `UNSUPPORTED_VALUE`), and it cannot be logged as worn because the caller does not own its garments.
- **Status codes:** `200`, `400`, `401`.

#### `POST` / `DELETE /api/v1/outfits/{outfitId}/share`

Shares or withdraws one of the caller's own user-created outfits. Both can be repeated safely; sharing again keeps the original position. **Status codes:** `204`, `400`, `401`, `404`.

Demo content for local databases: `ops/teammate/seed-community.sql` (see `ops/teammate/README.md`).

---

## 4. Outfits

### Deterministic Outfit IDs & Evaluation Engine

- Valid complete templates: (`TOPS` + (`PANTS`|`SKIRTS`) + `SHOES`) or (`DRESSES_JUMPSUITS` + `SHOES`), optionally adding `OUTERWEAR`, `BAGS`, and `HEADWEAR`.
- Graceful fallback when a closet lacks shoes or a full 3-piece template: generates 2-piece pairs (`TOPS` + `PANTS|SKIRTS`, `TOPS` + `OUTERWEAR`, `DRESSES_JUMPSUITS` + `OUTERWEAR`) with a lower base score and `"Add shoes to complete this look."` in `summary`.
- Combination caps: up to `8` prioritized items per core bucket (`4` outerwear, `2` bags, `2` headwear), up to `240` combinations examined, up to `20` default top outfits.
- Deterministic identity: `outfitKey` is the sorted, deduplicated comma-joined garment UUID string; `outfitId` is `UUID.nameUUIDFromBytes(outfitKey.getBytes(UTF_8))`. Thus generated outfit IDs stay identical across `/home`, `/outfits`, `/outfits/{id}`, feedback, save, shuffle, and try-on.
- Scoring weights (`15..99`): completeness base (`56` complete / `42` fallback) + color harmony (`+4..+16`) + profile-to-garment style overlap (`+2..+12`) + weather suitability (`-8..+12`) + feedback preference (`+4` per liked piece capped `+10`, `-7` per disliked capped `-18`) + wear balance (`+5` unworn down to `-2` heavily worn) + photo completeness (`+2`).

### `GET /api/v1/outfits`

Lists user-created outfits followed by top generated outfits, enriched with saved and feedback state.

- **Query params:**
  - `context` (`string`, optional): case-insensitive substring match against `contextLabel`; `ALL` or blank disables filtering.
  - `limit` (`integer`, optional): default `24`, clamped to `1..50`. Non-integer → `400 VALIDATION_FAILED` (`field: "limit"`, `code: "INVALID_FORMAT"`).
- **Response:** `200 OutfitListResponse` (`401` if unauthenticated).

### `POST /api/v1/outfits`

Creates a `USER_CREATED` outfit owned by the caller. When `wearToday` is `true`, also records a wear event for today (UTC) in the **same database transaction**.

- **Request body (`CreateOutfitRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `title` | `string` | Yes | Non-blank (trimmed). |
| `contextLabel` | `string` | Yes | Non-blank (trimmed). |
| `garmentIds` | `string[]` | Yes | Non-empty array of valid UUID strings (deduplicated). Every ID must be currently owned by caller. |
| `wearToday` | `boolean` | No | Defaults to `false`. |

- **Status codes:** `201 OutfitResponse`, `400 VALIDATION_FAILED` (validated before garment lookup) / `MALFORMED_REQUEST`, `401`, `404 GARMENT_NOT_FOUND`.

```json
{
  "title": "Client Lunch",
  "contextLabel": "Work",
  "garmentIds": [
    "11111111-1111-1111-1111-111111111111",
    "22222222-2222-2222-2222-222222222222"
  ],
  "wearToday": true
}
```

### `GET /api/v1/outfits/by-garment/{garmentId}`

Returns user-created and evaluated generated outfits containing `garmentId` (capped at `24`).

- **Path param:** `garmentId` (UUID required; malformed → `400 VALIDATION_FAILED`, `INVALID_FORMAT`).
- **Response:** `200 OutfitListResponse`, `400`, `401`.

### `GET /api/v1/outfits/{outfitId}`

Resolves `outfitId` in order: (1) caller's `USER_CREATED` outfits, (2) evaluated generated outfits (all combinations examined, not just top 20), (3) caller's saved looks.

- **Status codes:** `200 OutfitResponse`, `401`, `404 OUTFIT_NOT_FOUND`.

### `DELETE /api/v1/outfits/{outfitId}`

Deletes a `USER_CREATED` outfit owned by the caller. Returns `ResponseEntity<Void>` (`204 No Content`).

- **Path param:** `outfitId` (UUID required; malformed → `400 VALIDATION_FAILED`, `INVALID_FORMAT`).
- **Status codes:** `204`, `400`, `401`, `404 OUTFIT_NOT_FOUND`.

### `POST /api/v1/outfits/{outfitId}/shuffle`

Swaps the garment in `role` for the next best owned garment matching that slot not already in the outfit, returning the updated outfit with a recalculated deterministic `id`, `matchScore`, and `summary`. If no alternative garment exists in that slot, returns the unchanged outfit (`200`).

- **Request body (`ShuffleOutfitRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `role` | `string` | Yes | The piece to swap, as named by `pieces[].role`. Case-insensitive. Accepted aliases: `TOP`/`TOPS`, `DRESS`/`DRESSES`/`DRESSES_JUMPSUITS`/`JUMPSUIT`, `BOTTOM`/`BOTTOMS`/`PANTS`/`SKIRT`/`SKIRTS`, `OUTERWEAR`/`JACKET`/`COAT`/`LAYER`, `SHOE`/`SHOES`/`FOOTWEAR`, `BAG`/`BAGS`/`ACCESSORY`, `HEADWEAR`/`HAT`/`CAP`. Invalid → `400 UNSUPPORTED_VALUE`. |

- **Status codes:** `200 OutfitResponse`, `400 VALIDATION_FAILED` (validated before outfit lookup), `401`, `404 OUTFIT_NOT_FOUND`.

### `POST /api/v1/outfits/{outfitId}/feedback`

Upserts caller feedback for the resolved outfit (stored under its canonical `outfitKey`).

- **Request body (`OutfitFeedbackRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `sentiment` | `string` | Yes | `LIKE` or `DISLIKE` (case-insensitive, trimmed). Invalid → `400 UNSUPPORTED_VALUE`. |

- **Response (`200 OutfitFeedbackResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `outfitId` | `string` | No | Echoes the requested `{outfitId}`. |
| `sentiment` | `string` | No | `LIKE` or `DISLIKE`. |
| `updatedAt` | `string` (ISO instant) | No | UTC update timestamp. |

- **Status codes:** `200`, `400 VALIDATION_FAILED` (before lookup), `401`, `404 OUTFIT_NOT_FOUND`.

### `DELETE /api/v1/outfits/{outfitId}/feedback`

Clears caller feedback matching `{outfitId}` or its resolved canonical key. Idempotent. Returns `204 No Content`.

- **Status codes:** `204`, `401`.

### `POST /api/v1/outfits/{outfitId}/save`

Bookmarks the resolved outfit into `outfit_advice_and_use_saved_look`. No request body.

- **Response (`200 SavedLookResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `outfitId` | `string` | No | Echoes the requested `{outfitId}`. |
| `title` | `string` | No | Outfit title snapshot. |
| `contextLabel` | `string` | No | Context label snapshot. |
| `garmentIds` | `string[]` (UUID) | No | Garment IDs saved with the look. |
| `savedAt` | `string` (ISO instant) | No | UTC save timestamp. |

- **Status codes:** `200`, `401`, `404 OUTFIT_NOT_FOUND`.

### `DELETE /api/v1/outfits/{outfitId}/save`

Removes a saved look matching `{outfitId}` or its resolved canonical key. Idempotent. Returns `204 No Content`.

- **Status codes:** `204`, `401`.

### `POST /api/v1/outfits/{outfitId}/try-on`

Creates and persists a try-on preview record for the resolved outfit. Request body is **optional**.

- **Request body (`TryOnPreviewRequest`, optional):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `modelPreset` | `string` | No | Blank/omitted defaults to `"GENERIC_NEUTRAL"`. |

- **Response (`201 TryOnPreviewResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `previewId` | `string` (UUID) | No | Created preview ID. |
| `outfitId` | `string` | No | Echoes the requested `{outfitId}`. |
| `modelPreset` | `string` | No | Applied model preset. |
| `status` | `string` | No | `"READY"`. |
| `summary` | `string` | No | Human-readable preview summary. |
| `garmentIds` | `string[]` (UUID) | No | Garment IDs included in the preview. |
| `createdAt` | `string` (ISO instant) | No | UTC creation timestamp. |

- **Status codes:** `201`, `401`, `404 OUTFIT_NOT_FOUND`.

---

## 5. Wear Events

Wear events store immutable snapshots (`snapshot_name`, `snapshot_category`, `snapshot_color`) in `outfit_advice_and_use_wear_garment` so **wear history, garment wear counts, and streaks survive garment removal** from `wardrobe`.

### Streak Calculation (`StreakCalculator`)

- Computed relative to UTC `today`.
- Counts consecutive days ending on `today`, or ending on `today - 1` if nothing has been logged today yet.
- Duplicate logs on the same date count once; future dates are ignored; returns `0` if neither `today` nor `yesterday` has an event.

### `GET /api/v1/wear-events`

Returns all wear events for the caller (newest `wornOn` first), aggregated garment wear counts, total count, and active day streak.

- **Response (`200 WearEventListResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `events` | `WearEventResponse[]` | No | All recorded wear events. |
| `garmentWearCounts` | `object` (`Map<string, integer>`) | No | Map of garment UUID string → wear count. |
| `totalOutfitsWorn` | `integer` | No | Total number of wear events. |
| `dayStreak` | `integer` | No | Active consecutive-day streak. |

- **Status codes:** `200`, `401`.

### `POST /api/v1/wear-events`

Records a wear event with immutable garment snapshots. Every garment in `garmentIds` must be currently owned by the caller.

- **Request body (`RecordWearEventRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `outfitId` | `string` | No | If non-blank, must be a valid UUID (`INVALID_FORMAT`). |
| `outfitTitle` | `string` | Yes | Non-blank (trimmed). |
| `garmentIds` | `string[]` | Yes | Non-empty array of valid UUID strings (deduplicated). |
| `wornOn` | `string` | Yes | ISO-8601 date `YYYY-MM-DD` (`INVALID_FORMAT`). |

- **Status codes:** `201 WearEventResponse`, `400 VALIDATION_FAILED` (before lookup), `401`, `404 GARMENT_NOT_FOUND`.

### `PATCH /api/v1/wear-events/{wearEventId}`

Partially updates an existing wear event owned by the caller. Omitting `garmentIds` preserves existing immutable garment snapshots (even if those garments were later removed from `wardrobe`).

- **Path param:** `wearEventId` (UUID required; malformed → `400 VALIDATION_FAILED`, `INVALID_FORMAT`).
- **Request body (`ReviseWearEventRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `outfitTitle` | `string` | No | If present (`!= null`), must be non-blank (`REQUIRED`). |
| `garmentIds` | `string[]` | No | If present (`!= null`), must be non-empty valid UUIDs; replaces snapshots after ownership check. |
| `wornOn` | `string` | No | If present (`!= null`), must be valid ISO date `YYYY-MM-DD` (`INVALID_FORMAT`). |

- **Status codes:** `200 WearEventResponse`, `400 VALIDATION_FAILED`, `401`, `404 WEAR_EVENT_NOT_FOUND` / `GARMENT_NOT_FOUND`.

### `DELETE /api/v1/wear-events/{wearEventId}`

Deletes a wear event owned by the caller (cascades to its garment snapshots). Returns `204 No Content`.

- **Path param:** `wearEventId` (UUID required; malformed → `400 VALIDATION_FAILED`, `INVALID_FORMAT`).
- **Status codes:** `204`, `400`, `401`, `404 WEAR_EVENT_NOT_FOUND`.

---

## 6. Profile Summary

### `GET /api/v1/profile`

Composes Identity (`CurrentAccountIdentity`), Personal Context (`CurrentPersonalContextSnapshot`), Wardrobe (`CurrentWardrobeSnapshot`), and Wear History.

- **Response (`200 ProfileSummaryResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `accountId` | `string` (UUID) | No | Authenticated account ID. |
| `name` | `string` | No | Display name (fallback: handle without leading `@`). |
| `handle` | `string` | No | Account handle (e.g., `@alice`). |
| `location` | `string` | Yes | Saved location label if configured. |
| `itemsCount` | `integer` | No | Live count of current garments in `wardrobe`. |
| `outfitsWornCount` | `integer` | No | Total recorded wear events (survives garment removal). |
| `dayStreak` | `integer` | No | Active consecutive-day wear streak. |
| `stylePreferences` | `string[]` | No | Profile style codes from Personal Context. |
| `history` | `OutfitHistoryEntryResponse[]` | No | Recorded wear events formatted for the profile timeline. |

#### `OutfitHistoryEntryResponse`

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `id` | `string` (UUID) | No | Wear event ID. |
| `dateLabel` | `string` | No | `"Today"`, `"Yesterday"`, or `"MMM d"` (e.g., `"Dec 27"`). |
| `wornOn` | `string` (ISO date) | No | `YYYY-MM-DD`. |
| `outfitTitle` | `string` | No | Logged outfit title. |
| `itemId` | `string` (UUID) | Yes | First garment ID in the event (thumbnail convenience). |
| `garmentIds` | `string[]` (UUID) | No | All garment IDs in the event. |

- **Status codes:** `200`, `401`, `404 ACCOUNT_NOT_FOUND`.

### `POST /api/v1/profile/wear-today`

Convenience shortcut that records a wear event for UTC `today` and returns the formatted history entry.

- **Request body (`WearTodayRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `outfitId` | `string` | No | Optional valid UUID (`INVALID_FORMAT`). |
| `outfitTitle` | `string` | Yes | Non-blank (trimmed). |
| `garmentIds` | `string[]` | Yes | Non-empty array of valid UUID strings. |

- **Status codes:** `201 OutfitHistoryEntryResponse`, `400 VALIDATION_FAILED` (before lookup), `401`, `404 GARMENT_NOT_FOUND`.

---

## 7. Stylist Chat

Backed by the `StylistReplyGenerator` outbound port (`WardrobeAwareStylistReplyGenerator` — deterministic local responder grounded in wardrobe size, wear history, weather, and matched outfits; no external LLM dependency).

- **Weather gating rule:** Just like `GET /api/v1/home` and outfit scoring, `StylistChatService` passes `temperatureCelsius` and `weatherCondition` to the reply generator **only** when `weatherAwareSuggestions == true && "CURRENT".equals(weatherStatus)`; otherwise both are `null`.

### `GET /api/v1/chat`

Returns the persisted chat session for the caller.

- **Response (`200 ChatSessionResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `greeting` | `string` | No | Personalized greeting reflecting empty vs populated closet count. |
| `suggestions` | `string[]` | No | Default quick-prompt chips (`"What should I wear today?"`, `"Smart casual outfit for work"`, `"What fits rainy weather?"`, `"Style something I haven't worn recently"`). |
| `messages` | `ChatMessageResponse[]` | No | Persisted messages in chronological order (`created_at ASC, id ASC`). |

- **Status codes:** `200`, `401`.

### `POST /api/v1/chat/messages`

Persists the user's message, ranks up to 3 matching outfits for the prompt (matching keywords like `work`/`office`/`meeting`, `formal`/`wedding`/`dinner`/`date`, `gym`/`sport`/`workout`/`active`, `rain`/`storm`), generates and persists the assistant reply.

- **Request body (`SendChatMessageRequest`):**

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `text` | `string` | Yes | Non-blank (trimmed). |

- **Response (`201 SendChatMessageResponse`):**

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| `userMessage` | `ChatMessageResponse` | No | Persisted `USER` message. |
| `assistantMessage` | `ChatMessageResponse` | No | Persisted `ASSISTANT` message. |
| `suggestedOutfits` | `OutfitResponse[]` | No | Up to 3 matched outfits. |

- **Status codes:** `201`, `400 VALIDATION_FAILED` (`text` `REQUIRED`), `401`.

### `POST /api/v1/chat/reset`

Deletes all persisted chat messages for the caller and returns a fresh session payload. No request body.

- **Status codes:** `200 ChatSessionResponse`, `401`.

---

## 8. Quick `curl` Examples

```bash
export TOKEN="<accessToken>"
export BASE="http://localhost:8080/api/v1"

# Home feed
curl -sS -H "Authorization: Bearer $TOKEN" "$BASE/home"

# Create custom outfit and log it as worn today
curl -sS -X POST "$BASE/outfits" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"title":"Client Lunch","contextLabel":"Work","garmentIds":["<topId>","<pantsId>"],"wearToday":true}'

# Shuffle the TOP slot
curl -sS -X POST "$BASE/outfits/<outfitId>/shuffle" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"role":"TOP"}'

# Record & clear feedback
curl -sS -X POST "$BASE/outfits/<outfitId>/feedback" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"sentiment":"LIKE"}'
curl -sS -X DELETE -H "Authorization: Bearer $TOKEN" "$BASE/outfits/<outfitId>/feedback"

# Try-on preview (default preset)
curl -sS -X POST "$BASE/outfits/<outfitId>/try-on" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{}'

# Log a wear event
curl -sS -X POST "$BASE/wear-events" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"outfitTitle":"Office Classic","garmentIds":["<topId>","<pantsId>"],"wornOn":"2026-12-28"}'

# Send stylist chat message & reset
curl -sS -X POST "$BASE/chat/messages" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"text":"Smart casual outfit for work"}'
curl -sS -X POST -H "Authorization: Bearer $TOKEN" "$BASE/chat/reset"
```

---

## 9. Frontend Integration Notes

- **Live wear counts:** `GET /api/v1/wardrobe/garments/{garmentId}` intentionally keeps `recordedUse: UNAVAILABLE`; read live wear counts and streaks from `GET /api/v1/wear-events`, `GET /api/v1/profile`, or `GET /api/v1/insights`.
- **Outfit photos:** `OutfitPieceResponse` returns `hasPhoto` (no inline bytes). Fetch authenticated images via `GET /api/v1/wardrobe/garments/{itemId}/photo`.
- **Stable bookmarks & likes:** Store/reuse the `id` returned by `/home`, `/outfits`, or `/shuffle` directly; generated outfit IDs are deterministic for the same garment set.
- **No `PUT`:** All updates use `PATCH` (wear events) or `POST` (feedback upsert, save, shuffle, try-on).
- **204 responses:** `DELETE` endpoints return empty bodies (`204 No Content`) — do not attempt JSON parsing on 204 responses.

---

## 10. Internal Note: Published `com.capsuleai.outfitadviceanduse.api` Contracts

Framework-free published language (JDK types + records only) consumed by downstream modules such as `wardrobeintelligence`:

- **`OutfitEvaluationPolicy`** (wired via `OutfitEvaluationPolicyService`):
  - `OutfitEvaluationReport evaluate(List<EvaluationGarment> garments, EvaluationContext context)`
  - `static String canonicalOutfitKey(Collection<UUID> garmentIds)`
  - `static UUID deterministicOutfitId(Collection<UUID> garmentIds)`
- **`ReportedUseSummaryQuery`** (wired via `ReportedUseSummaryQueryService`):
  - `ReportedUseSummary findSummary(UUID accountId)` — returns `(totalOutfitsWorn, dayStreak, wearCountsByGarmentId, lastWornDateByGarmentId)`.
- Value records: `EvaluationGarment`, `EvaluationContext`, `EvaluatedOutfit`, `OutfitEvaluationReport`, `ReportedUseSummary`.
