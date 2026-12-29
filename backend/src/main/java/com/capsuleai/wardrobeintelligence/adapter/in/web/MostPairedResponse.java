package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.MostPairedView;
import java.util.List;

public record MostPairedResponse(int totalItemsCount, List<PairedPieceResponse> items) {

    static MostPairedResponse from(MostPairedView v) {
        return new MostPairedResponse(
                v.totalItemsCount(),
                v.items().stream().map(PairedPieceResponse::from).toList());
    }
}
