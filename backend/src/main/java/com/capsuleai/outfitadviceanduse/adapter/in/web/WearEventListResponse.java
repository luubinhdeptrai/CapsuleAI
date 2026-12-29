package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;
import java.util.Map;

public record WearEventListResponse(
        List<WearEventResponse> events,
        Map<String, Integer> garmentWearCounts,
        int totalOutfitsWorn,
        int dayStreak) {
}
