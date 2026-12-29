package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.OutfitHistoryEntryView;
import java.util.List;
import java.util.UUID;

public record OutfitHistoryEntryResponse(
        UUID id,
        String dateLabel,
        String wornOn,
        String outfitTitle,
        UUID itemId,
        List<UUID> garmentIds) {

    static OutfitHistoryEntryResponse from(OutfitHistoryEntryView view) {
        return new OutfitHistoryEntryResponse(
                view.id(),
                view.dateLabel(),
                view.wornOn(),
                view.outfitTitle(),
                view.itemId(),
                view.garmentIds());
    }
}
