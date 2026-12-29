-- Demo data for the Community feed: mock users, the outfits they shared, and likes between them.
-- For local and test databases only. README.md, "Fill the Community feed", has the commands.
--
--   * Safe to run again: every row has a fixed id and existing rows are left alone.
--   * The mock accounts cannot be signed in to: their password hash matches no password.
--   * The mock users own no garments. The feed shows an outfit's own snapshot, never its creator's
--     wardrobe, so the garment ids below belong to nothing else.
--   * Each colour + subtype pair is one the mobile app has an illustration for.
--
-- To remove everything again:
--   DELETE FROM outfit_advice_and_use.outfit_advice_and_use_feedback WHERE outfit_key LIKE '5eed0002-%';
--   DELETE FROM outfit_advice_and_use.outfit_advice_and_use_saved_look WHERE outfit_key LIKE '5eed0002-%';
--   DELETE FROM outfit_advice_and_use.outfit_advice_and_use_outfit WHERE id::text LIKE '5eed0002-%';
--   DELETE FROM identity.identity_account WHERE email LIKE '%@seed.capsuleai.local';

BEGIN;

CREATE TEMPORARY TABLE seed_user (no INT PRIMARY KEY, id UUID, slug TEXT, display_name TEXT) ON COMMIT DROP;
INSERT INTO seed_user (no, slug, display_name) VALUES
    (1, 'linh.tran', 'Linh Trần'),
    (2, 'minh.pham', 'Minh Phạm'),
    (3, 'sofia.rossi', 'Sofia Rossi'),
    (4, 'kenji.mori', 'Kenji Mori'),
    (5, 'amara.okafor', 'Amara Okafor'),
    (6, 'noah.berg', 'Noah Berg'),
    (7, 'thao.nguyen', 'Thảo Nguyễn'),
    (8, 'elena.costa', 'Elena Costa');
UPDATE seed_user SET id = ('5eed0001-0000-4000-8000-' || lpad(no::text, 12, '0'))::uuid;

CREATE TEMPORARY TABLE seed_piece (
    no INT PRIMARY KEY, code TEXT UNIQUE, slot TEXT, category TEXT, subtype TEXT, color TEXT, name TEXT
) ON COMMIT DROP;
INSERT INTO seed_piece VALUES
    ( 1, 'navy-tee',        'TOP',       'TOPS',              'T_SHIRTS',             'NAVY',        'Navy Oversized Tee'),
    ( 2, 'navy-shirt',      'TOP',       'TOPS',              'SHIRTS',               'NAVY',        'Navy Oxford Shirt'),
    ( 3, 'cream-shirt',     'TOP',       'TOPS',              'SHIRTS',               'IVORY',       'Cream Linen Shirt'),
    ( 4, 'lavender-shirt',  'TOP',       'TOPS',              'SHIRTS',               'LAVENDER',    'Lavender Poplin Shirt'),
    ( 5, 'flannel-shirt',   'TOP',       'TOPS',              'SHIRTS',               'RED',         'Checked Flannel Shirt'),
    ( 6, 'breton-top',      'TOP',       'TOPS',              'LONG_SLEEVE_T_SHIRTS', 'WHITE',       'Striped Breton Top'),
    ( 7, 'burgundy-blouse', 'TOP',       'TOPS',              'BLOUSES',              'BURGUNDY',    'Burgundy Silk Blouse'),
    ( 8, 'sage-sweater',    'TOP',       'TOPS',              'SWEATERS',             'LIGHT_GREEN', 'Sage Knit Sweater'),
    ( 9, 'grey-sweater',    'TOP',       'TOPS',              'SWEATERS',             'LIGHT_GRAY',  'Grey Knit Sweater'),
    (10, 'blue-jeans',      'BOTTOM',    'PANTS',             'JEANS',                'BLUE',        'Straight Blue Jeans'),
    (11, 'grey-trousers',   'BOTTOM',    'PANTS',             'TROUSERS',             'DARK_GRAY',   'Charcoal Wool Trousers'),
    (12, 'cream-trousers',  'BOTTOM',    'PANTS',             'TROUSERS',             'IVORY',       'Cream Pleated Trousers'),
    (13, 'coral-trousers',  'BOTTOM',    'PANTS',             'TROUSERS',             'CORAL',       'Coral Corduroy Trousers'),
    (14, 'black-leggings',  'BOTTOM',    'PANTS',             'LEGGINGS',             'BLACK',       'Black Leggings'),
    (15, 'black-midi',      'BOTTOM',    'SKIRTS',            'MIDI_SKIRTS',          'BLACK',       'Black Satin Midi Skirt'),
    (16, 'polka-midi',      'BOTTOM',    'SKIRTS',            'MIDI_SKIRTS',          'NAVY',        'Polka-Dot Tea Skirt'),
    (17, 'tennis-skirt',    'BOTTOM',    'SKIRTS',            'MINI_SKIRTS',          'WHITE',       'Pleated Tennis Skirt'),
    (18, 'slip-dress',      'DRESS',     'DRESSES_JUMPSUITS', 'PARTY_DRESS',          'BLACK',       'Black Slip Dress'),
    (19, 'shirt-dress',     'DRESS',     'DRESSES_JUMPSUITS', 'SHIRT_DRESS',          'OLIVE',       'Olive Shirt Dress'),
    (20, 'trench',          'OUTERWEAR', 'OUTERWEAR',         'TRENCH_COATS',         'BEIGE',       'Beige Trench Coat'),
    (21, 'field-jacket',    'OUTERWEAR', 'OUTERWEAR',         'FIELD_JACKETS',        'OLIVE',       'Olive Field Jacket'),
    (22, 'light-trucker',   'OUTERWEAR', 'OUTERWEAR',         'TRUCKER_JACKETS',      'BLUE',        'Light Denim Trucker'),
    (23, 'dark-trucker',    'OUTERWEAR', 'OUTERWEAR',         'TRUCKER_JACKETS',      'NAVY',        'Selvedge Denim Jacket'),
    (24, 'puffer-vest',     'OUTERWEAR', 'OUTERWEAR',         'VESTS',                'NAVY',        'Navy Puffer Vest'),
    (25, 'white-sneakers',  'SHOES',     'SHOES',             'SNEAKERS',             'WHITE',       'White Leather Sneakers'),
    (26, 'black-sneakers',  'SHOES',     'SHOES',             'SLIP_ONS',             'BLACK',       'Black Slip-On Sneakers'),
    (27, 'tan-boots',       'SHOES',     'SHOES',             'BOOTS',                'CAMEL',       'Tan Ankle Boots'),
    (28, 'canvas-tote',     'BAG',       'BAGS',              'TOTE',                 'IVORY',       'Canvas Tote'),
    (29, 'crossbody',       'BAG',       'BAGS',              'CROSSBODY',            'BLACK',       'Leather Crossbody'),
    (30, 'navy-cap',        'HEADWEAR',  'HEADWEAR',          'CAP',                  'NAVY',        'Navy Cap'),
    (31, 'cream-beanie',    'HEADWEAR',  'HEADWEAR',          'BEANIES',              'IVORY',       'Cream Beanie'),
    (32, 'camel-fedora',    'HEADWEAR',  'HEADWEAR',          'FEDORAS',              'CAMEL',       'Camel Fedora');

-- "no" is also the feed order: outfit 1 is the newest.
CREATE TEMPORARY TABLE seed_outfit (
    no INT PRIMARY KEY, id UUID, user_no INT, context TEXT, score INT, title TEXT, pieces TEXT[]
) ON COMMIT DROP;
INSERT INTO seed_outfit (no, user_no, context, score, title, pieces) VALUES
    ( 1, 1, 'Weekend',    92, 'Sunday market run',      '{breton-top,blue-jeans,trench,white-sneakers,canvas-tote}'),
    ( 2, 4, 'Office',     90, 'Quiet Monday',           '{navy-shirt,grey-trousers,black-sneakers,crossbody}'),
    ( 3, 5, 'Evening',    94, 'Dinner after dark',      '{slip-dress,dark-trucker,tan-boots,crossbody}'),
    ( 4, 6, 'Casual',     86, 'Flannel season',         '{flannel-shirt,blue-jeans,tan-boots,cream-beanie}'),
    ( 5, 3, 'Office',     91, 'Soft tailoring',         '{lavender-shirt,cream-trousers,white-sneakers,canvas-tote}'),
    ( 6, 7, 'Weekend',    89, 'Garden café',            '{cream-shirt,polka-midi,tan-boots,camel-fedora}'),
    ( 7, 2, 'Athleisure', 84, 'Morning laps',           '{navy-tee,black-leggings,white-sneakers,navy-cap}'),
    ( 8, 8, 'Casual',     88, 'Olive on olive',         '{shirt-dress,field-jacket,tan-boots}'),
    ( 9, 1, 'Office',     90, 'Burgundy meeting',       '{burgundy-blouse,grey-trousers,tan-boots,crossbody}'),
    (10, 6, 'Weekend',    87, 'Cabin weekend',          '{grey-sweater,blue-jeans,puffer-vest,tan-boots,cream-beanie}'),
    (11, 5, 'Casual',     85, 'Coral pop',              '{breton-top,coral-trousers,white-sneakers}'),
    (12, 3, 'Evening',    93, 'Gallery opening',        '{burgundy-blouse,black-midi,tan-boots,crossbody}'),
    (13, 4, 'Casual',     88, 'Double denim',           '{navy-tee,blue-jeans,light-trucker,white-sneakers}'),
    (14, 7, 'Athleisure', 86, 'Court side',             '{cream-shirt,tennis-skirt,white-sneakers,navy-cap}'),
    (15, 8, 'Office',     89, 'Sage and charcoal',      '{sage-sweater,grey-trousers,black-sneakers,canvas-tote}'),
    (16, 2, 'Weekend',    87, 'Field day',              '{navy-tee,cream-trousers,field-jacket,tan-boots}'),
    (17, 1, 'Casual',     90, 'Rainy commute',          '{grey-sweater,black-leggings,trench,black-sneakers,crossbody}'),
    (18, 5, 'Weekend',    91, 'Picnic dots',            '{breton-top,polka-midi,white-sneakers,canvas-tote}'),
    (19, 3, 'Casual',     88, 'Gelato walk',            '{shirt-dress,white-sneakers,canvas-tote,camel-fedora}'),
    (20, 6, 'Office',     86, 'Studio uniform',         '{navy-shirt,cream-trousers,dark-trucker,black-sneakers}'),
    (21, 8, 'Evening',    92, 'Late train home',        '{slip-dress,trench,black-sneakers,crossbody}'),
    (22, 4, 'Weekend',    85, 'Record shopping',        '{flannel-shirt,grey-trousers,light-trucker,black-sneakers}'),
    (23, 7, 'Casual',     89, 'Sage mornings',          '{sage-sweater,blue-jeans,white-sneakers,canvas-tote}'),
    (24, 2, 'Office',     88, 'Lavender Friday',        '{lavender-shirt,grey-trousers,trench,tan-boots}'),
    (25, 1, 'Evening',    91, 'Rooftop evening',        '{lavender-shirt,black-midi,dark-trucker,tan-boots}'),
    (26, 6, 'Athleisure', 83, 'Cold start',             '{grey-sweater,black-leggings,puffer-vest,white-sneakers,cream-beanie}'),
    (27, 5, 'Office',     90, 'Cream and burgundy',     '{burgundy-blouse,cream-trousers,trench,tan-boots}'),
    (28, 3, 'Weekend',    87, 'Harbour stroll',         '{navy-shirt,tennis-skirt,white-sneakers,crossbody}');
UPDATE seed_outfit SET id = ('5eed0002-0000-4000-8000-' || lpad(no::text, 12, '0'))::uuid;

INSERT INTO identity.identity_account (id, email, password_hash, display_name, created_at)
SELECT id,
       slug || '@seed.capsuleai.local',
       -- A well-formed hash that no password produces: signing in fails like any wrong password.
       '{pbkdf2-sha256-v1}' || repeat('0', 96),
       display_name,
       now() - interval '90 days'
FROM seed_user
ON CONFLICT DO NOTHING;

INSERT INTO outfit_advice_and_use.outfit_advice_and_use_outfit (
    id, owner_account_id, title, context_label, summary, origin, match_score, created_at, updated_at, shared_at)
SELECT o.id, u.id, o.title, o.context, o.context || ' outfit.', 'USER_CREATED', o.score,
       shared.at, shared.at, shared.at
FROM seed_outfit o
JOIN seed_user u ON u.no = o.user_no
CROSS JOIN LATERAL (SELECT now() - o.no * interval '7 hours' AS at) shared
ON CONFLICT DO NOTHING;

INSERT INTO outfit_advice_and_use.outfit_advice_and_use_outfit_garment (
    outfit_id, garment_id, slot_role, display_order,
    snapshot_name, snapshot_category, snapshot_subtype, snapshot_color, snapshot_brand)
SELECT o.id,
       -- The same user wearing the same piece twice is the same garment.
       ('5eed0003-0000-4000-8' || lpad(o.user_no::text, 3, '0') || '-' || lpad(p.no::text, 12, '0'))::uuid,
       p.slot, worn.position, p.name, p.category, p.subtype, p.color, NULL
FROM seed_outfit o
CROSS JOIN LATERAL unnest(o.pieces) WITH ORDINALITY AS worn(code, position)
-- LEFT JOIN, so that a misspelled piece fails on a NOT NULL column instead of silently disappearing.
LEFT JOIN seed_piece p ON p.code = worn.code
ON CONFLICT DO NOTHING;

-- Between one and seven likes per outfit, never from its creator.
INSERT INTO outfit_advice_and_use.outfit_advice_and_use_feedback (
    owner_account_id, outfit_key, sentiment, created_at, updated_at)
SELECT u.id, o.id::text, 'LIKE', now(), now()
FROM seed_outfit o
JOIN seed_user u ON u.no <> o.user_no AND (u.no * 3 + o.no * 5) % 8 <= o.no * 3 % 7
ON CONFLICT DO NOTHING;

COMMIT;
