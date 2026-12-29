package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.MarkGapOwnedView;

public record MarkGapOwnedResponse(String ownedId, int remainingGapsCount) {

    static MarkGapOwnedResponse from(MarkGapOwnedView v) {
        return new MarkGapOwnedResponse(v.ownedId(), v.remainingGapsCount());
    }
}
