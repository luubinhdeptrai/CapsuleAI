package com.capsuleai.personalcontext.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Published Personal Context snapshot combining declared preferences, optional context,
 * location/weather state, and app preferences. Contains only JDK types.
 */
public record PersonalContextSnapshot(
        Set<String> styleCodes,
        Map<String, Integer> needPriorities,
        String genderContext,
        String bodyShape,
        String locationLabel,
        String weatherStatus,
        String weatherCondition,
        Double temperatureCelsius,
        Double apparentTemperatureCelsius,
        Integer humidityPercent,
        Double precipitationMm,
        Double windSpeedKmh,
        String weatherAttribution,
        String temperatureUnit,
        boolean weatherAwareSuggestions,
        boolean morningReminder,
        String morningReminderTime,
        String clothingSize,
        String fitPreference) {

    public PersonalContextSnapshot {
        styleCodes = Collections.unmodifiableSet(new LinkedHashSet<>(Objects.requireNonNull(styleCodes, "styleCodes")));
        needPriorities = Collections.unmodifiableMap(
                new LinkedHashMap<>(Objects.requireNonNull(needPriorities, "needPriorities")));
        Objects.requireNonNull(weatherStatus, "weatherStatus");
        Objects.requireNonNull(temperatureUnit, "temperatureUnit");
        Objects.requireNonNull(morningReminderTime, "morningReminderTime");
    }
}
