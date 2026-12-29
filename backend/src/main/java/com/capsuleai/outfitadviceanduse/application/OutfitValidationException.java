package com.capsuleai.outfitadviceanduse.application;

import java.util.List;
import java.util.Objects;

public final class OutfitValidationException extends RuntimeException {

    private final List<OutfitFieldViolation> violations;

    public OutfitValidationException(List<OutfitFieldViolation> violations) {
        super("Outfit request validation failed");
        this.violations = List.copyOf(Objects.requireNonNull(violations, "violations"));
    }

    public static OutfitValidationException single(String field, String code) {
        return new OutfitValidationException(List.of(new OutfitFieldViolation(field, code)));
    }

    public List<OutfitFieldViolation> violations() {
        return violations;
    }
}
