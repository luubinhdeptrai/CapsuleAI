package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationTierView;
import java.util.List;
import java.util.UUID;

public record RotationTierStatResponse(
        String id,
        String label,
        String rangeLabel,
        int itemsCount,
        int pct,
        String tone,
        List<UUID> itemIds) {

    static RotationTierStatResponse from(RotationTierView v) {
        return new RotationTierStatResponse(v.id(), v.label(), v.rangeLabel(), v.itemsCount(),
                v.pct(), v.tone(), v.itemIds());
    }
}
