package com.capsuleai.personalcontext.application;

import java.util.Objects;

/** One geocoding search candidate returned by {@link SearchLocationsService}. */
public record LocationCandidate(String label, String city, String country, double latitude, double longitude) {

    public LocationCandidate {
        Objects.requireNonNull(label, "label");
        Objects.requireNonNull(city, "city");
        Objects.requireNonNull(country, "country");
    }
}
