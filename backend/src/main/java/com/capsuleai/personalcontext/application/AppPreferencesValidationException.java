package com.capsuleai.personalcontext.application;

import java.util.List;

/** One or more submitted app preference values were missing or invalid; nothing was changed. */
public final class AppPreferencesValidationException extends RuntimeException {

    private final List<PreferenceFieldViolation> violations;

    public AppPreferencesValidationException(List<PreferenceFieldViolation> violations) {
        super("App preferences validation failed");
        this.violations = List.copyOf(violations);
    }

    public List<PreferenceFieldViolation> violations() {
        return violations;
    }
}
