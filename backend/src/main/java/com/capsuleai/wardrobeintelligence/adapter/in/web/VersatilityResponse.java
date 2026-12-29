package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.VersatilityView;
import java.util.List;

public record VersatilityResponse(
        double avgLooksPerPiece,
        int reusablePiecesPct,
        List<VersatilityCategoryStatResponse> categories) {

    static VersatilityResponse from(VersatilityView v) {
        return new VersatilityResponse(
                v.avgLooksPerPiece(),
                v.reusablePiecesPct(),
                v.categories().stream().map(VersatilityCategoryStatResponse::from).toList());
    }
}
