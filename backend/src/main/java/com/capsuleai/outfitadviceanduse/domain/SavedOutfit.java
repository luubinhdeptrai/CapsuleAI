package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record SavedOutfit(
        UUID id,
        UUID ownerAccountId,
        String title,
        String contextLabel,
        String summary,
        OutfitOrigin origin,
        int matchScore,
        List<SavedOutfitGarment> garments,
        Instant createdAt,
        Instant updatedAt) {

    public SavedOutfit {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(contextLabel, "contextLabel");
        Objects.requireNonNull(summary, "summary");
        Objects.requireNonNull(origin, "origin");
        garments = garments == null ? List.of() : List.copyOf(garments);
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(updatedAt, "updatedAt");
    }
}
