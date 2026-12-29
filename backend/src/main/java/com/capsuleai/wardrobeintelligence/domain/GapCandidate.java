package com.capsuleai.wardrobeintelligence.domain;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Curated capsule essential candidate evaluated hypothetically against a user's real closet. */
public record GapCandidate(
        String id,
        UUID syntheticGarmentId,
        String title,
        String category,
        String subtype,
        String color,
        List<String> materials,
        String pattern,
        List<String> styles,
        String fit,
        String sleeveLength,
        String estimatedPrice,
        String wearDuration,
        String thumbLabel,
        String icon) {

    public GapCandidate {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(syntheticGarmentId, "syntheticGarmentId");
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(color, "color");
        materials = materials == null ? List.of() : List.copyOf(materials);
        styles = styles == null ? List.of() : List.copyOf(styles);
    }

    public static UUID deterministicCandidateId(String gapId) {
        return UUID.nameUUIDFromBytes(("capsule-gap:" + gapId).getBytes(StandardCharsets.UTF_8));
    }
}
