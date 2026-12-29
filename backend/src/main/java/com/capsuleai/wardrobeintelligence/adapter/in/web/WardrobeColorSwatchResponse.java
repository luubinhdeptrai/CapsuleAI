package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.ColorSwatchView;
import java.util.List;
import java.util.UUID;

public record WardrobeColorSwatchResponse(
        String id,
        String name,
        String hex,
        int count,
        int pct,
        String description,
        String closetFilterColor,
        boolean hasBorder,
        List<UUID> itemIds) {

    static WardrobeColorSwatchResponse from(ColorSwatchView v) {
        return new WardrobeColorSwatchResponse(v.id(), v.name(), v.hex(), v.count(), v.pct(),
                v.description(), v.closetFilterColor(), v.hasBorder(), v.itemIds());
    }
}
