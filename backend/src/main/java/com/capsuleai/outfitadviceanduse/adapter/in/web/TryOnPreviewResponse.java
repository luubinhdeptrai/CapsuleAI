package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;
import java.util.UUID;

public record TryOnPreviewResponse(
        UUID previewId,
        String outfitId,
        String modelPreset,
        String status,
        String summary,
        List<UUID> garmentIds,
        String createdAt) {
}
