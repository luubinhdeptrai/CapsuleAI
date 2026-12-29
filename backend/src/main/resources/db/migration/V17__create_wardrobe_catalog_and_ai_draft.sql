-- Wardrobe internal garment catalog and AI photo analysis drafts.
-- Owner: Wardrobe. Every object below is in the wardrobe schema (AR-01);
-- owner_account_id is the authenticated Identity account id with no foreign key into Identity (ADA-016, AR-04).
-- Neither table creates garment ownership: only explicit confirmation creates a wardrobe_garment row.

CREATE TABLE wardrobe.wardrobe_catalog_item (
    id                UUID        PRIMARY KEY,
    slug              TEXT        NOT NULL UNIQUE,
    name              TEXT        NOT NULL,
    full_title        TEXT        NOT NULL,
    category          TEXT        NOT NULL,
    subtype           TEXT        NOT NULL,
    color             TEXT        NOT NULL,
    materials         TEXT[]      NOT NULL,
    pattern           TEXT        NOT NULL,
    styles            TEXT[]      NOT NULL,
    fit               TEXT        NULL,
    neckline          TEXT        NULL,
    sleeve_length     TEXT        NULL,
    length            TEXT        NULL,
    silhouette        TEXT        NULL,
    brand             TEXT        NULL,
    placeholder_label TEXT        NOT NULL,
    popularity        INTEGER     NOT NULL DEFAULT 0,

    CONSTRAINT ck_wardrobe_catalog_item_category CHECK (category IN (
        'TOPS', 'DRESSES_JUMPSUITS', 'PANTS', 'SKIRTS', 'OUTERWEAR', 'SHOES', 'BAGS', 'HEADWEAR')),
    CONSTRAINT ck_wardrobe_catalog_item_tops_only
        CHECK (category = 'TOPS' OR (fit IS NULL AND neckline IS NULL AND sleeve_length IS NULL)),
    CONSTRAINT ck_wardrobe_catalog_item_length
        CHECK (length IS NULL OR category IN ('TOPS', 'PANTS')),
    CONSTRAINT ck_wardrobe_catalog_item_silhouette
        CHECK (silhouette IS NULL OR category = 'PANTS')
);

CREATE INDEX ix_wardrobe_catalog_item_category_popularity
    ON wardrobe.wardrobe_catalog_item (category, popularity DESC, name ASC);

INSERT INTO wardrobe.wardrobe_catalog_item (
    id, slug, name, full_title, category, subtype, color, materials, pattern, styles,
    fit, neckline, sleeve_length, length, silhouette, brand, placeholder_label, popularity
) VALUES
    -- TOPS (7)
    ('10000000-0000-4000-8000-000000000001', 'white-crew-cotton-tee', 'White Crew Tee',
     'White Cotton Crew Neck T-Shirt', 'TOPS', 'T_SHIRTS', 'WHITE', ARRAY['COTTON'], 'SOLID',
     ARRAY['CASUAL', 'MINIMALIST'], 'REGULAR', 'ROUND', 'SHORT_SLEEVE', 'HIP', NULL, 'Uniqlo', 'White Tee', 100),
    ('10000000-0000-4000-8000-000000000002', 'black-slim-rib-tank', 'Black Ribbed Tank',
     'Black Slim Cotton Ribbed Tank Top', 'TOPS', 'TANKS_AND_CAMIS', 'BLACK', ARRAY['COTTON', 'SPANDEX_ELASTANE'], 'SOLID',
     ARRAY['MINIMALIST', 'CASUAL'], 'SLIM', 'SCOOP_U', 'SLEEVELESS', 'WAIST', NULL, 'COS', 'Black Tank', 92),
    ('10000000-0000-4000-8000-000000000003', 'sky-blue-oxford-shirt', 'Sky Blue Oxford Shirt',
     'Sky Blue Cotton Oxford Button-Down Shirt', 'TOPS', 'SHIRTS', 'SKY_BLUE', ARRAY['COTTON'], 'SOLID',
     ARRAY['BUSINESS_CASUAL', 'CLASSIC'], 'REGULAR', 'SHIRT_COLLAR', 'LONG_SLEEVE', 'HIP', NULL, 'Muji', 'Oxford Shirt', 95),
    ('10000000-0000-4000-8000-000000000004', 'ivory-silk-blouse', 'Ivory Silk Blouse',
     'Ivory Silk Relaxed V-Neck Blouse', 'TOPS', 'BLOUSES', 'IVORY', ARRAY['SILK'], 'SOLID',
     ARRAY['FEMININE', 'BUSINESS_CASUAL'], 'LOOSE', 'V_NECK', 'LONG_SLEEVE', 'HIP', NULL, 'Mango', 'Silk Blouse', 88),
    ('10000000-0000-4000-8000-000000000005', 'navy-striped-long-sleeve', 'Navy Striped Tee',
     'Navy Breton Striped Long Sleeve T-Shirt', 'TOPS', 'LONG_SLEEVE_T_SHIRTS', 'NAVY', ARRAY['COTTON'], 'STRIPED',
     ARRAY['CLASSIC', 'CASUAL'], 'REGULAR', 'BOAT', 'LONG_SLEEVE', 'HIP', NULL, 'Uniqlo', 'Striped Tee', 85),
    ('10000000-0000-4000-8000-000000000006', 'camel-merino-sweater', 'Camel Wool Sweater',
     'Camel Fine Wool Crewneck Sweater', 'TOPS', 'SWEATERS', 'CAMEL', ARRAY['WOOL'], 'SOLID',
     ARRAY['CLASSIC', 'MINIMALIST'], 'REGULAR', 'ROUND', 'LONG_SLEEVE', 'HIP', NULL, 'COS', 'Camel Sweater', 84),
    ('10000000-0000-4000-8000-000000000007', 'light-gray-cotton-hoodie', 'Light Gray Hoodie',
     'Light Gray Brushed Cotton Hoodie', 'TOPS', 'HOODIES', 'LIGHT_GRAY', ARRAY['COTTON', 'POLYESTER'], 'SOLID',
     ARRAY['CASUAL', 'ATHLEISURE'], 'OVERSIZED', 'ROUND', 'LONG_SLEEVE', 'HIP', NULL, 'Uniqlo', 'Gray Hoodie', 80),

    -- DRESSES_JUMPSUITS (3)
    ('10000000-0000-4000-8000-000000000008', 'black-knit-day-dress', 'Black Day Dress',
     'Black Minimalist Ribbed Knit Day Dress', 'DRESSES_JUMPSUITS', 'DAY_DRESS', 'BLACK', ARRAY['VISCOSE', 'NYLON'], 'SOLID',
     ARRAY['MINIMALIST', 'CLASSIC'], NULL, NULL, NULL, NULL, NULL, 'COS', 'Black Dress', 91),
    ('10000000-0000-4000-8000-000000000009', 'olive-linen-shirt-dress', 'Olive Shirt Dress',
     'Olive Linen Belted Shirt Dress', 'DRESSES_JUMPSUITS', 'SHIRT_DRESS', 'OLIVE', ARRAY['LINEN'], 'SOLID',
     ARRAY['CASUAL', 'MODERN'], NULL, NULL, NULL, NULL, NULL, 'Mango', 'Shirt Dress', 83),
    ('10000000-0000-4000-8000-000000000010', 'navy-tailored-jumpsuit', 'Navy Jumpsuit',
     'Navy Tailored Wide Jumpsuit', 'DRESSES_JUMPSUITS', 'JUMPSUIT', 'NAVY', ARRAY['POLYESTER', 'VISCOSE'], 'SOLID',
     ARRAY['BUSINESS_CASUAL', 'MODERN'], NULL, NULL, NULL, NULL, NULL, 'Zara', 'Navy Jumpsuit', 78),

    -- PANTS (5)
    ('10000000-0000-4000-8000-000000000011', 'blue-straight-jeans', 'Blue Straight Jeans',
     'Classic Blue Mid-Rise Denim Jeans', 'PANTS', 'JEANS', 'BLUE', ARRAY['DENIM', 'COTTON'], 'SOLID',
     ARRAY['CASUAL', 'CLASSIC'], NULL, NULL, NULL, 'LONG', 'SLIM', 'Levi''s', 'Blue Jeans', 99),
    ('10000000-0000-4000-8000-000000000012', 'beige-wide-leg-trousers', 'Beige Wide Trousers',
     'Beige Pleated Wide-Leg Linen Trousers', 'PANTS', 'TROUSERS', 'BEIGE', ARRAY['LINEN', 'COTTON'], 'SOLID',
     ARRAY['MINIMALIST', 'BUSINESS_CASUAL'], NULL, NULL, NULL, 'LONG', 'WIDE_LEG', 'Uniqlo', 'Beige Trousers', 94),
    ('10000000-0000-4000-8000-000000000013', 'black-tapered-dress-pants', 'Black Dress Pants',
     'Black Tailored Tapered Dress Pants', 'PANTS', 'DRESS_PANTS', 'BLACK', ARRAY['WOOL', 'POLYESTER'], 'SOLID',
     ARRAY['FORMAL', 'BUSINESS_CASUAL'], NULL, NULL, NULL, 'LONG', 'TAPERED', 'COS', 'Black Pants', 93),
    ('10000000-0000-4000-8000-000000000014', 'khaki-tailored-shorts', 'Khaki Tailored Shorts',
     'Khaki Cotton Chino Shorts', 'PANTS', 'SHORTS', 'KHAKI', ARRAY['COTTON'], 'SOLID',
     ARRAY['CASUAL', 'COMFORTABLE'], NULL, NULL, NULL, 'SHORT', 'TAPERED', 'Muji', 'Khaki Shorts', 76),
    ('10000000-0000-4000-8000-000000000015', 'dark-gray-track-pants', 'Dark Gray Track Pants',
     'Dark Gray Relaxed Knit Track Pants', 'PANTS', 'TRACK_PANTS', 'DARK_GRAY', ARRAY['COTTON', 'POLYESTER'], 'SOLID',
     ARRAY['ATHLEISURE', 'SPORTY'], NULL, NULL, NULL, 'LONG', 'BAGGY', 'Nike', 'Track Pants', 74),

    -- SKIRTS (3)
    ('10000000-0000-4000-8000-000000000016', 'black-slip-midi-skirt', 'Black Midi Skirt',
     'Black Satin Bias Midi Skirt', 'SKIRTS', 'MIDI_SKIRTS', 'BLACK', ARRAY['VISCOSE'], 'SOLID',
     ARRAY['FEMININE', 'MINIMALIST'], NULL, NULL, NULL, NULL, NULL, 'Zara', 'Midi Skirt', 89),
    ('10000000-0000-4000-8000-000000000017', 'dark-gray-mini-skirt', 'Dark Gray Mini Skirt',
     'Dark Gray Wool Blend Mini Skirt', 'SKIRTS', 'MINI_SKIRTS', 'DARK_GRAY', ARRAY['WOOL', 'POLYESTER'], 'PLAID',
     ARRAY['CLASSIC', 'TRENDY'], NULL, NULL, NULL, NULL, NULL, 'Mango', 'Mini Skirt', 77),
    ('10000000-0000-4000-8000-000000000018', 'ivory-linen-maxi-skirt', 'Ivory Maxi Skirt',
     'Ivory Flowing Linen Maxi Skirt', 'SKIRTS', 'MAXI_SKIRTS', 'IVORY', ARRAY['LINEN'], 'SOLID',
     ARRAY['BOHEMIAN', 'FEMININE'], NULL, NULL, NULL, NULL, NULL, 'COS', 'Maxi Skirt', 75),

    -- OUTERWEAR (4)
    ('10000000-0000-4000-8000-000000000019', 'black-wool-blazer', 'Black Wool Blazer',
     'Black Single-Breasted Tailored Wool Blazer', 'OUTERWEAR', 'BLAZERS', 'BLACK', ARRAY['WOOL'], 'SOLID',
     ARRAY['BUSINESS_CASUAL', 'FORMAL'], NULL, NULL, NULL, NULL, NULL, 'COS', 'Black Blazer', 97),
    ('10000000-0000-4000-8000-000000000020', 'beige-classic-trench', 'Beige Trench Coat',
     'Beige Water-Repellent Cotton Trench Coat', 'OUTERWEAR', 'TRENCH_COATS', 'BEIGE', ARRAY['COTTON', 'POLYESTER'], 'SOLID',
     ARRAY['CLASSIC', 'MINIMALIST'], NULL, NULL, NULL, NULL, NULL, 'Mango', 'Trench Coat', 96),
    ('10000000-0000-4000-8000-000000000021', 'blue-denim-trucker-jacket', 'Denim Trucker Jacket',
     'Blue Washed Denim Trucker Jacket', 'OUTERWEAR', 'TRUCKER_JACKETS', 'BLUE', ARRAY['DENIM'], 'SOLID',
     ARRAY['CASUAL', 'STREET'], NULL, NULL, NULL, NULL, NULL, 'Levi''s', 'Denim Jacket', 86),
    ('10000000-0000-4000-8000-000000000022', 'camel-knit-cardigan', 'Camel Knit Cardigan',
     'Camel Soft Cashmere Blend Cardigan', 'OUTERWEAR', 'CARDIGANS', 'CAMEL', ARRAY['CASHMERE', 'WOOL'], 'SOLID',
     ARRAY['COMFORTABLE', 'CLASSIC'], NULL, NULL, NULL, NULL, NULL, 'Uniqlo', 'Cardigan', 87),

    -- SHOES (4)
    ('10000000-0000-4000-8000-000000000023', 'white-leather-sneakers', 'White Sneakers',
     'White Minimalist Leather Low-Top Sneakers', 'SHOES', 'SNEAKERS', 'WHITE', ARRAY['LEATHER'], 'SOLID',
     ARRAY['CASUAL', 'MINIMALIST'], NULL, NULL, NULL, NULL, NULL, 'Veja', 'White Sneakers', 98),
    ('10000000-0000-4000-8000-000000000024', 'black-leather-loafers', 'Black Loafers',
     'Black Smooth Leather Penny Loafers', 'SHOES', 'LOAFERS_AND_LOAFER_MULES', 'BLACK', ARRAY['LEATHER'], 'SOLID',
     ARRAY['CLASSIC', 'BUSINESS_CASUAL'], NULL, NULL, NULL, NULL, NULL, 'G.H. Bass', 'Black Loafers', 90),
    ('10000000-0000-4000-8000-000000000025', 'dark-brown-chelsea-boots', 'Brown Ankle Boots',
     'Dark Brown Suede Chelsea Boots', 'SHOES', 'BOOTS', 'DARK_BROWN', ARRAY['SUEDE'], 'SOLID',
     ARRAY['MODERN', 'CASUAL'], NULL, NULL, NULL, NULL, NULL, 'Clarks', 'Brown Boots', 82),
    ('10000000-0000-4000-8000-000000000026', 'tan-leather-sandals', 'Camel Strappy Sandals',
     'Camel Flat Leather Summer Sandals', 'SHOES', 'SANDALS', 'CAMEL', ARRAY['LEATHER'], 'SOLID',
     ARRAY['CASUAL', 'BOHEMIAN'], NULL, NULL, NULL, NULL, NULL, 'Mango', 'Camel Sandals', 79),

    -- BAGS (2)
    ('10000000-0000-4000-8000-000000000027', 'black-leather-tote', 'Black Leather Tote',
     'Black Structured Everyday Leather Tote Bag', 'BAGS', 'TOTE', 'BLACK', ARRAY['LEATHER'], 'SOLID',
     ARRAY['MINIMALIST', 'BUSINESS_CASUAL'], NULL, NULL, NULL, NULL, NULL, 'Cuyana', 'Black Tote', 91),
    ('10000000-0000-4000-8000-000000000028', 'brown-crossbody-bag', 'Brown Crossbody Bag',
     'Brown Compact Pebbled Leather Crossbody Bag', 'BAGS', 'CROSSBODY', 'BROWN', ARRAY['LEATHER'], 'SOLID',
     ARRAY['CASUAL', 'CLASSIC'], NULL, NULL, NULL, NULL, NULL, 'Polene', 'Crossbody Bag', 88),

    -- HEADWEAR (2)
    ('10000000-0000-4000-8000-000000000029', 'navy-cotton-cap', 'Navy Baseball Cap',
     'Navy Twill Unstructured Cotton Cap', 'HEADWEAR', 'CAP', 'NAVY', ARRAY['COTTON'], 'SOLID',
     ARRAY['CASUAL', 'SPORTY'], NULL, NULL, NULL, NULL, NULL, 'New Era', 'Navy Cap', 81),
    ('10000000-0000-4000-8000-000000000030', 'light-gray-wool-beanie', 'Light Gray Beanie',
     'Light Gray Ribbed Wool Knit Beanie', 'HEADWEAR', 'BEANIES', 'LIGHT_GRAY', ARRAY['WOOL'], 'SOLID',
     ARRAY['COMFORTABLE', 'CASUAL'], NULL, NULL, NULL, NULL, NULL, 'COS', 'Wool Beanie', 73);

CREATE TABLE wardrobe.wardrobe_ai_photo_draft (
    id                   UUID           PRIMARY KEY,
    owner_account_id     UUID           NOT NULL,
    photo_upload_id      UUID           NOT NULL,
    bulk_import_item_id  UUID           NULL,
    status               TEXT           NOT NULL,
    flag_label           TEXT           NULL,
    match_confidence     NUMERIC(4,3)   NOT NULL,
    proposed_category    TEXT           NOT NULL,
    proposed_subtype     TEXT           NULL,
    proposed_color       TEXT           NOT NULL,
    proposed_materials   TEXT[]         NOT NULL,
    proposed_pattern     TEXT           NULL,
    proposed_styles      TEXT[]         NOT NULL,
    proposed_fit         TEXT           NULL,
    proposed_neckline    TEXT           NULL,
    proposed_sleeve_length TEXT         NULL,
    proposed_length      TEXT           NULL,
    proposed_silhouette  TEXT           NULL,
    detected_tags        TEXT[]         NOT NULL,
    material_summary     TEXT           NOT NULL,
    selected             BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at           TIMESTAMPTZ    NOT NULL,
    updated_at           TIMESTAMPTZ    NOT NULL,

    CONSTRAINT ck_wardrobe_ai_photo_draft_status
        CHECK (status IN ('READY', 'FLAGGED', 'FAILED')),
    CONSTRAINT ck_wardrobe_ai_photo_draft_confidence
        CHECK (match_confidence >= 0 AND match_confidence <= 1)
);

CREATE INDEX ix_wardrobe_ai_photo_draft_owner_created
    ON wardrobe.wardrobe_ai_photo_draft (owner_account_id, created_at DESC, id DESC);

CREATE INDEX ix_wardrobe_ai_photo_draft_bulk_item
    ON wardrobe.wardrobe_ai_photo_draft (owner_account_id, bulk_import_item_id)
    WHERE bulk_import_item_id IS NOT NULL;
