package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationHighlightView;
import java.util.UUID;

public record RotationHighlightItemResponse(UUID itemId, String name, int wearCount) {

    static RotationHighlightItemResponse from(RotationHighlightView v) {
        return v == null ? null : new RotationHighlightItemResponse(v.itemId(), v.name(), v.wearCount());
    }
}
