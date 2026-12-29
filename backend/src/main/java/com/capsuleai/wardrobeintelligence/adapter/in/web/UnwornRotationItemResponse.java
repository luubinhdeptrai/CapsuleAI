package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.UnwornItemView;
import java.util.UUID;

public record UnwornRotationItemResponse(
        String id,
        UUID itemId,
        String name,
        String category,
        String idleLabel,
        int idleDays,
        int wearCount,
        String icon) {

    static UnwornRotationItemResponse from(UnwornItemView v) {
        return new UnwornRotationItemResponse(v.id(), v.itemId(), v.name(), v.category(),
                v.idleLabel(), v.idleDays(), v.wearCount(), v.icon());
    }
}
