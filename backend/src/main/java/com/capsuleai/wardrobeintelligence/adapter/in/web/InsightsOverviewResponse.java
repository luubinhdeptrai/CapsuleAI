package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.OverviewView;
import java.util.List;

public record InsightsOverviewResponse(
        int coveragePct,
        int essentialsOwned,
        int essentialsTotal,
        int outfitsReadyCount,
        int piecesInCloset,
        int wornPct,
        int gapsCount,
        int totalOutfitsUnlocked,
        boolean isComplete,
        String idleSummaryLabel,
        List<CapsuleSlotSummaryResponse> slotBars,
        WardrobeDnaResponse wardrobeDna,
        List<PairedPieceResponse> mostPairedPreview,
        List<UnwornRotationItemResponse> unwornPreview,
        List<WardrobeGapResponse> gaps,
        List<InsightAboutRowResponse> aboutRows,
        InsightsWidgetsResponse widgets) {

    static InsightsOverviewResponse from(OverviewView v) {
        return new InsightsOverviewResponse(
                v.coveragePct(),
                v.essentialsOwned(),
                v.essentialsTotal(),
                v.outfitsReadyCount(),
                v.piecesInCloset(),
                v.wornPct(),
                v.gapsCount(),
                v.totalOutfitsUnlocked(),
                v.isComplete(),
                v.idleSummaryLabel(),
                v.slotBars().stream().map(CapsuleSlotSummaryResponse::from).toList(),
                WardrobeDnaResponse.from(v.wardrobeDna()),
                v.mostPairedPreview().stream().map(PairedPieceResponse::from).toList(),
                v.unwornPreview().stream().map(UnwornRotationItemResponse::from).toList(),
                v.gaps().stream().map(WardrobeGapResponse::from).toList(),
                v.aboutRows().stream().map(InsightAboutRowResponse::from).toList(),
                InsightsWidgetsResponse.from(v.widgets()));
    }
}
