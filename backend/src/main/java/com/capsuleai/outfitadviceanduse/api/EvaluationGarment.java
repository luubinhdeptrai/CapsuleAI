package com.capsuleai.outfitadviceanduse.api;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Published language: minimal garment descriptor accepted by {@link OutfitEvaluationPolicy}.
 * Contains JDK types only so downstream modules never depend on Wardrobe or Outfit domain models.
 */
public record EvaluationGarment(
        UUID id,
        String displayName,
        String category,
        String subtype,
        String color,
        List<String> materials,
        String pattern,
        List<String> styles,
        String fit,
        String sleeveLength,
        String brand,
        boolean hasPhoto) {

    public EvaluationGarment {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(color, "color");
        materials = materials == null ? List.of() : List.copyOf(materials);
        styles = styles == null ? List.of() : List.copyOf(styles);
    }
}
