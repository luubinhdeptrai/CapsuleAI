package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;
import java.util.UUID;

public record SavedLookResponse(
        String outfitId,
        String title,
        String contextLabel,
        List<UUID> garmentIds,
        String savedAt) {
}
