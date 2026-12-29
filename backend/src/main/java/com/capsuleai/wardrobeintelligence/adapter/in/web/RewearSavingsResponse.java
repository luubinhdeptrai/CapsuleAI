package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.RewearSavingsView;
import java.util.UUID;

public record RewearSavingsResponse(
        int totalSavedAmount,
        int monthlySavedAmount,
        int rewearCount,
        int monthlyRewearCount,
        int avgSavedPerRewear,
        int savingsGoalAmount,
        String topSaverPieceName,
        int topSaverRewearCount,
        int topSaverAmount,
        UUID topSaverItemId) {

    static RewearSavingsResponse from(RewearSavingsView v) {
        return new RewearSavingsResponse(
                v.totalSavedAmount(),
                v.monthlySavedAmount(),
                v.rewearCount(),
                v.monthlyRewearCount(),
                v.avgSavedPerRewear(),
                v.savingsGoalAmount(),
                v.topSaverPieceName(),
                v.topSaverRewearCount(),
                v.topSaverAmount(),
                v.topSaverItemId());
    }
}
