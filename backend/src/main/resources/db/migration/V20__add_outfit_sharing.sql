-- US-COM-001: the community feed of outfits that other users have shared.
-- An outfit is private until shared_at is set, so every outfit that exists when this migration
-- runs stays private (BRULE-COM-001). Clearing shared_at withdraws the outfit from the feed.
--
-- The feed shows only what this schema stores about an outfit. snapshot_subtype joins the other
-- snapshot columns so that a shared piece can be illustrated without reading its owner's wardrobe;
-- it is NULL for rows written before this migration and for garments without a subtype.
--
-- Owner: Outfit Advice and Use. This migration changes only the outfit_advice_and_use schema (AR-01).
ALTER TABLE outfit_advice_and_use.outfit_advice_and_use_outfit
    ADD COLUMN shared_at TIMESTAMPTZ NULL;

ALTER TABLE outfit_advice_and_use.outfit_advice_and_use_outfit
    ADD CONSTRAINT ck_outfit_advice_and_use_outfit_shared_by_a_user
        CHECK (shared_at IS NULL OR origin = 'USER_CREATED');

-- The feed, newest first, with the id as a stable tie-breaker for keyset pages.
CREATE INDEX ix_outfit_advice_and_use_outfit_shared
    ON outfit_advice_and_use.outfit_advice_and_use_outfit (shared_at DESC, id DESC)
    WHERE shared_at IS NOT NULL;

ALTER TABLE outfit_advice_and_use.outfit_advice_and_use_outfit_garment
    ADD COLUMN snapshot_subtype TEXT NULL;

-- Counting the likes of one shared outfit across all users.
CREATE INDEX ix_outfit_advice_and_use_feedback_like
    ON outfit_advice_and_use.outfit_advice_and_use_feedback (outfit_key)
    WHERE sentiment = 'LIKE';
