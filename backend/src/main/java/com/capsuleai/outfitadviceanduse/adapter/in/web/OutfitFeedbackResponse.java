package com.capsuleai.outfitadviceanduse.adapter.in.web;

public record OutfitFeedbackResponse(
        String outfitId,
        String sentiment,
        String updatedAt) {
}
