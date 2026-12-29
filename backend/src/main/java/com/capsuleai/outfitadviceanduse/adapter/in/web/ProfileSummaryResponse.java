package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.ProfileSummaryView;
import java.util.List;
import java.util.UUID;

public record ProfileSummaryResponse(
        UUID accountId,
        String name,
        String handle,
        String location,
        int itemsCount,
        int outfitsWornCount,
        int dayStreak,
        List<String> stylePreferences,
        List<OutfitHistoryEntryResponse> history) {

    static ProfileSummaryResponse from(ProfileSummaryView view) {
        return new ProfileSummaryResponse(
                view.accountId(),
                view.name(),
                view.handle(),
                view.location(),
                view.itemsCount(),
                view.outfitsWornCount(),
                view.dayStreak(),
                view.stylePreferences(),
                view.history().stream().map(OutfitHistoryEntryResponse::from).toList());
    }
}
