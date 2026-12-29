package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import java.util.UUID;

public record WearEventGarmentResponse(
        UUID garmentId,
        String name,
        String category,
        String color) {

    static WearEventGarmentResponse from(WearEventGarment garment) {
        return new WearEventGarmentResponse(
                garment.garmentId(),
                garment.snapshotName(),
                garment.snapshotCategory(),
                garment.snapshotColor());
    }
}
