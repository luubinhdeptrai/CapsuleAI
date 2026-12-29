package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationBalanceView;
import java.util.List;

public record RotationBalanceResponse(
        int balanceScorePct,
        String statusLabel,
        double avgWearsPerPiece,
        int activePiecesCount,
        int totalPiecesCount,
        List<RotationTierStatResponse> tiers,
        RotationHighlightItemResponse mostRepeated,
        RotationHighlightItemResponse leastWorn) {

    static RotationBalanceResponse from(RotationBalanceView v) {
        return new RotationBalanceResponse(
                v.balanceScorePct(),
                v.statusLabel(),
                v.avgWearsPerPiece(),
                v.activePiecesCount(),
                v.totalPiecesCount(),
                v.tiers().stream().map(RotationTierStatResponse::from).toList(),
                RotationHighlightItemResponse.from(v.mostRepeated()),
                RotationHighlightItemResponse.from(v.leastWorn()));
    }
}
