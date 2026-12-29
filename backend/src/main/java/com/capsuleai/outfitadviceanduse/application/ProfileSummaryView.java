package com.capsuleai.outfitadviceanduse.application;

import java.util.List;
import java.util.UUID;

public record ProfileSummaryView(
        UUID accountId,
        String name,
        String handle,
        String location,
        int itemsCount,
        int outfitsWornCount,
        int dayStreak,
        List<String> stylePreferences,
        List<OutfitHistoryEntryView> history) {
}
