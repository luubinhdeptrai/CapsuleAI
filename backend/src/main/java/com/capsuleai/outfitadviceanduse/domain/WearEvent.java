package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record WearEvent(
        UUID id,
        UUID ownerAccountId,
        UUID outfitId,
        String outfitTitle,
        LocalDate wornOn,
        List<WearEventGarment> garments,
        Instant createdAt,
        Instant updatedAt) {

    public WearEvent {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(outfitTitle, "outfitTitle");
        Objects.requireNonNull(wornOn, "wornOn");
        garments = garments == null ? List.of() : List.copyOf(garments);
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(updatedAt, "updatedAt");
    }
}
