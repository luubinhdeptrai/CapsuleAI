package com.capsuleai.personalcontext.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/** An account's persisted app preferences with its own optimistic-locking revision line. */
public record AppPreferencesProfile(
        UUID ownerAccountId,
        AppPreferences values,
        long revision,
        Instant createdAt,
        Instant updatedAt) {

    public AppPreferencesProfile {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(updatedAt, "updatedAt");
        if (revision < 1) {
            throw new IllegalArgumentException("A revision starts at 1");
        }
        if (updatedAt.isBefore(createdAt)) {
            throw new IllegalArgumentException("updatedAt must not precede createdAt");
        }
    }

    public static AppPreferencesProfile firstDeclaration(UUID ownerAccountId, AppPreferences values, Instant now) {
        return new AppPreferencesProfile(ownerAccountId, values, 1L, now, now);
    }

    public AppPreferencesProfile revisedTo(AppPreferences revisedValues, Instant now) {
        Instant timestamp = now.isBefore(updatedAt) ? updatedAt : now;
        return new AppPreferencesProfile(ownerAccountId, revisedValues, revision + 1, createdAt, timestamp);
    }
}
