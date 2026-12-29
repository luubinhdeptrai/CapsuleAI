package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.CapsuleRotationView;
import java.util.List;

public record CapsuleRotationResponse(
        int essentialsOwned,
        int essentialsTotal,
        int missingCount,
        int unwornCount,
        String idleSummaryLabel,
        List<CapsuleSlotSummaryResponse> slots,
        List<UnwornRotationItemResponse> unwornItems) {

    static CapsuleRotationResponse from(CapsuleRotationView v) {
        return new CapsuleRotationResponse(
                v.essentialsOwned(),
                v.essentialsTotal(),
                v.missingCount(),
                v.unwornCount(),
                v.idleSummaryLabel(),
                v.slots().stream().map(CapsuleSlotSummaryResponse::from).toList(),
                v.unwornItems().stream().map(UnwornRotationItemResponse::from).toList());
    }
}
