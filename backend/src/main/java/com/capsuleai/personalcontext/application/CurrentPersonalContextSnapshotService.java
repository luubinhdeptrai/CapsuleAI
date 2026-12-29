package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import com.capsuleai.personalcontext.application.ports.AppPreferencesRepository;
import com.capsuleai.personalcontext.application.ports.LocationRepository;
import com.capsuleai.personalcontext.application.ports.OptionalContextRepository;
import com.capsuleai.personalcontext.application.ports.PreferenceProfileRepository;
import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import com.capsuleai.personalcontext.domain.LocationProfile;
import com.capsuleai.personalcontext.domain.LocationSelection;
import com.capsuleai.personalcontext.domain.OptionalContextProfile;
import com.capsuleai.personalcontext.domain.PreferenceProfile;
import com.capsuleai.personalcontext.domain.WeatherReading;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Implements {@link CurrentPersonalContextSnapshot} by assembling all Personal Context slices read-only. */
public final class CurrentPersonalContextSnapshotService implements CurrentPersonalContextSnapshot {

    private final PreferenceProfileRepository preferences;
    private final OptionalContextRepository optionalContext;
    private final LocationRepository locations;
    private final EnvironmentalContextService environmentalContext;
    private final AppPreferencesRepository appPreferences;
    private final String weatherAttribution;

    public CurrentPersonalContextSnapshotService(PreferenceProfileRepository preferences,
                                                 OptionalContextRepository optionalContext,
                                                 LocationRepository locations,
                                                 EnvironmentalContextService environmentalContext,
                                                 AppPreferencesRepository appPreferences,
                                                 String weatherAttribution) {
        this.preferences = Objects.requireNonNull(preferences, "preferences");
        this.optionalContext = Objects.requireNonNull(optionalContext, "optionalContext");
        this.locations = Objects.requireNonNull(locations, "locations");
        this.environmentalContext = Objects.requireNonNull(environmentalContext, "environmentalContext");
        this.appPreferences = Objects.requireNonNull(appPreferences, "appPreferences");
        this.weatherAttribution = Objects.requireNonNull(weatherAttribution, "weatherAttribution");
    }

    @Override
    public PersonalContextSnapshot findSnapshot(UUID accountId) {
        Objects.requireNonNull(accountId, "accountId");

        Set<String> styleCodes = new LinkedHashSet<>();
        Map<String, Integer> needPriorities = new LinkedHashMap<>();
        Optional<PreferenceProfile> preferenceProfile = preferences.find(accountId);
        if (preferenceProfile.isPresent()) {
            preferenceProfile.get().preferences().styles().forEach(style -> styleCodes.add(style.name()));
            preferenceProfile.get().preferences().commonNeeds()
                    .forEach((need, priority) -> needPriorities.put(need.name(), priority.weight()));
        }

        Optional<OptionalContextProfile> optional = optionalContext.find(accountId);
        String genderContext = optional.flatMap(profile -> profile.values().genderContext()).map(Enum::name).orElse(null);
        String bodyShape = optional.flatMap(profile -> profile.values().bodyShape()).map(Enum::name).orElse(null);

        Optional<LocationProfile> location = locations.find(accountId);
        String locationLabel = location.flatMap(LocationProfile::selection)
                .flatMap(LocationSelection::label)
                .orElse(null);

        EnvironmentalContext environment = environmentalContext.currentFor(accountId, location);
        String weatherStatus;
        String weatherCondition = null;
        Double temperatureCelsius = null;
        Double apparentTemperatureCelsius = null;
        Integer humidityPercent = null;
        Double precipitationMm = null;
        Double windSpeedKmh = null;
        String attribution = null;
        switch (environment) {
            case EnvironmentalContext.NoSelection ignored -> weatherStatus = "NO_SELECTION";
            case EnvironmentalContext.Unavailable ignored -> weatherStatus = "UNAVAILABLE";
            case EnvironmentalContext.Current current -> {
                WeatherReading reading = current.reading();
                weatherStatus = "CURRENT";
                weatherCondition = reading.condition().name();
                temperatureCelsius = toDouble(reading.temperatureCelsius());
                apparentTemperatureCelsius = reading.apparentTemperatureCelsius().map(BigDecimal::doubleValue).orElse(null);
                humidityPercent = reading.relativeHumidityPercent().orElse(null);
                precipitationMm = reading.precipitationMillimetres().map(BigDecimal::doubleValue).orElse(null);
                windSpeedKmh = reading.windSpeedKilometresPerHour().map(BigDecimal::doubleValue).orElse(null);
                attribution = weatherAttribution;
            }
        }

        AppPreferences app = appPreferences.find(accountId)
                .map(AppPreferencesProfile::values)
                .orElseGet(AppPreferences::defaults);

        return new PersonalContextSnapshot(
                styleCodes,
                needPriorities,
                genderContext,
                bodyShape,
                locationLabel,
                weatherStatus,
                weatherCondition,
                temperatureCelsius,
                apparentTemperatureCelsius,
                humidityPercent,
                precipitationMm,
                windSpeedKmh,
                attribution,
                app.temperatureUnit().name(),
                app.weatherAwareSuggestions(),
                app.morningReminder(),
                app.morningReminderTime(),
                app.clothingSize().orElse(null),
                app.fitPreference().map(Enum::name).orElse(null));
    }

    private static Double toDouble(BigDecimal value) {
        return value == null ? null : value.doubleValue();
    }
}
