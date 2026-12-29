package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.SlotSummaryView;
import java.util.List;
import java.util.UUID;

public record CapsuleSlotSummaryResponse(
        String id,
        String label,
        String fullLabel,
        String category,
        String icon,
        int owned,
        int total,
        String warningLabel,
        List<UUID> itemIds) {

    static CapsuleSlotSummaryResponse from(SlotSummaryView v) {
        return new CapsuleSlotSummaryResponse(v.id(), v.label(), v.fullLabel(), v.category(),
                v.icon(), v.owned(), v.total(), v.warningLabel(), v.itemIds());
    }
}
