package com.capsuleai.personalcontext.domain;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AppPreferencesTest {

    @Test
    void defaultsMatchContract() {
        AppPreferences defaults = AppPreferences.defaults();
        assertThat(defaults.temperatureUnit()).isEqualTo(TemperatureUnit.CELSIUS);
        assertThat(defaults.weatherAwareSuggestions()).isTrue();
        assertThat(defaults.morningReminder()).isFalse();
        assertThat(defaults.morningReminderTime()).isEqualTo("08:00");
        assertThat(defaults.clothingSize()).isEmpty();
        assertThat(defaults.fitPreference()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"00:00", "07:30", "08:00", "12:59", "23:59"})
    void acceptsValid24HourTimes(String time) {
        assertThat(AppPreferences.isValidReminderTime(time)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"24:00", "8:00", "08:60", "-1:00", "08:0", "invalid", ""})
    void rejectsInvalidTimes(String time) {
        assertThat(AppPreferences.isValidReminderTime(time)).isFalse();
        assertThatThrownBy(() -> new AppPreferences(
                TemperatureUnit.CELSIUS, true, false, time, Optional.empty(), Optional.empty()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void trimsClothingSizeAndRejectsBlankOrTooLong() {
        AppPreferences prefs = new AppPreferences(
                TemperatureUnit.FAHRENHEIT, false, true, "07:15", Optional.of("  M  "),
                Optional.of(FitPreference.REGULAR));
        assertThat(prefs.clothingSize()).contains("M");

        assertThat(AppPreferences.isValidClothingSize("   ")).isFalse();
        assertThat(AppPreferences.isValidClothingSize("x".repeat(33))).isFalse();
        assertThat(AppPreferences.isValidClothingSize("x".repeat(32))).isTrue();
    }
}
