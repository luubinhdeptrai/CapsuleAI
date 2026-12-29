package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.WardrobeDnaView;
import java.util.List;

public record WardrobeDnaResponse(
        int neutralPct,
        String archetypeTitle,
        String archetypeSummary,
        List<WardrobeColorSwatchResponse> swatches,
        List<WardrobeTraitResponse> traits,
        List<WardrobeBreakdownStatResponse> fabrics,
        List<WardrobeBreakdownStatResponse> seasons) {

    static WardrobeDnaResponse from(WardrobeDnaView v) {
        return new WardrobeDnaResponse(
                v.neutralPct(),
                v.archetypeTitle(),
                v.archetypeSummary(),
                v.swatches().stream().map(WardrobeColorSwatchResponse::from).toList(),
                v.traits().stream().map(WardrobeTraitResponse::from).toList(),
                v.fabrics().stream().map(WardrobeBreakdownStatResponse::from).toList(),
                v.seasons().stream().map(WardrobeBreakdownStatResponse::from).toList());
    }
}
