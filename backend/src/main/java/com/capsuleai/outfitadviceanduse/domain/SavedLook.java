package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record SavedLook(
        UUID ownerAccountId,
        String outfitKey,
        String title,
        String contextLabel,
        List<UUID> garmentIds,
        Instant savedAt) {

    public SavedLook {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(outfitKey, "outfitKey");
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(contextLabel, "contextLabel");
        garmentIds = garmentIds == null ? List.of() : List.copyOf(garmentIds);
        Objects.requireNonNull(savedAt, "savedAt");
    }
}
