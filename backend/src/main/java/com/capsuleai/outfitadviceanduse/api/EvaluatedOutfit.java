package com.capsuleai.outfitadviceanduse.api;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Published language: one deterministically evaluated outfit candidate. */
public record EvaluatedOutfit(
        UUID outfitId,
        String outfitKey,
        String title,
        String contextLabel,
        int matchScore,
        String summary,
        List<UUID> garmentIds) {

    public EvaluatedOutfit {
        Objects.requireNonNull(outfitId, "outfitId");
        Objects.requireNonNull(outfitKey, "outfitKey");
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(contextLabel, "contextLabel");
        Objects.requireNonNull(summary, "summary");
        garmentIds = garmentIds == null ? List.of() : List.copyOf(garmentIds);
    }
}
