package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import java.util.Optional;

/**
 * The authenticated account's app preferences. Always returns defaults with {@code revision: null}
 * when nothing has ever been saved.
 */
public record AppPreferencesResponse(
        String temperatureUnit,
        boolean weatherAwareSuggestions,
        boolean morningReminder,
        String morningReminderTime,
        String clothingSize,
        String fitPreference,
        String revision) {

    static AppPreferencesResponse from(Optional<AppPreferencesProfile> profile) {
        AppPreferences values = profile.map(AppPreferencesProfile::values).orElseGet(AppPreferences::defaults);
        String revision = profile.map(record -> Long.toString(record.revision())).orElse(null);
        return new AppPreferencesResponse(
                values.temperatureUnit().name(),
                values.weatherAwareSuggestions(),
                values.morningReminder(),
                values.morningReminderTime(),
                values.clothingSize().orElse(null),
                values.fitPreference().map(Enum::name).orElse(null),
                revision);
    }
}
