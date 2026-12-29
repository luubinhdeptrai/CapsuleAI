package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.GapLookPreviewView;
import java.util.UUID;

public record GapLookPreviewResponse(
        String id,
        String tag,
        UUID outfitId,
        String topName,
        String bottomName,
        String proposedLabel) {

    static GapLookPreviewResponse from(GapLookPreviewView v) {
        return new GapLookPreviewResponse(v.id(), v.tag(), v.outfitId(), v.topName(),
                v.bottomName(), v.proposedLabel());
    }
}
