package com.capsuleai.personalcontext.domain;

import java.util.Arrays;
import java.util.Optional;

/** Optional self-declared garment fit preference. */
public enum FitPreference {
    SLIM,
    REGULAR,
    LOOSE,
    OVERSIZED;

    public static Optional<FitPreference> fromCode(String code) {
        return code == null ? Optional.empty() : Arrays.stream(values())
                .filter(value -> value.name().equals(code))
                .findFirst();
    }
}
