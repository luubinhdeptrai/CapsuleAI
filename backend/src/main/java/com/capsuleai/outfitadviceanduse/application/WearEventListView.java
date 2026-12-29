package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import java.util.List;
import java.util.Map;

public record WearEventListView(
        List<WearEvent> events,
        Map<String, Integer> garmentWearCounts,
        int totalOutfitsWorn,
        int dayStreak) {
}
