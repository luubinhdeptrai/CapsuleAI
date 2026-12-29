package com.capsuleai.personalcontext.domain;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * The user's app preferences (display units, weather-aware toggle, morning reminder, optional sizing hints).
 * Pure value object with defaults when nothing has been saved yet.
 */
public record AppPreferences(
        TemperatureUnit temperatureUnit,
        boolean weatherAwareSuggestions,
        boolean morningReminder,
        String morningReminderTime,
        Optional<String> clothingSize,
        Optional<FitPreference> fitPreference) {

    public static final TemperatureUnit DEFAULT_TEMPERATURE_UNIT = TemperatureUnit.CELSIUS;
    public static final boolean DEFAULT_WEATHER_AWARE_SUGGESTIONS = true;
    public static final boolean DEFAULT_MORNING_REMINDER = false;
    public static final String DEFAULT_MORNING_REMINDER_TIME = "08:00";
    public static final int MAX_CLOTHING_SIZE_LENGTH = 32;

    private static final Pattern TIME_PATTERN = Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$");

    public AppPreferences {
        Objects.requireNonNull(temperatureUnit, "temperatureUnit");
        Objects.requireNonNull(morningReminderTime, "morningReminderTime");
        Objects.requireNonNull(clothingSize, "clothingSize");
        Objects.requireNonNull(fitPreference, "fitPreference");
        if (!isValidReminderTime(morningReminderTime)) {
            throw new IllegalArgumentException("morningReminderTime must match HH:mm (24-hour)");
        }
        clothingSize = clothingSize.map(String::trim);
        if (clothingSize.isPresent() && !isValidClothingSize(clothingSize.get())) {
            throw new IllegalArgumentException("clothingSize must be 1.." + MAX_CLOTHING_SIZE_LENGTH + " characters");
        }
    }

    public static AppPreferences defaults() {
        return new AppPreferences(
                DEFAULT_TEMPERATURE_UNIT,
                DEFAULT_WEATHER_AWARE_SUGGESTIONS,
                DEFAULT_MORNING_REMINDER,
                DEFAULT_MORNING_REMINDER_TIME,
                Optional.empty(),
                Optional.empty());
    }

    public static boolean isValidReminderTime(String value) {
        return value != null && TIME_PATTERN.matcher(value).matches();
    }

    public static boolean isValidClothingSize(String value) {
        if (value == null) {
            return false;
        }
        String trimmed = value.trim();
        return !trimmed.isEmpty() && trimmed.length() <= MAX_CLOTHING_SIZE_LENGTH;
    }
}
