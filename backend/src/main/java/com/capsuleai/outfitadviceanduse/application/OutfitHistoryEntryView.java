package com.capsuleai.outfitadviceanduse.application;

import java.util.List;
import java.util.UUID;

public record OutfitHistoryEntryView(
        UUID id,
        String dateLabel,
        String wornOn,
        String outfitTitle,
        UUID itemId,
        List<UUID> garmentIds) {
}
