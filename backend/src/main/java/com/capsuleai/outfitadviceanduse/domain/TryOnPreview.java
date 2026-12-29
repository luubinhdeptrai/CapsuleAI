package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record TryOnPreview(
        UUID id,
        UUID ownerAccountId,
        String outfitId,
        String modelPreset,
        String status,
        String summary,
        List<UUID> garmentIds,
        Instant createdAt) {

    public TryOnPreview {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(outfitId, "outfitId");
        Objects.requireNonNull(modelPreset, "modelPreset");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(summary, "summary");
        garmentIds = garmentIds == null ? List.of() : List.copyOf(garmentIds);
        Objects.requireNonNull(createdAt, "createdAt");
    }
}
