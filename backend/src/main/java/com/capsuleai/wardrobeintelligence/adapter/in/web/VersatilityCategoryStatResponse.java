package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.VersatilityCategoryStatView;
import java.util.List;
import java.util.UUID;

public record VersatilityCategoryStatResponse(
        String id,
        String label,
        int pct,
        double avgLooks,
        String filterCategory,
        List<UUID> itemIds) {

    static VersatilityCategoryStatResponse from(VersatilityCategoryStatView v) {
        return new VersatilityCategoryStatResponse(v.id(), v.label(), v.pct(), v.avgLooks(),
                v.filterCategory(), v.itemIds());
    }
}
