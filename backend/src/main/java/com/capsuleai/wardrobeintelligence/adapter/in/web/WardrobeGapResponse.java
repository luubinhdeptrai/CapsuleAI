package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.GapView;
import java.util.List;

public record WardrobeGapResponse(
        String id,
        String title,
        String category,
        String estimatedPrice,
        String wearDuration,
        String thumbLabel,
        int unlockedOutfitsCount,
        int matchedOwnedItemsCount,
        int extraPairedCount,
        boolean isWishlisted,
        String icon,
        List<GapLookPreviewResponse> looks) {

    static WardrobeGapResponse from(GapView v) {
        return new WardrobeGapResponse(
                v.id(),
                v.title(),
                v.category(),
                v.estimatedPrice(),
                v.wearDuration(),
                v.thumbLabel(),
                v.unlockedOutfitsCount(),
                v.matchedOwnedItemsCount(),
                v.extraPairedCount(),
                v.isWishlisted(),
                v.icon(),
                v.looks().stream().map(GapLookPreviewResponse::from).toList());
    }
}
