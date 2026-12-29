package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import java.util.List;
import java.util.UUID;

public record WearEventResponse(
        UUID id,
        UUID outfitId,
        String outfitTitle,
        String wornOn,
        List<WearEventGarmentResponse> garments,
        String createdAt,
        String updatedAt) {

    static WearEventResponse from(WearEvent event) {
        return new WearEventResponse(
                event.id(),
                event.outfitId(),
                event.outfitTitle(),
                event.wornOn().toString(),
                event.garments().stream().map(WearEventGarmentResponse::from).toList(),
                event.createdAt().toString(),
                event.updatedAt().toString());
    }
}
