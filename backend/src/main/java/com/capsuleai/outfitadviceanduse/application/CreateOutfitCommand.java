package com.capsuleai.outfitadviceanduse.application;

import java.util.List;
import java.util.UUID;

public record CreateOutfitCommand(
        UUID ownerAccountId,
        String title,
        String contextLabel,
        List<UUID> garmentIds,
        boolean wearToday) {
}
