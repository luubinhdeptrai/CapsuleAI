package com.capsuleai.outfitadviceanduse.api;

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/** Published language: aggregated reported wear metrics for one account. */
public record ReportedUseSummary(
        int totalOutfitsWorn,
        int dayStreak,
        Map<UUID, Integer> wearCountsByGarmentId,
        Map<UUID, LocalDate> lastWornDateByGarmentId) {

    public ReportedUseSummary {
        wearCountsByGarmentId = wearCountsByGarmentId == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(wearCountsByGarmentId));
        lastWornDateByGarmentId = lastWornDateByGarmentId == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(lastWornDateByGarmentId));
    }
}
