package com.capsuleai.wardrobe.api;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Published language: a read-only snapshot of one current owned garment for downstream modules
 * (for example outfit advice). Uses JDK types only and exposes no Wardrobe domain or application types.
 */
public record OwnedGarmentSnapshot(
        UUID id,
        String displayName,
        String category,
        String subtype,
        String color,
        List<String> materials,
        String pattern,
        List<String> styles,
        String fit,
        String neckline,
        String sleeveLength,
        String length,
        String silhouette,
        String brand,
        BigDecimal priceAmount,
        String priceCurrency,
        boolean hasPhoto,
        Instant createdAt) {

    public OwnedGarmentSnapshot {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        if (displayName.isBlank()) {
            throw new IllegalArgumentException("displayName must not be blank");
        }
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(color, "color");
        materials = materials == null ? List.of() : List.copyOf(materials);
        styles = styles == null ? List.of() : List.copyOf(styles);
        Objects.requireNonNull(createdAt, "createdAt");
    }
}
