# CapsuleAI Backend API Documentation

This directory holds the maintained HTTP contract and module-by-module integration guides for the CapsuleAI Spring Boot backend (`/api/v1/**`, OpenAPI **`0.19.0`** — **62 paths**, **122 schemas**).

## Documentation Index

| Document | Scope |
| :--- | :--- |
| [openapi.yaml](./openapi.yaml) | Authoritative OpenAPI 3.1.0 specification (62 paths, 122 schemas), enforced by `IdentityOpenApiContractIT`. |
| [identity-and-personal-context.md](./identity-and-personal-context.md) | `GET /api/v1/auth/me`, app preferences (`GET`/`PATCH`), and offline global + Vietnamese city search. |
| [wardrobe-enhancements-catalog-ai-bulk.md](./wardrobe-enhancements-catalog-ai-bulk.md) | Enriched wardrobe browse/filters/sort, photo replacement, internal garment catalog, AI photo drafts, and bulk import queue/review/batch acceptance. |
| [outfit-advice-wear-profile-chat.md](./outfit-advice-wear-profile-chat.md) | Home feed, outfits CRUD/shuffle/feedback/save/try-on, wear events & snapshots, profile summary, wear-today shortcut, and stylist chat. |
| [wardrobe-intelligence.md](./wardrobe-intelligence.md) | Live insights overview, capsule coverage, rotation balance, rewear savings, style balance, versatility, most-paired pieces, Wardrobe DNA, gaps, wishlist, and mark-owned actions. |

## Cross-Cutting Conventions

- **Base path**: All endpoints live under `/api/v1` (e.g., `http://localhost:8080/api/v1/...`).
- **Allowed HTTP methods**: `GET`, `POST`, `PATCH`, and `DELETE` only — **`PUT` is never used**.
- **Authentication & sessions**:
  - Public endpoints: `POST /api/v1/auth/registrations`, `POST /api/v1/auth/login`, `POST /api/v1/auth/refresh`, and `POST /api/v1/auth/password-reset/{request,check,complete}`.
  - Every other `/api/v1/**` endpoint is protected by default (`Authorization: Bearer <accessToken>`).
  - Access tokens are HS256 JWTs (max 15-minute TTL) backed by a PostgreSQL session (max 30-day lifetime).
  - Refresh tokens are opaque, single-use, and rotated via `POST /api/v1/auth/refresh`. Reusing a consumed refresh token revokes the entire session.
  - All data access is strictly scoped to the authenticated account (`404` or empty result across accounts). The one exception is an outfit its owner has shared, which other accounts can read as a snapshot.
- **Idempotency (`Idempotency-Key`)**:
  - Required as a UUID header on `POST /api/v1/wardrobe/garments`, `POST /api/v1/wardrobe/photo-uploads`, and `POST /api/v1/wardrobe/bulk-imports`.
  - Repeating the same key with the same payload returns the original accepted resource; reusing a key with different values returns `422 IDEMPOTENCY_KEY_REUSED`.
- **Explicit confirmation & optimistic locking**:
  - Destructive or state-committing wardrobe mutations require `confirmed: true` (e.g., garment creation/edit/removal, photo attachment/replacement, bulk item/batch acceptance, bulk stop).
  - Optimistic concurrency uses opaque `revision` / `expectedRevision` tokens (`null` before the first save on personal-context resources). A stale revision returns `409 REVISION_CONFLICT` without mutating state.
  - Presence-aware `PATCH` endpoints (garment edit, personal-context preferences, optional context, app preferences, location): omitted fields keep their value, explicit JSON `null` clears nullable fields.
- **Validation & error format (RFC 9457)**:
  - Errors return `application/problem+json` with `{ type, title, status, detail, instance, code, fieldErrors?: [{ field, code }] }`.
  - Required request fields are validated **before** any 404 or database lookup (`400 VALIDATION_FAILED` with `fieldErrors[].code = "REQUIRED"`).
  - Common error codes: `VALIDATION_FAILED` (`400`), `MALFORMED_REQUEST` (`400`), `AUTHENTICATION_REQUIRED` (`401`), `INVALID_CREDENTIALS` (`401`), `GARMENT_NOT_FOUND` / `PHOTO_UPLOAD_NOT_FOUND` / `BULK_IMPORT_NOT_FOUND` / `CATALOG_ITEM_NOT_FOUND` / `AI_DRAFT_NOT_FOUND` / `OUTFIT_NOT_FOUND` / `WEAR_EVENT_NOT_FOUND` / `GAP_NOT_FOUND` (`404`), `REVISION_CONFLICT` / `EMAIL_CONFLICT` / `PHOTO_UPLOAD_NOT_USABLE` / `GARMENT_ALREADY_HAS_PHOTO` / `BULK_IMPORT_ITEM_NOT_READY` (`409`), `GARMENT_NO_LONGER_CURRENT` (`410`), `IDEMPOTENCY_KEY_REUSED` / `PHOTO_TOO_SMALL` (`422`), `RATE_LIMITED` (`429`), `TEMPORARILY_UNAVAILABLE` (`503`).
- **Controlled vocabularies**:
  - Exact `SCREAMING_SNAKE_CASE` enum codes are enforced across garment properties and personal-context enums (no case folding or fuzzy fallback).
  - Some read filters accept frontend convenience aliases (e.g., `ALL`, `BOTTOMS` → `PANTS` + `SKIRTS` on catalog and `most-paired`; `OUTER` → `OUTERWEAR` on `most-paired`).

## Frontend (`missing-api.md`) → Backend (`/api/v1/...`) Endpoint Mapping

| Area | Frontend / Gap Reference | Backend Endpoint | Notes |
| :--- | :--- | :--- | :--- |
| **Account Profile** | *(New for Auth/Profile)* | `GET /api/v1/auth/me` | Returns `accountId`, `email`, `displayName`, derived `handle`, `createdAt`. |
| **App Preferences** | `GET`/`PATCH /api/settings` (app fields) | `GET`/`PATCH /api/v1/personal-context/app-preferences` | `temperatureUnit`, `weatherAwareSuggestions`, `morningReminder`, `morningReminderTime`, `clothingSize`, `fitPreference`, `revision`. |
| **Location Search** | City string geocoding | `GET /api/v1/personal-context/locations/search?q=&limit=` | Offline curated global + Vietnamese city index; diacritic/case-insensitive. |
| **Wardrobe Browse & Filters** | `GET /api/closet`, `GET /api/outfits/wardrobe` | `GET /api/v1/wardrobe/garments` | Extended filters (`subtype`, `material`, `pattern`, `style`, `fit`, `neckline`, `sleeveLength`, `length`, `silhouette`), `sort` (`NEWEST`, `OLDEST`, `BRAND_ASC`), 18-field summary incl. `hasPhoto`, `displayName`, `revision` (no `image` field). |
| **Photo Replacement** | Replace existing garment photo | `POST /api/v1/wardrobe/garments/{garmentId}/photo-replacement` | Replaces photo (or attaches if absent), bumps revision, discards old upload. `photo-attachment` remains `409 GARMENT_ALREADY_HAS_PHOTO`. |
| **Internal Catalog** | `GET /api/catalog`, `GET /api/catalog/:id` | `GET /api/v1/wardrobe/catalog`, `GET /api/v1/wardrobe/catalog/{catalogItemId}` | 30 seeded essentials across all 8 categories; supports `ALL` and `BOTTOMS` aliases. |
| **AI Photo Drafts** | `POST /api/ai/process-photo`, `GET /api/ai/draft` | `POST /api/v1/wardrobe/ai-drafts`, `GET /api/v1/wardrobe/ai-drafts/latest`, `GET /api/v1/wardrobe/ai-drafts/{draftId}` | Pixel-based analyzer over staged `READY` uploads; never creates garment ownership. |
| **Bulk Import Queue** | `GET /api/bulk-import/queue` | `GET /api/v1/wardrobe/bulk-imports/{batchId}/queue` | Live queue progress counts, ETA, and per-item processing rows. |
| **Bulk Import AI Review** | `GET /api/bulk-import/review`, `PATCH /api/bulk-import/review/:id` | `GET /api/v1/wardrobe/bulk-imports/{batchId}/review`, `POST .../items/{itemId}/analyze`, `PATCH .../items/{itemId}/review` | Auto-analyzes `REVIEWABLE`+`READY` items lacking drafts; supports draft edits before confirmation. |
| **Bulk Batch Commit** | `POST /api/closet/bulk` | `POST /api/v1/wardrobe/bulk-imports/{batchId}/acceptance` | Atomic multi-item acceptance with rollback on any conflict. |
| **Home Feed** | `GET /api/home` | `GET /api/v1/home` | Weather summary (gated on `weatherAwareSuggestions && weatherStatus == "CURRENT"`), suggested outfits, `isClosetEmpty`. |
| **Outfits** | `POST /api/outfits`, `GET /api/outfits/:id`, `GET /api/items/:id/outfits` | `GET`/`POST /api/v1/outfits`, `GET`/`DELETE /api/v1/outfits/{outfitId}`, `GET /api/v1/outfits/by-garment/{garmentId}` | Deterministic outfit IDs/keys; `wearToday: true` logs a wear event in the same tx. |
| **Community Feed** | Home feed of other users' outfits | `GET /api/v1/community/outfits`, `POST`/`DELETE /api/v1/outfits/{outfitId}/share` | Cursor-paged; outfits are private until shared; `postType` is `COMMUNITY`. |
| **Outfit Actions** | Shuffle, like/dislike, save, try-on | `POST /api/v1/outfits/{outfitId}/shuffle`, `POST`/`DELETE .../feedback`, `POST`/`DELETE .../save`, `POST .../try-on` | `DELETE` handlers return `204` with empty body; `try-on` accepts optional `modelPreset`. |
| **Wear Events** | Wear logging & history | `GET`/`POST /api/v1/wear-events`, `PATCH`/`DELETE /api/v1/wear-events/{wearEventId}` | Immutable garment snapshots survive garment removal; computes counts & day streak. |
| **Profile & Wear Today** | `GET /api/profile`, `POST /api/profile/wear-today` | `GET /api/v1/profile`, `POST /api/v1/profile/wear-today` | Aggregates identity, location, garment count, wear totals, streak, styles, and history. |
| **Stylist Chat** | `GET /api/chat`, `POST /api/chat/messages`, `POST /api/chat/reset` | `GET /api/v1/chat`, `POST /api/v1/chat/messages`, `POST /api/v1/chat/reset` | Wardrobe- and weather-aware chat replies with suggested outfits. |
| **Wardrobe Insights** | `GET /api/insights` | `GET /api/v1/insights` | Coverage, DNA, most-paired/unworn previews, gaps, about rows, and 4 dashboard widgets. |
| **Capsule Rotation** | `GET /api/insights/capsule` | `GET /api/v1/insights/capsule` | Slot coverage bars, missing count, and unworn rotation items. |
| **Most Paired** | `GET /api/insights/most-paired` | `GET /api/v1/insights/most-paired?category=` | Accepts all 8 categories plus `ALL`, `BOTTOMS`, `OUTER`. |
| **Wardrobe DNA** | `GET /api/insights/wardrobe-dna` | `GET /api/v1/insights/wardrobe-dna` | Neutral %, archetype, 34-color hex swatches, traits, fabrics, and seasons. |
| **Gaps & Wishlist** | `GET /api/insights/gaps/:id`, `POST .../own`, `POST /api/insights/wishlist/:id` | `GET /api/v1/insights/gaps/{gapId}`, `POST /api/v1/insights/gaps/{gapId}/own`, `POST /api/v1/insights/wishlist/{gapId}` | Live incremental outfit delta via `OutfitEvaluationPolicy`; persistent wishlist toggle & idempotent mark-owned. |

### Deliberate Product & Spec Decisions

- **Locked Wardrobe vocabularies**: Existing `wardrobe.domain` enums remain unchanged (`ApprovedGarmentVocabularyTest` enforces this). Map FE display labels (such as `'Tanks & Camils'` → `TANKS_AND_CAMIS`, `'Cream'` → `IVORY`/`BEIGE`, `'Smart casual'` → `BUSINESS_CASUAL` for garments or `SMART_CASUAL` for profile styles) in the frontend adapter layer.
- **`$.recordedUse` on garment detail**: `GET /api/v1/wardrobe/garments/{garmentId}` keeps `recordedUse: { availability: "UNAVAILABLE" }` per Sprint 2/4 contract (`GarmentDetailApiIT`). Live wear counts and streaks are served by `GET /api/v1/wear-events`, `GET /api/v1/profile`, and `GET /api/v1/insights`.
- **Authenticated binary photo streaming**: `GET /api/v1/wardrobe/garments/{garmentId}/photo` streams raw bytes (`image/jpeg` / `image/png`) with `Cache-Control: no-store, private` and `X-Content-Type-Options: nosniff`. Frontend `<Image>` / `expo-image` requests must attach `Authorization: Bearer <token>`.
- **Camera roll selection**: Stays native on iOS; the backend does not expose a mock device photo-library endpoint (`GET /api/bulk-import/photos`).

## 10-Step Connected User Journey (`ConnectedJourneyE2EIT`)

The end-to-end integration test (`backend/src/test/java/com/capsuleai/wardrobeintelligence/adapter/in/web/ConnectedJourneyE2EIT.java`) exercises the full backend flow in order against PostgreSQL migrated through **V19**:

1. **Auth & Identity**: Register → Login → `GET /api/v1/auth/me`.
2. **Personal Context**: `GET`/`PATCH /api/v1/personal-context/preferences` → `GET`/`PATCH /api/v1/personal-context/app-preferences` → `GET /api/v1/personal-context/locations/search?q=Ho%20Chi%20Minh`.
3. **Catalog**: `GET /api/v1/wardrobe/catalog?category=TOPS` → `GET /api/v1/wardrobe/catalog/{catalogItemId}`.
4. **AI Photo Draft**: `POST /api/v1/wardrobe/photo-uploads` → `POST /api/v1/wardrobe/ai-drafts` → `GET /api/v1/wardrobe/ai-drafts/latest`.
5. **Wardrobe Garments**: Create garments (`POST /api/v1/wardrobe/garments`) → enriched `GET /api/v1/wardrobe/garments?sort=BRAND_ASC` → `POST /api/v1/wardrobe/garments/{garmentId}/photo-replacement`.
6. **Bulk Import**: Start batch (`POST /api/v1/wardrobe/bulk-imports`) → upload & link photo → `GET .../queue` → `GET .../review` → `PATCH .../items/{itemId}/review` → `POST .../acceptance`.
7. **Home & Outfits**: `GET /api/v1/home` → `GET /api/v1/outfits/{outfitId}` → `POST .../shuffle` → `POST .../feedback` → `POST .../save` → `POST .../try-on` → `POST /api/v1/outfits` (`wearToday: true`) → `GET /api/v1/outfits/by-garment/{garmentId}`.
8. **Wear & Profile**: `GET /api/v1/wear-events` → `GET /api/v1/profile` → `POST /api/v1/profile/wear-today`.
9. **Stylist Chat**: `GET /api/v1/chat` → `POST /api/v1/chat/messages` → `POST /api/v1/chat/reset`.
10. **Wardrobe Intelligence**: `GET /api/v1/insights` → `GET /api/v1/insights/capsule` → `GET /api/v1/insights/most-paired?category=Tops` → `GET /api/v1/insights/wardrobe-dna` → `GET /api/v1/insights/gaps/gap-navy-blazer` → `POST /api/v1/insights/wishlist/gap-navy-blazer` → `POST /api/v1/insights/gaps/gap-navy-blazer/own`.

## Swagger / Local OpenAPI Verification

Load [openapi.yaml](./openapi.yaml) directly in Swagger Editor, Stoplight, or Scalar against `http://localhost:8080`. CORS must allow the viewer's origin (see `backend/README.md`).

To verify exact parity between `openapi.yaml` and the running Spring MVC handlers, security filter chain, Java request/response records, and required-field enforcement:

```bash
cd backend
./mvnw test-compile failsafe:integration-test failsafe:verify -Dit.test=IdentityOpenApiContractIT
```
