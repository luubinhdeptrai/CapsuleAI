package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import java.util.Objects;
import java.util.Optional;

public record AppPreferencesRevision(Optional<AppPreferencesProfile> profile, boolean changed) {

    public AppPreferencesRevision {
        Objects.requireNonNull(profile, "profile");
    }
}
