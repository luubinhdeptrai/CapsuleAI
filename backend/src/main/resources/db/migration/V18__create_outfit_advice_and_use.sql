-- Outfit Advice and Use schema (AR-01 to AR-04).
-- Owns user-created outfits, feedback, saved looks, recorded wear events with immutable garment snapshots,
-- try-on previews, and stylist chat messages. No foreign keys cross into other schemas; owner_account_id and
-- garment_id are plain identifiers pointing to Identity and Wardrobe respectively.
CREATE SCHEMA IF NOT EXISTS outfit_advice_and_use;

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_outfit (
    id               UUID        PRIMARY KEY,
    owner_account_id UUID        NOT NULL,
    title            TEXT        NOT NULL,
    context_label    TEXT        NOT NULL,
    summary          TEXT        NOT NULL,
    origin           TEXT        NOT NULL,
    match_score      INTEGER     NOT NULL,
    created_at       TIMESTAMPTZ NOT NULL,
    updated_at       TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_outfit_advice_and_use_outfit_origin
        CHECK (origin IN ('USER_CREATED', 'GENERATED_SNAPSHOT')),
    CONSTRAINT ck_outfit_advice_and_use_outfit_match_score
        CHECK (match_score BETWEEN 0 AND 100),
    CONSTRAINT ck_outfit_advice_and_use_outfit_updated_after_created
        CHECK (updated_at >= created_at)
);

CREATE INDEX ix_outfit_advice_and_use_outfit_owner
    ON outfit_advice_and_use.outfit_advice_and_use_outfit (owner_account_id, created_at DESC);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_outfit_garment (
    outfit_id         UUID     NOT NULL
        REFERENCES outfit_advice_and_use.outfit_advice_and_use_outfit (id) ON DELETE CASCADE,
    garment_id        UUID     NOT NULL,
    slot_role         TEXT     NOT NULL,
    display_order     SMALLINT NOT NULL,
    snapshot_name     TEXT     NOT NULL,
    snapshot_category TEXT     NOT NULL,
    snapshot_color    TEXT     NOT NULL,
    snapshot_brand    TEXT     NULL,

    CONSTRAINT pk_outfit_advice_and_use_outfit_garment PRIMARY KEY (outfit_id, garment_id)
);

CREATE INDEX ix_outfit_advice_and_use_outfit_garment_garment
    ON outfit_advice_and_use.outfit_advice_and_use_outfit_garment (garment_id);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_feedback (
    owner_account_id UUID        NOT NULL,
    outfit_key       TEXT        NOT NULL,
    sentiment        TEXT        NOT NULL,
    created_at       TIMESTAMPTZ NOT NULL,
    updated_at       TIMESTAMPTZ NOT NULL,

    CONSTRAINT pk_outfit_advice_and_use_feedback PRIMARY KEY (owner_account_id, outfit_key),
    CONSTRAINT ck_outfit_advice_and_use_feedback_sentiment
        CHECK (sentiment IN ('LIKE', 'DISLIKE')),
    CONSTRAINT ck_outfit_advice_and_use_feedback_updated_after_created
        CHECK (updated_at >= created_at)
);

CREATE INDEX ix_outfit_advice_and_use_feedback_owner
    ON outfit_advice_and_use.outfit_advice_and_use_feedback (owner_account_id);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_saved_look (
    owner_account_id UUID        NOT NULL,
    outfit_key       TEXT        NOT NULL,
    title            TEXT        NOT NULL,
    context_label    TEXT        NOT NULL,
    garment_ids      UUID[]      NOT NULL,
    saved_at         TIMESTAMPTZ NOT NULL,

    CONSTRAINT pk_outfit_advice_and_use_saved_look PRIMARY KEY (owner_account_id, outfit_key)
);

CREATE INDEX ix_outfit_advice_and_use_saved_look_owner
    ON outfit_advice_and_use.outfit_advice_and_use_saved_look (owner_account_id, saved_at DESC);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_wear_event (
    id               UUID        PRIMARY KEY,
    owner_account_id UUID        NOT NULL,
    outfit_id        UUID        NULL,
    outfit_title     TEXT        NOT NULL,
    worn_on          DATE        NOT NULL,
    created_at       TIMESTAMPTZ NOT NULL,
    updated_at       TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_outfit_advice_and_use_wear_event_updated_after_created
        CHECK (updated_at >= created_at)
);

CREATE INDEX ix_outfit_advice_and_use_wear_event_owner
    ON outfit_advice_and_use.outfit_advice_and_use_wear_event (owner_account_id, worn_on DESC, created_at DESC);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_wear_garment (
    wear_event_id     UUID NOT NULL
        REFERENCES outfit_advice_and_use.outfit_advice_and_use_wear_event (id) ON DELETE CASCADE,
    garment_id        UUID NOT NULL,
    snapshot_name     TEXT NOT NULL,
    snapshot_category TEXT NOT NULL,
    snapshot_color    TEXT NOT NULL,

    CONSTRAINT pk_outfit_advice_and_use_wear_garment PRIMARY KEY (wear_event_id, garment_id)
);

CREATE INDEX ix_outfit_advice_and_use_wear_garment_garment
    ON outfit_advice_and_use.outfit_advice_and_use_wear_garment (garment_id);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_try_on_preview (
    id               UUID        PRIMARY KEY,
    owner_account_id UUID        NOT NULL,
    outfit_id        TEXT        NOT NULL,
    model_preset     TEXT        NOT NULL,
    status           TEXT        NOT NULL,
    summary          TEXT        NOT NULL,
    garment_ids      UUID[]      NOT NULL,
    created_at       TIMESTAMPTZ NOT NULL
);

CREATE INDEX ix_outfit_advice_and_use_try_on_preview_owner
    ON outfit_advice_and_use.outfit_advice_and_use_try_on_preview (owner_account_id, created_at DESC);

CREATE TABLE outfit_advice_and_use.outfit_advice_and_use_chat_message (
    id               UUID        PRIMARY KEY,
    owner_account_id UUID        NOT NULL,
    role             TEXT        NOT NULL,
    message_text     TEXT        NOT NULL,
    created_at       TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_outfit_advice_and_use_chat_message_role
        CHECK (role IN ('USER', 'ASSISTANT'))
);

CREATE INDEX ix_outfit_advice_and_use_chat_message_owner
    ON outfit_advice_and_use.outfit_advice_and_use_chat_message (owner_account_id, created_at ASC, id ASC);
