package com.capsuleai.outfitadviceanduse.application;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record RecordWearEventCommand(
        UUID ownerAccountId,
        UUID outfitId,
        String outfitTitle,
        List<UUID> garmentIds,
        LocalDate wornOn) {
}
