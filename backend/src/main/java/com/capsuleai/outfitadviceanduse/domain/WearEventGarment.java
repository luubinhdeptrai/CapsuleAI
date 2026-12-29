package com.capsuleai.outfitadviceanduse.domain;

import java.util.Objects;
import java.util.UUID;

public record WearEventGarment(
        UUID garmentId,
        String snapshotName,
        String snapshotCategory,
        String snapshotColor) {

    public WearEventGarment {
        Objects.requireNonNull(garmentId, "garmentId");
        Objects.requireNonNull(snapshotName, "snapshotName");
        Objects.requireNonNull(snapshotCategory, "snapshotCategory");
        Objects.requireNonNull(snapshotColor, "snapshotColor");
    }
}
