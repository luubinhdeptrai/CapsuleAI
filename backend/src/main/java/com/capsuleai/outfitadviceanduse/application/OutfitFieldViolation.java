package com.capsuleai.outfitadviceanduse.application;

import java.util.Objects;

public record OutfitFieldViolation(String field, String code) {

    public OutfitFieldViolation {
        Objects.requireNonNull(field, "field");
        Objects.requireNonNull(code, "code");
    }
}
