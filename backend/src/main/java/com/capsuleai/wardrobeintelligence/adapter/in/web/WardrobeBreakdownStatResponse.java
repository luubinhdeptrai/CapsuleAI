package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.BreakdownStatView;
import java.util.List;
import java.util.UUID;

public record WardrobeBreakdownStatResponse(String id, String name, int pct, List<UUID> itemIds) {

    static WardrobeBreakdownStatResponse from(BreakdownStatView v) {
        return new WardrobeBreakdownStatResponse(v.id(), v.name(), v.pct(), v.itemIds());
    }
}
