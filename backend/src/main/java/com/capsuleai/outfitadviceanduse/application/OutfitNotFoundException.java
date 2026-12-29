package com.capsuleai.outfitadviceanduse.application;

import java.util.Objects;

public final class OutfitNotFoundException extends RuntimeException {

    private final String code;

    public OutfitNotFoundException(String code, String detail) {
        super(detail);
        this.code = Objects.requireNonNull(code, "code");
    }

    public static OutfitNotFoundException outfitNotFound() {
        return new OutfitNotFoundException("OUTFIT_NOT_FOUND", "The requested outfit was not found.");
    }

    public static OutfitNotFoundException garmentNotFound() {
        return new OutfitNotFoundException("GARMENT_NOT_FOUND", "One or more garments were not found in your closet.");
    }

    public static OutfitNotFoundException wearEventNotFound() {
        return new OutfitNotFoundException("WEAR_EVENT_NOT_FOUND", "The requested wear event was not found.");
    }

    public String code() {
        return code;
    }
}
