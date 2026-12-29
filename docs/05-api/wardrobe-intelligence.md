# Wardrobe Intelligence API

API reference for the `wardrobeintelligence` module (`/api/v1/insights/**`), backed by PostgreSQL schema `wardrobe_intelligence` (`V19__create_wardrobe_intelligence.sql`) and live read-only snapshots from `identity.api`, `personalcontext.api`, `wardrobe.api`, and `outfitadviceanduse.api`.

> Related docs: [API Index](./README.md) · [OpenAPI Specification](./openapi.yaml) · [Outfit Advice, Wear, Profile & Chat](./outfit-advice-wear-profile-chat.md)

---

## 1. Overview & Cross-Cutting Rules

- **Base path:** `/api/v1/insights`
- **Allowed HTTP methods:** `GET`, `POST` only (no `PUT`, `PATCH`, or `DELETE`).
- **Authentication:** Every endpoint requires a valid Bearer access token (`Authorization: Bearer <accessToken>`). Missing, invalid, or revoked tokens return `401` RFC 9457 `application/problem+json` with `code: "AUTHENTICATION_REQUIRED"`.
- **Account isolation:** Every query and mutation is strictly scoped to the authenticated account's `accountId`. One user's wardrobe, wear history, wishlist flags, and owned gap markers are never visible to another user.
- **Error format:** Scoped `@RestControllerAdvice` (`WardrobeInsightsApiExceptionHandler`) returns RFC 9457 `application/problem+json` responses.

### Weather-Aware Gating

When loading `PersonalContextSnapshot` to evaluate outfits and hypothetical capsule gaps, `WardrobeInsightsService` gates weather signals identically to `outfitadviceanduse`:

- `temperatureCelsius` and `weatherCondition` are passed to `OutfitEvaluationPolicy.evaluate(...)` **only** when `weatherAwareSuggestions == true` **and** `"CURRENT".equals(weatherStatus)`.
- Otherwise, both weather inputs are passed as `null` so Insights agrees with Home/Outfits when weather-aware suggestions are disabled or unavailable.

### Common Error Codes

| HTTP | `code` | When returned |
| --- | --- | --- |
| `400` | `VALIDATION_FAILED` | Unsupported `category` query parameter on `/most-paired` (`fieldErrors: [{ "field": "category", "code": "UNSUPPORTED_VALUE" }]`) or malformed parameter format (`INVALID_FORMAT`). |
| `400` | `MALFORMED_REQUEST` | Malformed/unreadable request body. |
| `401` | `AUTHENTICATION_REQUIRED` | Missing, expired, invalid, or logged-out Bearer token. |
| `404` | `GAP_NOT_FOUND` | Unknown `gapId` on `GET /gaps/{gapId}`, `POST /gaps/{gapId}/own`, or `POST /wishlist/{gapId}`. |
| `503` | `TEMPORARILY_UNAVAILABLE` | Persistence or transaction failure. |

Example `404` response (`application/problem+json`):

```json
{
  "type": "about:blank",
  "title": "Not Found",
  "status": 404,
  "detail": "No capsule gap found with id 'unknown-gap'.",
  "code": "GAP_NOT_FOUND"
}
```

---

## 2. Endpoint Summary

| Method | Path | Success | Description |
| --- | --- | --- | --- |
| `GET` | `/api/v1/insights` | `200` | Full insights overview, slot bars, Wardrobe DNA, previews, active gaps, about rows, and widget analytics. |
| `GET` | `/api/v1/insights/capsule` | `200` | Capsule essentials progress per slot and full list of unworn/idle rotation items. |
| `GET` | `/api/v1/insights/most-paired` | `200` | All owned pieces ranked by valid outfit pairings, with optional `category` filter and aliases. |
| `GET` | `/api/v1/insights/wardrobe-dna` | `200` | Color palette (34 `GarmentColor` hex mappings), neutral %, archetype, traits, fabrics, and inferred seasons. |
| `GET` | `/api/v1/insights/gaps/{gapId}` | `200` | Live incremental evaluation and look previews for one curated capsule candidate. |
| `POST` | `/api/v1/insights/gaps/{gapId}/own` | `200` | Idempotently marks a curated gap candidate as owned and returns the remaining active gaps count. |
| `POST` | `/api/v1/insights/wishlist/{gapId}` | `200` | Toggles `isWishlisted` in PostgreSQL and returns the updated gap evaluation. |

---

## 3. Shared Response Schemas

All 2xx JSON response bodies are immutable Java `record` types in `com.capsuleai.wardrobeintelligence.adapter.in.web`.

### `CapsuleSlotSummaryResponse`

Core capsule targets total **15** essentials: `tops` (5), `bottoms` [`PANTS` + `SKIRTS`] (4), `outerwear` (2), `shoes` (2), `bags` (1), `dresses` [`DRESSES_JUMPSUITS`] (1).

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `id` | `string` | No | Slot key: `"tops"`, `"bottoms"`, `"outerwear"`, `"shoes"`, `"bags"`, `"dresses"`. |
| `label` | `string` | No | Short UI label (`"Tops"`, `"Bottoms"`, `"Outer"`, `"Shoes"`, `"Bags"`, `"Dresses"`). |
| `fullLabel` | `string` | No | Descriptive label (e.g. `"Tops & Shirts"`, `"Outerwear & Layers"`). |
| `category` | `string` | No | Filter category (`"TOPS"`, `"BOTTOMS"`, `"OUTERWEAR"`, `"SHOES"`, `"BAGS"`, `"DRESSES_JUMPSUITS"`). |
| `icon` | `string` | No | Icon token (`"tshirt"`, `"pants"`, `"jacket"`, `"shoe"`, `"bag"`, `"dress"`). |
| `owned` | `integer` | No | Total garments owned in this slot (may exceed `total`). |
| `total` | `integer` | No | Target essential count for the slot. |
| `warningLabel` | `string` | Yes | `"Add <label>"` when `0`, `"<n> short"` when `< total`, `null` when target met. |
| `itemIds` | `string[]` (UUID) | No | IDs of owned garments counted in this slot. |

### `PairedPieceResponse`

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `id` | `string` | No | String representation of `itemId`. |
| `itemId` | `string` (UUID) | No | Owned garment ID. |
| `name` | `string` | No | Garment `displayName`. |
| `category` | `string` | No | Humanized category label (e.g. `"Tops"`, `"Outerwear"`, `"Dresses/Jumpsuits"`). |
| `looksCount` | `integer` | No | Pairing count from `OutfitEvaluationPolicy.evaluate(...)`. |
| `icon` | `string` | No | Category icon token. |

### `UnwornRotationItemResponse`

Includes garments with `wearCount == 0` **or** `idleDays >= 14` (sorted by `wearCount` asc, `idleDays` desc, `name` asc).

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `id` | `string` | No | String representation of `itemId`. |
| `itemId` | `string` (UUID) | No | Owned garment ID. |
| `name` | `string` | No | Garment `displayName`. |
| `category` | `string` | No | Humanized category label. |
| `idleLabel` | `string` | No | `"Unworn"`, `"Unworn · <n>d"`, `"Worn today"`, or `"<n>d idle"`. |
| `idleDays` | `integer` | No | Days since last wear date (or creation date if never worn), floored at `0`. |
| `wearCount` | `integer` | No | Total recorded wears from `ReportedUseSummaryQuery`. |
| `icon` | `string` | No | Category icon token. |

### `InsightAboutRowResponse`

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `id` | `string` | No | Row identifier (e.g. `"capsule-score"`, `"rotation-health"`, `"gaps-method"`, or `"getting-started"`, `"gap-engine"` when empty). |
| `icon` | `string` | No | Icon token (`"sparkles"`, `"lightbulb"`, `"target"`, `"repeat"`, `"layers"`). |
| `title` | `string` | No | Concise row heading. |
| `subtitle` | `string` | No | Dynamic summary text. |

### `WardrobeDnaResponse`

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `neutralPct` | `integer` | No | Rounded percentage (`0..100`) of owned pieces in neutral colors. `0` when closet is empty. |
| `archetypeTitle` | `string` | No | Derived archetype (e.g. `"Blank Canvas"`, `"Minimalist Neutral"`, `"Tailored Neutral"`, `"Classic Capsule"`, `"Relaxed Capsule"`, `"Balanced Accent"`, `"Bold Street"`, `"Expressive Palette"`). |
| `archetypeSummary` | `string` | No | Sentence describing neutral share, top color, and leading style. |
| `swatches` | `WardrobeColorSwatchResponse[]` | No | Sorted by count desc, name asc. |
| `traits` | `WardrobeTraitResponse[]` | No | Summary highlights (`neutrals`, `dominant-color`, `top-style`, `top-fabric`). |
| `fabrics` | `WardrobeBreakdownStatResponse[]` | No | Top 5 materials by tagged garment references. |
| `seasons` | `WardrobeBreakdownStatResponse[]` | No | Inferred seasonal distribution (`all-season`, `spring-summer`, `fall-winter`). |

Nested DNA records:

- **`WardrobeColorSwatchResponse`**: `id` (`string`), `name` (`string`), `hex` (`string`, `#RRGGBB`), `count` (`integer`), `pct` (`integer`), `description` (`string`), `closetFilterColor` (`string`, `GarmentColor` enum code), `hasBorder` (`boolean`, `true` for light colors: `WHITE`, `IVORY`, `BEIGE`, `LIGHT_YELLOW`, `SILVER`), `itemIds` (`UUID[]`).
- **`WardrobeTraitResponse`**: `id` (`string`), `value` (`string`), `label` (`string`).
- **`WardrobeBreakdownStatResponse`**: `id` (`string`), `name` (`string`), `pct` (`integer`), `itemIds` (`UUID[]`).

### `InsightsWidgetsResponse`

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `rotationBalance` | `RotationBalanceResponse` | No | Active vs unworn distribution and wear extremes. |
| `rewearSavings` | `RewearSavingsResponse` | No | Estimated value recovered from re-wearing pieces (`wearCount - 1`). |
| `styleBalance` | `StyleBalanceSliceResponse[]` | No | Top 5 styles by tag share and outfit pairing counts (untagged pieces fall back to `"CASUAL"`). |
| `versatility` | `VersatilityResponse` | No | Average looks per piece, % reusable (`looksCount >= 2`), and per-category stats. |

Nested widget records:

- **`RotationBalanceResponse`**:
  - `balanceScorePct` (`integer`, `0..100`), `statusLabel` (`string`: `"No items yet"`, `"Not started"`, `"Needs rotation"`, `"Growing"`, `"Balanced"`), `avgWearsPerPiece` (`number`, 1 decimal), `activePiecesCount` (`integer`), `totalPiecesCount` (`integer`)
  - `tiers` (`RotationTierStatResponse[]`): 4 fixed tiers — `regulars` (`"4+ wears"`, tone `"positive"`), `weekly` (`"2–3 wears"`, tone `"accent"`), `occasional` (`"1 wear"`, tone `"neutral"`), `unworn` (`"0 wears"`, tone `"warning"`). Each tier has `id`, `label`, `rangeLabel`, `itemsCount`, `pct`, `tone`, `itemIds` (`UUID[]`).
  - `mostRepeated` (`RotationHighlightItemResponse | null`): `{ itemId, name, wearCount }`; `null` when closet is empty or no garment has `wearCount > 0`.
  - `leastWorn` (`RotationHighlightItemResponse | null`): `{ itemId, name, wearCount }`; `null` when closet is empty.
- **`RewearSavingsResponse`**:
  - `totalSavedAmount` (`integer`), `monthlySavedAmount` (`integer`, proxy using garments whose `lastWornDate` is within the last 30 days), `rewearCount` (`integer`), `monthlyRewearCount` (`integer`), `avgSavedPerRewear` (`integer`), `savingsGoalAmount` (`integer`, currently `500`).
  - `topSaverPieceName` (`string | null`), `topSaverRewearCount` (`integer`), `topSaverAmount` (`integer`), `topSaverItemId` (`UUID | null`). Both nullable fields are `null` when `rewearCount == 0`.
  - Savings calculation: for each garment with `rewears = max(0, wearCount - 1)`, `perRewear = max(5, round(unitPrice / 6.0))`, using the garment's positive `priceAmount` or category defaults (`TOPS: 45`, `PANTS: 75`, `SKIRTS: 65`, `OUTERWEAR: 150`, `DRESSES_JUMPSUITS: 110`, `SHOES: 110`, `BAGS: 120`, `HEADWEAR: 35`).
- **`StyleBalanceSliceResponse`**: `id` (`string`), `label` (`string`), `pct` (`integer`), `looksCount` (`integer`), `filterStyle` (`string`, uppercase style code), `itemIds` (`UUID[]`).
- **`VersatilityResponse`**: `avgLooksPerPiece` (`number`, 1 decimal), `reusablePiecesPct` (`integer`), `categories` (`VersatilityCategoryStatResponse[]` with `id`, `label`, `pct`, `avgLooks`, `filterCategory`, `itemIds`). `PANTS` and `SKIRTS` are grouped under `"BOTTOMS"`.

### `WardrobeGapResponse`

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `id` | `string` | No | Curated gap ID (e.g. `"gap-navy-blazer"`). |
| `title` | `string` | No | Display title (e.g. `"Tailored Navy Blazer"`). |
| `category` | `string` | No | Humanized category label. |
| `estimatedPrice` | `string` | No | Display estimate (e.g. `"$195"`). |
| `wearDuration` | `string` | No | Expected lifespan label (e.g. `"5+ yrs"`). |
| `thumbLabel` | `string` | No | Short card label (e.g. `"Navy Blazer"`). |
| `unlockedOutfitsCount` | `integer` | No | Incremental valid base outfit delta (`withCandidate - baseline`), or candidate pairing count when `baseDelta == 0` (e.g. outerwear/bags on a complete base closet). |
| `matchedOwnedItemsCount` | `integer` | No | Count of owned garments compatible with this candidate. |
| `extraPairedCount` | `integer` | No | `max(0, unlockedOutfitsCount - looks.size())`. |
| `isWishlisted` | `boolean` | No | Persisted per account in `wardrobe_intelligence_gap_state`. |
| `icon` | `string` | No | Icon token (`"tshirt"`, `"jacket"`, `"coat"`, `"pants"`, `"shoe"`, `"cardigan"`, `"bag"`, `"skirt"`). |
| `looks` | `GapLookPreviewResponse[]` | No | Up to 4 concrete look previews pairing the candidate with owned garments. |

- **`GapLookPreviewResponse`**: `id` (`string`), `tag` (`string`, e.g. `"Smart Casual"`, `"Everyday"`), `outfitId` (`UUID`, deterministic ID), `topName` (`string`), `bottomName` (`string`), `proposedLabel` (`string`).

---

## 4. Endpoints

### 4.1 `GET /api/v1/insights`

Returns the complete Insights dashboard payload. No query or body parameters.

**Response `200` — `InsightsOverviewResponse`**

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `coveragePct` | `integer` | No | `round(essentialsOwned * 100 / essentialsTotal)` (`0..100`). |
| `essentialsOwned` | `integer` | No | Sum of `min(slot.owned, slot.total)` across the 6 capsule slots. |
| `essentialsTotal` | `integer` | No | Fixed target (`15`). |
| `outfitsReadyCount` | `integer` | No | `baseline.totalValidOutfits()` from `OutfitEvaluationPolicy`. |
| `piecesInCloset` | `integer` | No | Count of active owned garments. |
| `wornPct` | `integer` | No | Percentage of owned pieces with `wearCount > 0`. |
| `gapsCount` | `integer` | No | Count of curated gaps not marked `owned_marked = true`. |
| `totalOutfitsUnlocked` | `integer` | No | Sum of `unlockedOutfitsCount` across active gaps. |
| `isComplete` | `boolean` | No | `true` only when `essentialsOwned >= essentialsTotal && gapsCount == 0`. |
| `idleSummaryLabel` | `string` | No | `"Add pieces to start tracking rotation"`, `"Every piece is active in your rotation"`, or `"<n> piece(s) need rotation"`. |
| `slotBars` | `CapsuleSlotSummaryResponse[]` | No | All 6 capsule slots. |
| `wardrobeDna` | `WardrobeDnaResponse` | No | Full DNA summary. |
| `mostPairedPreview` | `PairedPieceResponse[]` | No | Up to 4 top paired pieces. |
| `unwornPreview` | `UnwornRotationItemResponse[]` | No | Up to 4 highest-priority unworn/idle items. |
| `gaps` | `WardrobeGapResponse[]` | No | Active gaps sorted by `unlockedOutfitsCount` desc, then catalog order. |
| `aboutRows` | `InsightAboutRowResponse[]` | No | Informational rows explaining coverage, rotation, and gap methodology. |
| `widgets` | `InsightsWidgetsResponse` | No | Analytics widget payloads. |

**Empty-closet behavior (`piecesInCloset == 0`):** Zero divide-by-zero errors. Returns `coveragePct: 0`, `essentialsOwned: 0`, `essentialsTotal: 15`, `outfitsReadyCount: 0`, `wornPct: 0`, `gapsCount: 10` (unless some were marked owned), `isComplete: false`, `wardrobeDna.archetypeTitle: "Blank Canvas"`, empty `swatches`/`fabrics`/`seasons`/`styleBalance`/`versatility.categories`, `mostRepeated: null`, `leastWorn: null`, `topSaverPieceName: null`, `topSaverItemId: null`, and starter `aboutRows`. Curated `gaps` are still returned with `unlockedOutfitsCount: 0` and empty `looks`.

```bash
curl -sS -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights
```

```json
{
  "coveragePct": 33,
  "essentialsOwned": 5,
  "essentialsTotal": 15,
  "outfitsReadyCount": 2,
  "piecesInCloset": 5,
  "wornPct": 60,
  "gapsCount": 10,
  "totalOutfitsUnlocked": 24,
  "isComplete": false,
  "idleSummaryLabel": "2 pieces need rotation",
  "slotBars": [
    {
      "id": "tops",
      "label": "Tops",
      "fullLabel": "Tops & Shirts",
      "category": "TOPS",
      "icon": "tshirt",
      "owned": 2,
      "total": 5,
      "warningLabel": "3 short",
      "itemIds": ["63a75902-9dcd-4ced-8fb2-c233d789dd3f", "a1b2c3d4-0000-4000-8000-000000000002"]
    }
  ],
  "wardrobeDna": {
    "neutralPct": 100,
    "archetypeTitle": "Minimalist Neutral",
    "archetypeSummary": "100% neutral foundation led by white with a minimalist leaning.",
    "swatches": [],
    "traits": [{ "id": "neutrals", "value": "100%", "label": "Neutrals" }],
    "fabrics": [{ "id": "cotton", "name": "Cotton", "pct": 40, "itemIds": [] }],
    "seasons": [{ "id": "all-season", "name": "All-Season", "pct": 60, "itemIds": [] }]
  },
  "mostPairedPreview": [],
  "unwornPreview": [],
  "gaps": [],
  "aboutRows": [
    {
      "id": "capsule-score",
      "icon": "target",
      "title": "Capsule coverage",
      "subtitle": "5 of 15 core slots filled across key categories."
    }
  ],
  "widgets": {
    "rotationBalance": {
      "balanceScorePct": 60,
      "statusLabel": "Growing",
      "avgWearsPerPiece": 1.4,
      "activePiecesCount": 3,
      "totalPiecesCount": 5,
      "tiers": [
        { "id": "regulars", "label": "Regulars", "rangeLabel": "4+ wears", "itemsCount": 0, "pct": 0, "tone": "positive", "itemIds": [] },
        { "id": "weekly", "label": "Weekly", "rangeLabel": "2–3 wears", "itemsCount": 3, "pct": 60, "tone": "accent", "itemIds": [] },
        { "id": "occasional", "label": "Occasional", "rangeLabel": "1 wear", "itemsCount": 0, "pct": 0, "tone": "neutral", "itemIds": [] },
        { "id": "unworn", "label": "Unworn", "rangeLabel": "0 wears", "itemsCount": 2, "pct": 40, "tone": "warning", "itemIds": [] }
      ],
      "mostRepeated": { "itemId": "63a75902-9dcd-4ced-8fb2-c233d789dd3f", "name": "White Tops · COS", "wearCount": 3 },
      "leastWorn": { "itemId": "0e50341e-432c-475f-802d-932dbff71298", "name": "Beige Outerwear · Zara", "wearCount": 0 }
    },
    "rewearSavings": {
      "totalSavedAmount": 53,
      "monthlySavedAmount": 53,
      "rewearCount": 4,
      "monthlyRewearCount": 4,
      "avgSavedPerRewear": 13,
      "savingsGoalAmount": 500,
      "topSaverPieceName": "White Shoes · Veja",
      "topSaverRewearCount": 1,
      "topSaverAmount": 20,
      "topSaverItemId": "b4b6cf01-7440-447f-8127-3818215e81d6"
    },
    "styleBalance": [],
    "versatility": {
      "avgLooksPerPiece": 1.6,
      "reusablePiecesPct": 60,
      "categories": []
    }
  }
}
```

---

### 4.2 `GET /api/v1/insights/capsule`

Returns capsule slot progress and the complete list of unworn/idle garments.

**Response `200` — `CapsuleRotationResponse`**

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `essentialsOwned` | `integer` | No | Filled essential slots (capped per slot target). |
| `essentialsTotal` | `integer` | No | Fixed target (`15`). |
| `missingCount` | `integer` | No | `max(0, essentialsTotal - essentialsOwned)`. |
| `unwornCount` | `integer` | No | Length of `unwornItems`. |
| `idleSummaryLabel` | `string` | No | Human-readable rotation summary. |
| `slots` | `CapsuleSlotSummaryResponse[]` | No | All 6 capsule slots. |
| `unwornItems` | `UnwornRotationItemResponse[]` | No | All garments with `0` wears or `>= 14` idle days. |

```bash
curl -sS -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights/capsule
```

---

### 4.3 `GET /api/v1/insights/most-paired`

Returns owned garments ranked by outfit pairing count descending (ties broken by `name` case-insensitive, then `itemId`).

**Query Parameters**

| Name | Type | Required | Constraints |
| --- | --- | --- | --- |
| `category` | `string` | No | Case-insensitive; `/` and `-` normalized to `_`. Defaults to `ALL` when omitted/blank. Unsupported values return `400 VALIDATION_FAILED` (`field: "category"`, `code: "UNSUPPORTED_VALUE"`). |

Supported `category` values and UI aliases:

| Accepted inputs | Matched `GarmentCategory` codes |
| --- | --- |
| `ALL` (or omitted/blank) | All 8 categories |
| `TOP`, `TOPS` | `TOPS` |
| `BOTTOM`, `BOTTOMS` | `PANTS`, `SKIRTS` |
| `PANT`, `PANTS` | `PANTS` |
| `SKIRT`, `SKIRTS` | `SKIRTS` |
| `OUTER`, `OUTERWEAR` | `OUTERWEAR` |
| `SHOE`, `SHOES` | `SHOES` |
| `DRESS`, `DRESSES`, `DRESSES_JUMPSUITS`, `JUMPSUITS` | `DRESSES_JUMPSUITS` |
| `BAG`, `BAGS` | `BAGS` |
| `HEADWEAR`, `HAT`, `HATS` | `HEADWEAR` |

**Response `200` — `MostPairedResponse`**

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `totalItemsCount` | `integer` | No | Length of `items`. |
| `items` | `PairedPieceResponse[]` | No | Filtered and sorted pieces. |

```bash
curl -sS -H "Authorization: Bearer $TOKEN" \
  "http://localhost:8080/api/v1/insights/most-paired?category=Bottoms"
```

```json
{
  "totalItemsCount": 1,
  "items": [
    {
      "id": "980dd390-7849-4619-91d3-f4dd008e9b7b",
      "itemId": "980dd390-7849-4619-91d3-f4dd008e9b7b",
      "name": "Black Pants · Arket",
      "category": "Pants",
      "looksCount": 2,
      "icon": "pants"
    }
  ]
}
```

---

### 4.4 `GET /api/v1/insights/wardrobe-dna`

Returns live palette, neutral percentage, archetype, traits, fabric mix, and inferred seasons computed across owned garments.

- **Color palette mapping:** `GarmentColorPalette` maps all **34** approved `GarmentColor` codes (`WHITE`, `IVORY`, `BEIGE`, `LIGHT_GRAY`, `DARK_GRAY`, `BLACK`, `LIGHT_YELLOW`, `YELLOW`, `TURMERIC`, `ORANGE`, `CORAL`, `RED`, `PINK`, `HOT_PINK`, `LIGHT_GREEN`, `GREEN`, `OLIVE`, `DARK_OLIVE`, `TEAL`, `KHAKI`, `CYAN`, `SKY_BLUE`, `BLUE`, `NAVY`, `LAVENDER`, `PURPLE`, `BURGUNDY`, `CAMEL`, `BROWN`, `DARK_BROWN`, `MAGENTA`, `GOLD`, `SILVER`, `COLORFUL`) to real `#RRGGBB` hex values, neutral classification, display name, description, and `hasBorder` flag.
- **Season inference:** Derived honestly from materials, subtypes, sleeve length, and category:
  - `fall-winter`: cold materials (`WOOL`, `CASHMERE`, `DOWN`, `FUR`, `CORDUROY`, `VELVET`, `ALPACA`, `MOHAIR`, `ANGORA`, `TWEED`) or cold subtypes (`COAT`, `PARKA`, `PUFFER`, `BEANIE`, `BOOT`, `SWEATER`, `CARDIGAN`, `HOODIE`).
  - `spring-summer`: warm materials (`LINEN`, `SILK`, `CHIFFON`, `LACE`), sleeveless/cap-sleeve tops, `SHORTS`, `SANDALS`, `SLIDES`, `TANKS_AND_CAMIS`, `CROP_TOPS`, `SUN_HATS`, or non-sweater dresses.
  - `all-season`: versatile basics not classified above.

**Response `200` — `WardrobeDnaResponse`** (schema in Section 3).

```bash
curl -sS -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights/wardrobe-dna
```

---

### 4.5 `GET /api/v1/insights/gaps/{gapId}`

Evaluates one curated capsule gap candidate hypothetically against the user's real owned garments via `OutfitEvaluationPolicy.evaluate(...)` (baseline vs baseline + candidate). Note that a gap marked owned can still be fetched directly by ID.

**Curated Gap Catalog (10 IDs)**

| `gapId` | Title | Category | Est. Price | Wear Duration |
| --- | --- | --- | --- | --- |
| `gap-white-oxford` | Crisp White Oxford Shirt | `TOPS` | `$68` | `3–5 yrs` |
| `gap-navy-blazer` | Tailored Navy Blazer | `OUTERWEAR` | `$195` | `5+ yrs` |
| `gap-beige-trench` | Classic Beige Trench Coat | `OUTERWEAR` | `$210` | `5+ yrs` |
| `gap-charcoal-trousers` | Charcoal Tailored Trousers | `PANTS` | `$110` | `3–4 yrs` |
| `gap-white-sneakers` | Minimal White Leather Sneakers | `SHOES` | `$125` | `2–3 yrs` |
| `gap-dark-jeans` | Dark Wash Straight Jeans | `PANTS` | `$95` | `4+ yrs` |
| `gap-knit-cardigan` | Camel Knit Cardigan | `OUTERWEAR` | `$120` | `3–5 yrs` |
| `gap-leather-loafers` | Dark Brown Leather Loafers | `SHOES` | `$165` | `4–6 yrs` |
| `gap-structured-tote` | Structured Black Tote | `BAGS` | `$185` | `5+ yrs` |
| `gap-midi-skirt` | Black Bias Midi Skirt | `SKIRTS` | `$88` | `3–4 yrs` |

**Response `200` — `WardrobeGapResponse`** (schema in Section 3). Returns `404 GAP_NOT_FOUND` for unknown `gapId`.

```bash
curl -sS -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights/gaps/gap-charcoal-trousers
```

```json
{
  "id": "gap-charcoal-trousers",
  "title": "Charcoal Tailored Trousers",
  "category": "Pants",
  "estimatedPrice": "$110",
  "wearDuration": "3–4 yrs",
  "thumbLabel": "Charcoal Trousers",
  "unlockedOutfitsCount": 2,
  "matchedOwnedItemsCount": 4,
  "extraPairedCount": 0,
  "isWishlisted": false,
  "icon": "pants",
  "looks": [
    {
      "id": "gap-charcoal-trousers-look-1",
      "tag": "Smart Casual",
      "outfitId": "7a8b9c0d-1234-3abc-8def-111111111111",
      "topName": "White Tops · COS",
      "bottomName": "Charcoal Trousers",
      "proposedLabel": "Charcoal Trousers"
    }
  ]
}
```

---

### 4.6 `POST /api/v1/insights/gaps/{gapId}/own`

Idempotently sets `owned_marked = true` for `(owner_account_id, gap_id)` (preserving any existing `wishlisted` flag). Marked gaps are excluded from active `gaps` and `gapsCount` on `GET /api/v1/insights`. No request body required.

**Response `200` — `MarkGapOwnedResponse`**

| Field | Type | Nullable | Notes |
| --- | --- | --- | --- |
| `ownedId` | `string` | No | The gap ID that was marked owned. |
| `remainingGapsCount` | `integer` | No | Count of curated gaps still not marked owned (`0..10`). |

Returns `404 GAP_NOT_FOUND` for unknown `gapId`. Calling multiple times for the same `gapId` returns `200` with the same `remainingGapsCount`.

```bash
curl -sS -X POST -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights/gaps/gap-navy-blazer/own
```

```json
{
  "ownedId": "gap-navy-blazer",
  "remainingGapsCount": 9
}
```

---

### 4.7 `POST /api/v1/insights/wishlist/{gapId}`

Toggles `wishlisted` (`false` → `true` → `false`) in `wardrobe_intelligence.wardrobe_intelligence_gap_state` (preserving `owned_marked`) and returns the re-evaluated gap. No request body required.

**Response `200` — `WardrobeGapResponse`** (with updated `isWishlisted`). Returns `404 GAP_NOT_FOUND` for unknown `gapId`.

```bash
curl -sS -X POST -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/v1/insights/wishlist/gap-navy-blazer
```

---

## 5. Frontend Integration Notes

- **Filter linking:** Use `swatch.closetFilterColor` to deep-link into `GET /api/v1/wardrobe/garments?color=<code>`, `slot.itemIds` / `tier.itemIds` / `style.itemIds` / `category.itemIds` to highlight or navigate to exact garments, and `most-paired?category=<label>` directly with UI chip labels (`All`, `Tops`, `Bottoms`, `Outer`, `Shoes`, `Bags`, `Dresses/Jumpsuits`, `Headwear`).
- **Live refresh:** Insights are computed live on every read — after adding/removing garments, logging wear events, toggling weather-aware suggestions, or changing preferences, re-fetching `GET /api/v1/insights` reflects updates immediately.
- **Nullable highlights:** Guard `widgets.rotationBalance.mostRepeated`, `widgets.rotationBalance.leastWorn`, `widgets.rewearSavings.topSaverPieceName`, `widgets.rewearSavings.topSaverItemId`, and `slot.warningLabel` for `null` on empty, unworn, or complete closets.
- **Wishlisting vs owning:** `POST /wishlist/{gapId}` is a toggle (do not send a body); `POST /gaps/{gapId}/own` is idempotent and does **not** create a real garment in `/api/v1/wardrobe/garments`.
