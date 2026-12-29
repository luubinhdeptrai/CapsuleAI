package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.PairedPieceView;
import java.util.UUID;

public record PairedPieceResponse(
        String id,
        UUID itemId,
        String name,
        String category,
        int looksCount,
        String icon) {

    static PairedPieceResponse from(PairedPieceView v) {
        return new PairedPieceResponse(v.id(), v.itemId(), v.name(), v.category(), v.looksCount(), v.icon());
    }
}
