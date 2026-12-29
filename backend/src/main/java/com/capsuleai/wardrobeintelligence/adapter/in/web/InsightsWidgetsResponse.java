package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.WidgetsView;
import java.util.List;

public record InsightsWidgetsResponse(
        RotationBalanceResponse rotationBalance,
        RewearSavingsResponse rewearSavings,
        List<StyleBalanceSliceResponse> styleBalance,
        VersatilityResponse versatility) {

    static InsightsWidgetsResponse from(WidgetsView v) {
        return new InsightsWidgetsResponse(
                RotationBalanceResponse.from(v.rotationBalance()),
                RewearSavingsResponse.from(v.rewearSavings()),
                v.styleBalance().stream().map(StyleBalanceSliceResponse::from).toList(),
                VersatilityResponse.from(v.versatility()));
    }
}
