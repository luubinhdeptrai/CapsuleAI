package com.capsuleai.personalcontext.adapter.out.persistence;

import com.capsuleai.personalcontext.application.ports.AppPreferencesRepository;
import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import com.capsuleai.personalcontext.domain.FitPreference;
import com.capsuleai.personalcontext.domain.TemperatureUnit;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link AppPreferencesRepository} (V16, schema personal_context). */
public final class JdbcAppPreferencesRepository implements AppPreferencesRepository {

    static final String SELECT_APP_PREFERENCES = """
            SELECT owner_account_id, temperature_unit, weather_aware_suggestions, morning_reminder,
                   morning_reminder_time, clothing_size, fit_preference, revision, created_at, updated_at
            FROM personal_context.personal_context_app_preferences
            WHERE owner_account_id = :ownerAccountId
            """;

    static final String CREATE_IF_ABSENT = """
            INSERT INTO personal_context.personal_context_app_preferences (
                owner_account_id, temperature_unit, weather_aware_suggestions, morning_reminder,
                morning_reminder_time, clothing_size, fit_preference, revision, created_at, updated_at)
            VALUES (:ownerAccountId, :temperatureUnit, :weatherAwareSuggestions, :morningReminder,
                    :morningReminderTime, :clothingSize, :fitPreference, :revision, :createdAt, :updatedAt)
            ON CONFLICT (owner_account_id) DO NOTHING
            """;

    static final String REVISE_IF_CURRENT_AT = """
            UPDATE personal_context.personal_context_app_preferences
            SET temperature_unit = :temperatureUnit,
                weather_aware_suggestions = :weatherAwareSuggestions,
                morning_reminder = :morningReminder,
                morning_reminder_time = :morningReminderTime,
                clothing_size = :clothingSize,
                fit_preference = :fitPreference,
                revision = revision + 1,
                updated_at = :updatedAt
            WHERE owner_account_id = :ownerAccountId AND revision = :expectedRevision
            """;

    private final JdbcClient jdbcClient;

    public JdbcAppPreferencesRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<AppPreferencesProfile> find(UUID ownerAccountId) {
        return jdbcClient.sql(SELECT_APP_PREFERENCES)
                .param("ownerAccountId", ownerAccountId)
                .query((row, rowNumber) -> mapProfile(row))
                .optional();
    }

    @Override
    public boolean createIfAbsent(AppPreferencesProfile profile) {
        AppPreferences values = profile.values();
        return jdbcClient.sql(CREATE_IF_ABSENT)
                .param("ownerAccountId", profile.ownerAccountId())
                .param("temperatureUnit", values.temperatureUnit().name())
                .param("weatherAwareSuggestions", values.weatherAwareSuggestions())
                .param("morningReminder", values.morningReminder())
                .param("morningReminderTime", values.morningReminderTime())
                .param("clothingSize", values.clothingSize().orElse(null), Types.VARCHAR)
                .param("fitPreference", values.fitPreference().map(Enum::name).orElse(null), Types.VARCHAR)
                .param("revision", profile.revision())
                .param("createdAt", toDatabase(profile.createdAt()))
                .param("updatedAt", toDatabase(profile.updatedAt()))
                .update() == 1;
    }

    @Override
    public boolean reviseIfCurrentAt(UUID ownerAccountId, long expectedRevision, AppPreferences values,
                                     Instant updatedAt) {
        return jdbcClient.sql(REVISE_IF_CURRENT_AT)
                .param("ownerAccountId", ownerAccountId)
                .param("expectedRevision", expectedRevision)
                .param("temperatureUnit", values.temperatureUnit().name())
                .param("weatherAwareSuggestions", values.weatherAwareSuggestions())
                .param("morningReminder", values.morningReminder())
                .param("morningReminderTime", values.morningReminderTime())
                .param("clothingSize", values.clothingSize().orElse(null), Types.VARCHAR)
                .param("fitPreference", values.fitPreference().map(Enum::name).orElse(null), Types.VARCHAR)
                .param("updatedAt", toDatabase(updatedAt))
                .update() == 1;
    }

    private static AppPreferencesProfile mapProfile(ResultSet row) throws SQLException {
        String temperatureUnitCode = row.getString("temperature_unit");
        TemperatureUnit temperatureUnit = TemperatureUnit.fromCode(temperatureUnitCode)
                .orElseThrow(() -> new IllegalStateException("Stored temperature unit is unknown"));
        Optional<FitPreference> fitPreference = Optional.ofNullable(row.getString("fit_preference"))
                .map(code -> FitPreference.fromCode(code)
                        .orElseThrow(() -> new IllegalStateException("Stored fit preference is unknown")));
        AppPreferences values = new AppPreferences(
                temperatureUnit,
                row.getBoolean("weather_aware_suggestions"),
                row.getBoolean("morning_reminder"),
                row.getString("morning_reminder_time"),
                Optional.ofNullable(row.getString("clothing_size")),
                fitPreference);
        return new AppPreferencesProfile(
                row.getObject("owner_account_id", UUID.class),
                values,
                row.getLong("revision"),
                row.getObject("created_at", OffsetDateTime.class).toInstant(),
                row.getObject("updated_at", OffsetDateTime.class).toInstant());
    }

    private static OffsetDateTime toDatabase(Instant instant) {
        return instant.atOffset(ZoneOffset.UTC);
    }
}
