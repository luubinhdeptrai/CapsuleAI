package com.capsuleai.personalcontext.application;

import java.util.Objects;

/** Presence-aware changes submitted to PATCH /api/v1/personal-context/app-preferences. */
public record AppPreferencesChanges(
        ValueChange<String> temperatureUnit,
        ValueChange<Boolean> weatherAwareSuggestions,
        ValueChange<Boolean> morningReminder,
        ValueChange<String> morningReminderTime,
        ValueChange<String> clothingSize,
        ValueChange<String> fitPreference) {

    public AppPreferencesChanges {
        Objects.requireNonNull(temperatureUnit, "temperatureUnit");
        Objects.requireNonNull(weatherAwareSuggestions, "weatherAwareSuggestions");
        Objects.requireNonNull(morningReminder, "morningReminder");
        Objects.requireNonNull(morningReminderTime, "morningReminderTime");
        Objects.requireNonNull(clothingSize, "clothingSize");
        Objects.requireNonNull(fitPreference, "fitPreference");
    }
}
