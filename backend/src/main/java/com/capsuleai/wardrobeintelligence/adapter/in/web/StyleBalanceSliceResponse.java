package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.StyleBalanceSliceView;
import java.util.List;
import java.util.UUID;

public record StyleBalanceSliceResponse(
        String id,
        String label,
        int pct,
        int looksCount,
        String filterStyle,
        List<UUID> itemIds) {

    static StyleBalanceSliceResponse from(StyleBalanceSliceView v) {
        return new StyleBalanceSliceResponse(v.id(), v.label(), v.pct(), v.looksCount(),
                v.filterStyle(), v.itemIds());
    }
}
