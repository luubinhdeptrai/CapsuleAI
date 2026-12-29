# Wardrobe API: Enhancements, Catalog, AI Photo Drafts & Bulk Import Review

This document describes the newly added and updated endpoints in the `wardrobe` module (`com.capsuleai.wardrobe`), covering:

- Enriched wardrobe browsing, filtering, sorting, and cursor pagination (`GET /api/v1/wardrobe/garments`)
- Garment photo replacement (`POST /api/v1/wardrobe/garments/{garmentId}/photo-replacement`)
- Internal curated garment catalog (`GET /api/v1/wardrobe/catalog`, `GET /api/v1/wardrobe/catalog/{catalogItemId}`)
- AI photo analysis and draft management (`POST /api/v1/wardrobe/ai-drafts`, `GET /api/v1/wardrobe/ai-drafts/latest`, `GET /api/v1/wardrobe/ai-drafts/{draftId}`)
- Bulk import processing queue, AI review, draft editing, and atomic batch acceptance (`/api/v1/wardrobe/bulk-imports/{batchId}/...`)

All existing endpoints (garment CRUD, `photo-attachment`, binary `GET /photo`, staged `photo-uploads`, single-item bulk import start/link/accept/cancel/stop) remain intact and compatible.

---

## Authentication & Common Conventions

- **Authentication**: Every endpoint documented here is **protected by default** (`Authorization: Bearer <accessToken>`). Missing, malformed, expired, or revoked tokens return `401` with `WWW-Authenticate: Bearer` and `code: "AUTHENTICATION_REQUIRED"`.
- **Owner Isolation**: The owner is always resolved from the authenticated principal. Another account's garment, photo upload, AI draft, or bulk import returns `404` identically to an unknown or malformed UUID (preventing resource enumeration).
- **HTTP Methods**: Only `GET`, `POST`, `PATCH`, and `DELETE` are used (`PUT` is never used).
- **Error Format**: All error responses use RFC 9457 `application/problem+json` with a stable `code` property and, for validation failures, a `fieldErrors` array of `{ "field": "<name>", "code": "<code>" }`.
- **Validation Order**: Required request body fields are validated **before** any database lookup or `404` check, returning `400 VALIDATION_FAILED`.
- **Controlled Vocabularies**: All garment property codes use `SCREAMING_SNAKE_CASE` matching the locked Wardrobe enums (`GarmentCategory`, `GarmentSubtype`, `GarmentColor`, `GarmentMaterial`, `GarmentPattern`, `GarmentStyle`, `GarmentFit`, `GarmentNeckline`, `GarmentSleeveLength`, `GarmentLength`, `GarmentSilhouette`).

---

## 1. Enriched Wardrobe Browse

### `GET /api/v1/wardrobe/garments`

Returns one page of the authenticated user's **current** (non-removed) garments with optional text search, multi-facet filtering, and sorting.

#### Query Parameters

| Name | Type | Required | Default | Constraints / Notes |
|---|---|---|---|---|
| `q` | `string` | No | — | Literal text phrase (NFC-normalized, outer whitespace stripped, max 100 Unicode code points, no ISO control chars). Matches English labels, codes, Vietnamese aliases, and brand substring. |
| `category` | `string[]` (repeated) | No | `[]` | Exact `GarmentCategory` codes (`TOPS`, `DRESSES_JUMPSUITS`, `PANTS`, `SKIRTS`, `OUTERWEAR`, `SHOES`, `BAGS`, `HEADWEAR`). Max 50 values. |
| `color` | `string[]` (repeated) | No | `[]` | Exact `GarmentColor` codes (34 values). Max 50 values. |
| `subtype` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentSubtype` codes (84 values). Max 50 values. |
| `material` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentMaterial` codes (28 values). Matches garments containing any supplied material. Max 50 values. |
| `pattern` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentPattern` codes (24 values). Max 50 values. |
| `style` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentStyle` codes (17 values). Matches garments containing any supplied style. Max 50 values. |
| `fit` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentFit` codes (`SLIM`, `REGULAR`, `LOOSE`, `OVERSIZED`). Max 50 values. |
| `neckline` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentNeckline` codes (23 values). Max 50 values. |
| `sleeveLength` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentSleeveLength` codes (5 values). Max 50 values. |
| `length` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentLength` codes (`CROPPED`, `WAIST`, `HIP`, `KNEE`, `SHORT`, `LONG`). Max 50 values. |
| `silhouette` | `string[]` (repeated) | No | `[]` | **New.** Exact `GarmentSilhouette` codes (7 values). Max 50 values. |
| `sort` | `string` | No | `NEWEST` | **New.** Case-insensitive: `NEWEST`, `OLDEST`, or `BRAND_ASC` (case-insensitive brand ascending, `NULLS LAST`, tie-broken by `created_at DESC, id DESC`). |
| `limit` | `integer` | No | `20` | `1..100`. |
| `cursor` | `string` | No | — | Opaque pagination cursor returned in `nextCursor`. Max length 200. |

#### Cursor Compatibility (`v1` / `v2` vs `v3`)

- When **none** of the new filter parameters are supplied and `sort` is omitted or `NEWEST` (and the cursor is not `v3`), the endpoint uses the original keyset path:
  - `v1` cursor (`v1|<createdAt>|<garmentId>`) for unrestricted browsing.
  - `v2` cursor (`v2|<createdAt>|<garmentId>|<m2-fingerprint>`) for `q` / `category` / `color` filtering.
- When **any** new filter parameter (`subtype`, `material`, `pattern`, `style`, `fit`, `neckline`, `sleeveLength`, `length`, `silhouette`) is supplied or `sort` is `OLDEST` / `BRAND_ASC`, the endpoint uses the extended path with a `v3` cursor (`v3|<offset>|<m3-fingerprint>`).
- Passing a cursor issued for different conditions (or mixing `v1`/`v2` with `v3`) returns `400 VALIDATION_FAILED` with `{ "field": "cursor", "code": "CONDITIONS_CHANGED" }`. Clients should treat `nextCursor` as opaque and restart from page 1 whenever filters or sort change.

#### Response `200 OK` — `WardrobeResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `garments` | `GarmentSummaryResponse[]` | No | Current page of garments (`[]` when empty or no match). |
| `nextCursor` | `string` | Yes | Opaque cursor for the next page; `null` on the last page. |
| `resultState` | `string` | No | `HAS_RESULTS`, `EMPTY_WARDROBE`, `NO_MATCH`, or `END_OF_RESULTS`. |
| `conditions` | `WardrobeConditionsResponse` | No | Active normalized base conditions: `{ q, categories, colors }` (kept unchanged for backward compatibility). |

#### `GarmentSummaryResponse` (all 18 fields always serialized)

| Field | Type | Nullable | Description |
|---|---|---|---|
| `id` | `UUID` | No | Garment identifier. |
| `category` | `string` | No | `GarmentCategory` code. |
| `subtype` | `string` | Yes | `GarmentSubtype` code. |
| `color` | `string` | No | `GarmentColor` code. |
| `brand` | `string` | Yes | Free-text brand as accepted. |
| `recommendationEligibility` | `string` | No | Always `"NOT_EVALUATED"`. |
| `createdAt` | `string` (ISO-8601) | No | Creation timestamp in UTC. |
| `hasPhoto` | `boolean` | No | **New.** `true` if a private photo is currently attached. |
| `displayName` | `string` | No | **New.** Human-readable label derived from color + subtype (or category) + optional ` · <brand>` (never blank). |
| `materials` | `string[]` | No | **New.** `GarmentMaterial` codes (`[]` if none). |
| `pattern` | `string` | Yes | **New.** `GarmentPattern` code. |
| `styles` | `string[]` | No | **New.** `GarmentStyle` codes (`[]` if none). |
| `fit` | `string` | Yes | **New.** `GarmentFit` code (only on `TOPS`). |
| `neckline` | `string` | Yes | **New.** `GarmentNeckline` code (only on `TOPS`). |
| `sleeveLength` | `string` | Yes | **New.** `GarmentSleeveLength` code (only on `TOPS`). |
| `length` | `string` | Yes | **New.** `GarmentLength` code (only on `TOPS` or `PANTS`). |
| `silhouette` | `string` | Yes | **New.** `GarmentSilhouette` code (only on `PANTS`). |
| `revision` | `string` | No | **New.** Opaque optimistic-locking revision token (e.g. `"1"`). |

> **Why `image` is absent and `hasPhoto` is returned**: Garment photos are private media objects served behind an authenticated owner check rather than public URLs. `GarmentSummaryResponse` intentionally has **no** field named `image`; clients check `hasPhoto` and fetch image bytes from `GET /api/v1/wardrobe/garments/{garmentId}/photo` with `Authorization: Bearer <token>`, or render a category/color placeholder when `hasPhoto` is `false`.

#### Example Request & Response

```bash
curl -sS "http://localhost:8080/api/v1/wardrobe/garments?material=COTTON&fit=REGULAR&sort=BRAND_ASC&limit=10" \
  -H "Authorization: Bearer $ACCESS_TOKEN"
```

```json
{
  "garments": [
    {
      "id": "b6d9f1f4-8e2a-4c3f-9d12-1a2b3c4d5e6f",
      "category": "TOPS",
      "subtype": "T_SHIRTS",
      "color": "WHITE",
      "brand": "Uniqlo",
      "recommendationEligibility": "NOT_EVALUATED",
      "createdAt": "2026-12-29T05:00:00Z",
      "hasPhoto": true,
      "displayName": "White T-shirts · Uniqlo",
      "materials": ["COTTON"],
      "pattern": "SOLID",
      "styles": ["CASUAL", "MINIMALIST"],
      "fit": "REGULAR",
      "neckline": "ROUND",
      "sleeveLength": "SHORT_SLEEVE",
      "length": "HIP",
      "silhouette": null,
      "revision": "2"
    }
  ],
  "nextCursor": null,
  "resultState": "HAS_RESULTS",
  "conditions": {
    "q": null,
    "categories": [],
    "colors": []
  }
}
```

#### Error Codes

| Status | `code` | When |
|---|---|---|
| `400` | `VALIDATION_FAILED` | Invalid/overlong `q`, unsupported enum code, >50 repeated values in one group, invalid `sort`, invalid/out-of-range `limit`, malformed `cursor`, or `CONDITIONS_CHANGED` cursor. |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/revoked access token. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Database unreachable. |

---

## 2. Garment Photo Replacement

### `POST /api/v1/wardrobe/garments/{garmentId}/photo-replacement`

Replaces an existing garment's attached photo (or attaches one if the garment currently has none) using a previously staged `READY` photo upload.

#### Comparison with `POST /api/v1/wardrobe/garments/{garmentId}/photo-attachment`

| Behavior | `POST .../photo-attachment` | `POST .../photo-replacement` |
|---|---|---|
| Garment has no photo | Attaches photo (`revision + 1`) | Attaches photo (`revision + 1`) |
| Garment already has a different photo | **`409 GARMENT_ALREADY_HAS_PHOTO`** (unchanged) | Replaces photo, transitions old upload `ATTACHED → DISCARDED` for background storage purge (`revision + 1`) |
| Replay with the same already-attached `photoUploadId` | `200` idempotent (no revision bump) | `200` idempotent (no revision bump) |

#### Request Body — `GarmentPhotoReplacementRequest`

All 3 fields are validated as **required before any `404` or database lookup**.

| Field | Type | Required | Constraints |
|---|---|---|---|
| `photoUploadId` | `string` (UUID) | **Yes** | Canonical UUID of an owned, unexpired `READY` staged photo upload (or the photo already attached to this garment for idempotent replay). |
| `expectedRevision` | `string` | **Yes** | Positive decimal token matching `[1-9][0-9]{0,17}` from the garment's current `revision`. |
| `confirmed` | `boolean` | **Yes** | Must be `true` (`false` returns `NOT_CONFIRMED`). |

#### Response `200 OK` — `GarmentResponse`

Returns the updated garment with all accepted properties, incremented `revision`, `photo: { contentType, width, height }`, `recommendationEligibility: "NOT_EVALUATED"`, and `recordedUse: { availability: "UNAVAILABLE" }`.

#### Example Request

```bash
curl -sS -X POST "http://localhost:8080/api/v1/wardrobe/garments/$GARMENT_ID/photo-replacement" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "photoUploadId": "7f3a1c2d-4e5b-4a6c-8d9e-0f1a2b3c4d5e",
    "expectedRevision": "2",
    "confirmed": true
  }'
```

#### Error Codes

| Status | `code` | When |
|---|---|---|
| `400` | `VALIDATION_FAILED` | Missing (`REQUIRED`), malformed (`INVALID_FORMAT`), or `confirmed: false` (`NOT_CONFIRMED`) on any required field (checked before DB lookup). |
| `400` | `MALFORMED_REQUEST` | Missing or invalid JSON body. |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/revoked access token. |
| `404` | `GARMENT_NOT_FOUND` | Unknown, malformed, or foreign `garmentId`. |
| `404` | `PHOTO_UPLOAD_NOT_FOUND` | Unknown or foreign `photoUploadId`. |
| `409` | `REVISION_CONFLICT` | `expectedRevision` does not match the garment's current revision. |
| `409` | `PHOTO_UPLOAD_NOT_USABLE` | Staged photo is `RECEIVING`, `DISCARDED`, expired, or attached to another garment. |
| `410` | `GARMENT_NO_LONGER_CURRENT` | Garment was removed from the current wardrobe. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Database unreachable. |

---

## 3. Internal Garment Catalog

Read-only reference catalog seeded in `wardrobe.wardrobe_catalog_item` (30 curated capsule essentials spanning all 8 `GarmentCategory` values, respecting category-specific property rules). Catalog items never represent owned garments until explicitly added via `POST /api/v1/wardrobe/garments`.

### `GET /api/v1/wardrobe/catalog`

#### Query Parameters

| Name | Type | Required | Default | Constraints / Notes |
|---|---|---|---|---|
| `q` | `string` | No | — | Case-insensitive substring match across `name`, `full_title`, `category`, `subtype`, `color`, `pattern`, `brand`, `placeholder_label`, `materials`, and `styles`. Blank is ignored. |
| `category` | `string` | No | — | Case-insensitive. Accepts any of the 8 `GarmentCategory` codes (`TOPS`, `DRESSES_JUMPSUITS`, `PANTS`, `SKIRTS`, `OUTERWEAR`, `SHOES`, `BAGS`, `HEADWEAR`), plus group aliases **`ALL`** (no filter) and **`BOTTOMS`** (`PANTS` + `SKIRTS`). |
| `limit` | `integer` | No | `30` | `1..100`. |

#### Response `200 OK` — `CatalogSearchResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `items` | `CatalogItemResponse[]` | No | Matching catalog items ordered by `popularity DESC, name ASC, id ASC`. |
| `totalCount` | `integer` | No | Total number of matching catalog items **before** `limit` truncation. |

#### `CatalogItemResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `id` | `UUID` | No | Deterministic catalog item identifier. |
| `slug` | `string` | No | Unique URL-safe slug (e.g. `"white-crew-cotton-tee"`). |
| `name` | `string` | No | Short display title. |
| `fullTitle` | `string` | No | Descriptive title. |
| `category` | `string` | No | `GarmentCategory` code. |
| `subtype` | `string` | No | `GarmentSubtype` code. |
| `color` | `string` | No | `GarmentColor` code. |
| `materials` | `string[]` | No | `GarmentMaterial` codes. |
| `pattern` | `string` | No | `GarmentPattern` code. |
| `styles` | `string[]` | No | `GarmentStyle` codes. |
| `fit` | `string` | Yes | `GarmentFit` code (`TOPS` only). |
| `neckline` | `string` | Yes | `GarmentNeckline` code (`TOPS` only). |
| `sleeveLength` | `string` | Yes | `GarmentSleeveLength` code (`TOPS` only). |
| `length` | `string` | Yes | `GarmentLength` code (`TOPS` or `PANTS` only). |
| `silhouette` | `string` | Yes | `GarmentSilhouette` code (`PANTS` only). |
| `brand` | `string` | Yes | Suggested brand name. |
| `placeholderLabel` | `string` | No | Short label for placeholder cards without photos. |
| `popularity` | `integer` | No | Sort priority weight (higher appears first). |

### `GET /api/v1/wardrobe/catalog/{catalogItemId}`

Returns a single `CatalogItemResponse` by UUID.

#### Example Request & Response

```bash
curl -sS "http://localhost:8080/api/v1/wardrobe/catalog?category=BOTTOMS&limit=2" \
  -H "Authorization: Bearer $ACCESS_TOKEN"
```

```json
{
  "items": [
    {
      "id": "10000000-0000-4000-8000-000000000011",
      "slug": "blue-straight-jeans",
      "name": "Blue Straight Jeans",
      "fullTitle": "Classic Blue Mid-Rise Denim Jeans",
      "category": "PANTS",
      "subtype": "JEANS",
      "color": "BLUE",
      "materials": ["DENIM", "COTTON"],
      "pattern": "SOLID",
      "styles": ["CASUAL", "CLASSIC"],
      "fit": null,
      "neckline": null,
      "sleeveLength": null,
      "length": "LONG",
      "silhouette": "SLIM",
      "brand": "Levi's",
      "placeholderLabel": "Blue Jeans",
      "popularity": 99
    }
  ],
  "totalCount": 8
}
```

#### Error Codes

| Status | `code` | When |
|---|---|---|
| `400` | `VALIDATION_FAILED` | Unsupported `category` (`UNSUPPORTED_VALUE`), malformed `limit` (`INVALID_FORMAT`), or `limit` outside `1..100` (`OUT_OF_RANGE`). |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/revoked access token. |
| `404` | `CATALOG_ITEM_NOT_FOUND` | Unknown or malformed `catalogItemId`. |

---

## 4. AI Photo Processing & Drafts

Runs the server-side pixel-based garment analyzer (`ImagePixelGarmentPhotoAnalyzer`) against a staged `READY` photo upload (outside any database transaction) and persists an **unconfirmed** draft in `wardrobe.wardrobe_ai_photo_draft`. Drafts never create garment ownership — the user must still explicitly confirm via `POST /api/v1/wardrobe/garments` or bulk import acceptance.

The analyzer estimates:
- Dominant foreground RGB color mapped to the nearest of the 34 approved `GarmentColor` codes (or `COLORFUL` when hue/channel spread is high).
- Pattern from spatial luminance variance and directional edge gradients (`SOLID`, `STRIPED`, `PLAID`, `ABSTRACT`).
- Category/subtype and category-appropriate attributes from image aspect ratio (`SHOES`, `TOPS`, `PANTS`, `DRESSES_JUMPSUITS`).
- `matchConfidence` (`0.000`–`1.000`), flagging drafts below `0.70` as `FLAGGED` with a `flagLabel` (e.g. `"Multiple colors detected"`, `"Low confidence"`). Missing/unreadable bytes produce a `FAILED` draft with `selected: false`.

### `POST /api/v1/wardrobe/ai-drafts`

#### Request Body — `CreateAiDraftRequest`

| Field | Type | Required | Constraints |
|---|---|---|---|
| `photoUploadId` | `string` (UUID) | **Yes** | Validated as **required before any `404` or DB lookup**. Must be an owned, unexpired `READY` staged photo upload. |

#### Response `201 Created` — `AiPhotoDraftResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `id` | `UUID` | No | Draft identifier. |
| `photoUploadId` | `UUID` | No | Source staged photo upload identifier. |
| `bulkImportItemId` | `UUID` | Yes | Associated bulk import item ID; `null` for single-photo drafts. |
| `status` | `string` | No | `READY`, `FLAGGED`, or `FAILED`. |
| `flagLabel` | `string` | Yes | Human-readable reason when `FLAGGED` or `FAILED`; `null` when `READY`. |
| `matchConfidence` | `number` (`NUMERIC(4,3)`) | No | Confidence score between `0.000` and `1.000`. |
| `proposedCategory` | `string` | No | `GarmentCategory` code. |
| `proposedSubtype` | `string` | Yes | `GarmentSubtype` code. |
| `proposedColor` | `string` | No | `GarmentColor` code. |
| `proposedMaterials` | `string[]` | No | `GarmentMaterial` codes (`[]` if none). |
| `proposedPattern` | `string` | Yes | `GarmentPattern` code. |
| `proposedStyles` | `string[]` | No | `GarmentStyle` codes (`[]` if none). |
| `proposedFit` | `string` | Yes | `GarmentFit` code (`TOPS` only). |
| `proposedNeckline` | `string` | Yes | `GarmentNeckline` code (`TOPS` only). |
| `proposedSleeveLength` | `string` | Yes | `GarmentSleeveLength` code (`TOPS` only). |
| `proposedLength` | `string` | Yes | `GarmentLength` code (`TOPS` or `PANTS` only). |
| `proposedSilhouette` | `string` | Yes | `GarmentSilhouette` code (`PANTS` only). |
| `detectedTags` | `string[]` | No | Humanized display chips derived from proposed attributes. |
| `materialSummary` | `string` | No | Short summary string (e.g. `"Likely Cotton · Solid"`). |
| `selected` | `boolean` | No | Defaults to `true` for `READY`/`FLAGGED`, `false` for `FAILED`. |
| `createdAt` | `string` (ISO-8601) | No | Creation timestamp in UTC. |
| `updatedAt` | `string` (ISO-8601) | No | Last update timestamp in UTC. |

### `GET /api/v1/wardrobe/ai-drafts/latest`

Returns the most recently created `AiPhotoDraftResponse` owned by the authenticated user (`200 OK`), or `404 AI_DRAFT_NOT_FOUND` if none exist.

### `GET /api/v1/wardrobe/ai-drafts/{draftId}`

Returns one owned `AiPhotoDraftResponse` (`200 OK`), or `404 AI_DRAFT_NOT_FOUND` for unknown, malformed, or foreign `draftId`.

#### Example Request & Response

```bash
curl -sS -X POST "http://localhost:8080/api/v1/wardrobe/ai-drafts" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{ "photoUploadId": "7f3a1c2d-4e5b-4a6c-8d9e-0f1a2b3c4d5e" }'
```

```json
{
  "id": "3c9e1a4b-2d5f-4e8a-9b1c-6d7e8f9a0b1c",
  "photoUploadId": "7f3a1c2d-4e5b-4a6c-8d9e-0f1a2b3c4d5e",
  "bulkImportItemId": null,
  "status": "READY",
  "flagLabel": null,
  "matchConfidence": 0.860,
  "proposedCategory": "TOPS",
  "proposedSubtype": "T_SHIRTS",
  "proposedColor": "NAVY",
  "proposedMaterials": ["COTTON"],
  "proposedPattern": "SOLID",
  "proposedStyles": ["CASUAL", "MINIMALIST"],
  "proposedFit": "REGULAR",
  "proposedNeckline": "ROUND",
  "proposedSleeveLength": "SHORT_SLEEVE",
  "proposedLength": "HIP",
  "proposedSilhouette": null,
  "detectedTags": ["Navy", "T-shirts", "Solid", "Casual"],
  "materialSummary": "Likely Cotton · Solid",
  "selected": true,
  "createdAt": "2026-12-29T05:10:00Z",
  "updatedAt": "2026-12-29T05:10:00Z"
}
```

#### Error Codes

| Status | `code` | When |
|---|---|---|
| `400` | `VALIDATION_FAILED` | Missing (`REQUIRED`) or malformed (`INVALID_FORMAT`) `photoUploadId` (checked before DB lookup). |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/revoked access token. |
| `404` | `PHOTO_UPLOAD_NOT_FOUND` | Unknown or foreign `photoUploadId` on `POST`. |
| `404` | `AI_DRAFT_NOT_FOUND` | No draft for owner on `/latest`, or unknown/malformed/foreign `draftId`. |
| `409` | `PHOTO_UPLOAD_NOT_USABLE` | Photo upload is not `READY` or has expired. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Storage or database unreachable. |

---

## 5. Bulk Import Queue, AI Review & Batch Acceptance

Extends the existing `/api/v1/wardrobe/bulk-imports` workflow (`POST /bulk-imports`, `GET /bulk-imports`, `GET /{batchId}`, `POST /{batchId}/items/{itemId}/photo`, `POST /{batchId}/items/{itemId}/acceptance`, `POST /{batchId}/items/{itemId}/cancellation`, `POST /{batchId}/stop`).

### `GET /api/v1/wardrobe/bulk-imports/{batchId}/queue`

Returns live queue progress and per-item processing states for a batch.

#### Response `200 OK` — `BulkImportQueueResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `batchId` | `UUID` | No | Batch identifier. |
| `totalCount` | `integer` | No | Total items in the batch. |
| `processedCount` | `integer` | No | `taggedCount` + failed items. |
| `taggedCount` | `integer` | No | Items accepted or with a `READY`/`FLAGGED` draft. |
| `queuedCount` | `integer` | No | Items awaiting photo or awaiting analysis. |
| `estimatedSecondsLeft` | `integer` | No | Estimated remaining time (`queuedCount * 2`). |
| `rows` | `BulkImportQueueRowResponse[]` | No | Per-item queue rows ordered by `position`. |

#### `BulkImportQueueRowResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `itemId` | `UUID` | No | Bulk import item identifier. |
| `position` | `integer` | No | 1-based queue position. |
| `photoUploadId` | `UUID` | Yes | Linked staged photo ID (`null` if none / already accepted). |
| `itemStatus` | `string` | No | `AWAITING_PHOTO`, `REVIEWABLE`, `ACCEPTED`, or `CANCELED`. |
| `photoState` | `string` | No | `NONE`, `READY`, or `EXPIRED`. |
| `processingState` | `string` | No | `TAGGED`, `QUEUED`, `FAILED`, or `CANCELED`. |
| `detailLabel` | `string` | No | User-facing status label (e.g. `"Saved"`, `"Ready for review"`, `"Waiting for analysis"`, `"Awaiting photo"`, `"Canceled"`). |
| `draftId` | `UUID` | Yes | Latest AI draft ID for this item, if analyzed. |

---

### `GET /api/v1/wardrobe/bulk-imports/{batchId}/review`

Returns the AI review view for all items in the batch. **Automatically analyzes** (outside DB transactions) any `REVIEWABLE` item whose linked photo is `READY` and that does not yet have a draft.

#### Response `200 OK` — `BulkImportReviewResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `batchId` | `UUID` | No | Batch identifier. |
| `items` | `BulkImportReviewItemResponse[]` | No | Items in queue order. |

#### `BulkImportReviewItemResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `itemId` | `UUID` | No | Bulk import item identifier. |
| `position` | `integer` | No | 1-based queue position. |
| `photoUploadId` | `UUID` | Yes | Linked staged photo ID. |
| `itemStatus` | `string` | No | `AWAITING_PHOTO`, `REVIEWABLE`, `ACCEPTED`, or `CANCELED`. |
| `revision` | `string` | No | Current item revision token (send back as `expectedRevision` when accepting). |
| `selected` | `boolean` | No | Whether the item is selected for batch acceptance (`false` when no draft exists). |
| `reviewStatus` | `string` | No | Draft status (`READY`, `FLAGGED`, `FAILED`), `"ACCEPTED"`, or `"PENDING"`. |
| `flagLabel` | `string` | Yes | Draft flag/failure label when applicable. |
| `matchConfidence` | `number` | Yes | Draft match confidence when analyzed. |
| `draft` | `AiPhotoDraftResponse` | Yes | Latest AI draft for this item; `null` if not yet analyzed. |

---

### `POST /api/v1/wardrobe/bulk-imports/{batchId}/items/{itemId}/analyze`

Explicitly analyzes or re-analyzes the linked photo for one `REVIEWABLE` bulk import item and persists a new draft. No request body is required.

- **Response `200 OK`**: `BulkImportReviewItemResponse`
- **Errors**: `404 BULK_IMPORT_NOT_FOUND`, `409 BULK_IMPORT_ITEM_NOT_READY` (item has no linked photo), `404 PHOTO_UPLOAD_NOT_FOUND`, `409 PHOTO_UPLOAD_NOT_USABLE`.

---

### `PATCH /api/v1/wardrobe/bulk-imports/{batchId}/items/{itemId}/review`

Updates draft selection and/or proposed garment attributes for a bulk import item **before** acceptance. Only non-null fields in the JSON body are updated; category-specific applicability is enforced (changing `category` automatically clears incompatible existing category-specific fields, while explicitly submitting an incompatible field returns `400 VALIDATION_FAILED` with `NOT_APPLICABLE`). Vocabulary codes are validated before any `404` or DB lookup.

#### Request Body — `BulkImportReviewUpdateRequest`

All fields are optional (non-null values replace the draft's current values):

| Field | Type | Required | Constraints |
|---|---|---|---|
| `selected` | `boolean` | No | Toggle inclusion for batch review/acceptance. |
| `category` | `string` | No | `GarmentCategory` code. |
| `subtype` | `string` | No | `GarmentSubtype` code belonging to effective `category`. |
| `color` | `string` | No | `GarmentColor` code. |
| `materials` | `string[]` | No | `GarmentMaterial` codes (duplicates deduplicated). |
| `pattern` | `string` | No | `GarmentPattern` code. |
| `styles` | `string[]` | No | `GarmentStyle` codes (duplicates deduplicated). |
| `fit` | `string` | No | `GarmentFit` code (`TOPS` only). |
| `neckline` | `string` | No | `GarmentNeckline` code (`TOPS` only). |
| `sleeveLength` | `string` | No | `GarmentSleeveLength` code (`TOPS` only). |
| `length` | `string` | No | `GarmentLength` code (`TOPS` or `PANTS`, matching category). |
| `silhouette` | `string` | No | `GarmentSilhouette` code (`PANTS` only). |

- **Response `200 OK`**: `BulkImportReviewItemResponse` (with recomputed `detectedTags` and `materialSummary`).
- **Errors**: `400 VALIDATION_FAILED` (`UNSUPPORTED_VALUE`, `NOT_APPLICABLE`), `404 BULK_IMPORT_NOT_FOUND`, `404 AI_DRAFT_NOT_FOUND` (item has not been analyzed yet).

---

### `POST /api/v1/wardrobe/bulk-imports/{batchId}/acceptance`

Accepts **multiple** reviewed bulk import items **atomically** in a single database transaction. If any item fails validation, revision check, or photo usability, the entire batch transaction rolls back and zero garments are created.

All required fields (`confirmed`, `items`, and each item's `itemId`, `expectedRevision`, `category`, `color`, plus full garment profile validation) are checked **before any `404` or DB lookup**. Duplicate `itemId` entries in `items` are rejected with `UNSUPPORTED_VALUE`.

#### Request Body — `BulkImportBatchAcceptanceRequest`

| Field | Type | Required | Constraints |
|---|---|---|---|
| `confirmed` | `boolean` | **Yes** | Must be `true` (`false` returns `NOT_CONFIRMED`). |
| `items` | `BulkImportBatchItemRequest[]` | **Yes** | Must be non-empty (`REQUIRED` if null or `[]`). |

#### `BulkImportBatchItemRequest`

| Field | Type | Required | Constraints |
|---|---|---|---|
| `itemId` | `string` (UUID) | **Yes** | Unique canonical UUID within `items`. |
| `expectedRevision` | `string` | **Yes** | Positive decimal token matching `[1-9][0-9]{0,17}`. |
| `category` | `string` | **Yes** | `GarmentCategory` code. |
| `color` | `string` | **Yes** | `GarmentColor` code. |
| `subtype` | `string` | No | `GarmentSubtype` code matching `category`. |
| `materials` | `string[]` | No | `GarmentMaterial` codes. |
| `pattern` | `string` | No | `GarmentPattern` code. |
| `styles` | `string[]` | No | `GarmentStyle` codes. |
| `fit` | `string` | No | `GarmentFit` code (`TOPS` only). |
| `neckline` | `string` | No | `GarmentNeckline` code (`TOPS` only). |
| `sleeveLength` | `string` | No | `GarmentSleeveLength` code (`TOPS` only). |
| `length` | `string` | No | `GarmentLength` code (`TOPS` or `PANTS`, matching category). |
| `silhouette` | `string` | No | `GarmentSilhouette` code (`PANTS` only). |
| `brand` | `string` | No | Free-text brand (max 100 chars). |
| `price` | `{ amount, currency }` | No | Same rules as single garment creation (both `amount` and ISO-4217 `currency` required together). |

#### Response `200 OK` — `BulkImportBatchAcceptanceResponse`

| Field | Type | Nullable | Description |
|---|---|---|---|
| `batch` | `BulkImportResponse` | No | Updated batch state with counts and per-item outcomes. |
| `acceptedGarments` | `GarmentResponse[]` | No | Accepted garments created/replayed by this call, in request order. |

#### Example Request

```bash
curl -sS -X POST "http://localhost:8080/api/v1/wardrobe/bulk-imports/$BATCH_ID/acceptance" \
  -H "Authorization: Bearer $ACCESS_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "confirmed": true,
    "items": [
      {
        "itemId": "11111111-1111-4111-8111-111111111111",
        "expectedRevision": "2",
        "category": "TOPS",
        "color": "WHITE",
        "materials": ["COTTON"]
      },
      {
        "itemId": "22222222-2222-4222-8222-222222222222",
        "expectedRevision": "2",
        "category": "PANTS",
        "color": "NAVY"
      }
    ]
  }'
```

#### Error Codes

| Status | `code` | When |
|---|---|---|
| `400` | `VALIDATION_FAILED` | Missing/invalid `confirmed`, `items`, or any item's `itemId`/`expectedRevision`/profile fields (checked before DB lookup). Field errors use indexed paths such as `items[0].category`. |
| `401` | `AUTHENTICATION_REQUIRED` | Missing/invalid/revoked access token. |
| `404` | `BULK_IMPORT_NOT_FOUND` | Unknown or foreign `batchId` or `itemId`. |
| `409` | `REVISION_CONFLICT` | Any item's `expectedRevision` is stale (entire batch rolled back). |
| `409` | `BULK_IMPORT_CLOSED` | Batch is stopped/expired, an item was canceled, or an already-accepted item was resubmitted with different values. |
| `409` | `BULK_IMPORT_ITEM_NOT_READY` | An item has no linked photo yet. |
| `409` | `PHOTO_UPLOAD_NOT_USABLE` | A linked photo expired, was canceled, or is no longer `READY`. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Database unreachable. |

---

## Frontend Integration Notes

- **`recordedUse` on garment detail**: `GET /api/v1/wardrobe/garments/{garmentId}` intentionally keeps `recordedUse: { availability: "UNAVAILABLE" }` (verified by `GarmentDetailApiIT`). For live wear counts, history, and streaks, read `/api/v1/wear-events`, `/api/v1/profile`, or `/api/v1/insights`.
- **Binary garment photo streaming**: Fetch garment photos from `GET /api/v1/wardrobe/garments/{garmentId}/photo` with the `Authorization: Bearer <token>` header when `hasPhoto` is `true` (returns raw `image/jpeg` bytes, or `404 GARMENT_PHOTO_UNAVAILABLE`). Do not expect an `image` URL property on `GarmentSummaryResponse` or `GarmentResponse`.
- **Two-step photo & AI flow**: Always upload bytes via `POST /api/v1/wardrobe/photo-uploads` (multipart part name `photo` + `Idempotency-Key` UUID) first, then pass the returned `id` as `photoUploadId` to `POST /api/v1/wardrobe/ai-drafts`, `POST /api/v1/wardrobe/garments`, `photo-attachment`, `photo-replacement`, or `bulk-imports/.../photo`.
- **Optimistic locking**: Always echo the latest `revision` string back as `expectedRevision` on `PATCH /garments/{id}`, `photo-attachment`, `photo-replacement`, `bulk-imports/.../acceptance`, and batch acceptance. On `409 REVISION_CONFLICT`, reload the resource before asking the user to confirm again.

---

## Internal Published API (`com.capsuleai.wardrobe.api`)

For downstream backend modules (`outfitadviceanduse`, `wardrobeintelligence`), Wardrobe publishes a framework-free snapshot query alongside the existing `CurrentWardrobeModelInputs`:

- **`OwnedGarmentSnapshot`** record: `(UUID id, String displayName, String category, String subtype, String color, List<String> materials, String pattern, List<String> styles, String fit, String neckline, String sleeveLength, String length, String silhouette, String brand, BigDecimal priceAmount, String priceCurrency, boolean hasPhoto, Instant createdAt)`
- **`CurrentWardrobeSnapshot`** interface (implemented by `CurrentWardrobeSnapshotService`, wired in `WardrobeConfiguration`):
  - `List<OwnedGarmentSnapshot> findCurrentGarments(UUID accountId)`
  - `Optional<OwnedGarmentSnapshot> findCurrentGarment(UUID accountId, UUID garmentId)`
  - `List<OwnedGarmentSnapshot> findCurrentGarmentsByIds(UUID accountId, Collection<UUID> garmentIds)`
