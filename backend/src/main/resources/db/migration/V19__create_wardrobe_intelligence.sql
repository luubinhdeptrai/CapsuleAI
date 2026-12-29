-- Wardrobe Intelligence schema (AR-01 to AR-04).
-- Owns user-specific capsule gap state (wishlisted / marked as owned).
-- No foreign keys cross into other schemas; owner_account_id is a plain identifier pointing to Identity.
CREATE SCHEMA IF NOT EXISTS wardrobe_intelligence;

CREATE TABLE wardrobe_intelligence.wardrobe_intelligence_gap_state (
    owner_account_id UUID        NOT NULL,
    gap_id           TEXT        NOT NULL,
    wishlisted       BOOLEAN     NOT NULL DEFAULT FALSE,
    owned_marked     BOOLEAN     NOT NULL DEFAULT FALSE,
    updated_at       TIMESTAMPTZ NOT NULL,

    CONSTRAINT pk_wardrobe_intelligence_gap_state PRIMARY KEY (owner_account_id, gap_id)
);

CREATE INDEX ix_wardrobe_intelligence_gap_state_owner
    ON wardrobe_intelligence.wardrobe_intelligence_gap_state (owner_account_id);
