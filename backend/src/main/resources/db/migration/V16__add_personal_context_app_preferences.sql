-- Personal Context app preferences (display units, weather-aware toggle, morning reminder, sizing hints).
-- Separate from declared style preferences (V11), optional context (V13), and location (V14), with its own
-- optimistic-locking revision line.
--
-- Owner: Personal Context. Every object below is in the personal_context schema (AR-01); owner_account_id
-- is the authenticated Identity account id with no foreign key into Identity (ADA-016, AR-04).
CREATE TABLE personal_context.personal_context_app_preferences (
    owner_account_id          UUID        PRIMARY KEY,
    temperature_unit          TEXT        NOT NULL,
    weather_aware_suggestions BOOLEAN     NOT NULL,
    morning_reminder          BOOLEAN     NOT NULL,
    morning_reminder_time     TEXT        NOT NULL,
    clothing_size             TEXT        NULL,
    fit_preference            TEXT        NULL,
    revision                  BIGINT      NOT NULL,
    created_at                TIMESTAMPTZ NOT NULL,
    updated_at                TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_personal_context_app_preferences_temperature_unit
        CHECK (temperature_unit IN ('CELSIUS', 'FAHRENHEIT')),
    CONSTRAINT ck_personal_context_app_preferences_morning_reminder_time
        CHECK (morning_reminder_time ~ '^([01][0-9]|2[0-3]):[0-5][0-9]$'),
    CONSTRAINT ck_personal_context_app_preferences_fit_preference
        CHECK (fit_preference IS NULL OR fit_preference IN ('SLIM', 'REGULAR', 'LOOSE', 'OVERSIZED')),
    CONSTRAINT ck_personal_context_app_preferences_revision
        CHECK (revision >= 1),
    CONSTRAINT ck_personal_context_app_preferences_updated_after_created
        CHECK (updated_at >= created_at)
);
