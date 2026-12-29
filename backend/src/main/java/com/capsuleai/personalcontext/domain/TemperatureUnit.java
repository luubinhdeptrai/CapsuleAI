package com.capsuleai.personalcontext.domain;

import java.util.Arrays;
import java.util.Optional;

/** Display temperature unit for weather-aware advice and views. */
public enum TemperatureUnit {
    CELSIUS,
    FAHRENHEIT;

    public static Optional<TemperatureUnit> fromCode(String code) {
        return code == null ? Optional.empty() : Arrays.stream(values())
                .filter(value -> value.name().equals(code))
                .findFirst();
    }
}
