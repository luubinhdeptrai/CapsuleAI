package com.capsuleai.outfitadviceanduse.application;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record ReviseWearEventCommand(
        UUID ownerAccountId,
        UUID wearEventId,
        String outfitTitle,
        List<UUID> garmentIds,
        LocalDate wornOn) {
}
