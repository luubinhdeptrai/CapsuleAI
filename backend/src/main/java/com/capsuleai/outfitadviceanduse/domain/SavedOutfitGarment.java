package com.capsuleai.outfitadviceanduse.domain;

import java.util.Objects;
import java.util.UUID;

public record SavedOutfitGarment(
        UUID garmentId,
        OutfitSlot slotRole,
        int displayOrder,
        String snapshotName,
        String snapshotCategory,
        String snapshotSubtype,
        String snapshotColor,
        String snapshotBrand) {

    public SavedOutfitGarment {
        Objects.requireNonNull(garmentId, "garmentId");
        Objects.requireNonNull(slotRole, "slotRole");
        Objects.requireNonNull(snapshotName, "snapshotName");
        Objects.requireNonNull(snapshotCategory, "snapshotCategory");
        Objects.requireNonNull(snapshotColor, "snapshotColor");
    }
}
