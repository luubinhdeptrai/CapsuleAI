package com.capsuleai.wardrobeintelligence.application;

import java.util.List;

/** Thrown when request query or path parameters fail validation before any DB lookup. */
public final class InsightValidationException extends RuntimeException {

    private final List<InsightFieldViolation> violations;

    public InsightValidationException(List<InsightFieldViolation> violations) {
        super("Validation failed for wardrobe insights request.");
        this.violations = List.copyOf(violations);
    }

    public List<InsightFieldViolation> violations() {
        return violations;
    }
}
