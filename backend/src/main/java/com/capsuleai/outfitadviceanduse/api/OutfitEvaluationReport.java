package com.capsuleai.outfitadviceanduse.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Published language: summary report produced by {@link OutfitEvaluationPolicy}. */
public record OutfitEvaluationReport(
        int totalValidOutfits,
        List<EvaluatedOutfit> topOutfits,
        Map<UUID, Integer> garmentPairingCounts) {

    public OutfitEvaluationReport {
        topOutfits = topOutfits == null ? List.of() : List.copyOf(topOutfits);
        garmentPairingCounts = garmentPairingCounts == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(garmentPairingCounts));
    }
}
