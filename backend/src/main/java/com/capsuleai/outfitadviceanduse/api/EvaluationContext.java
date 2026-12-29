package com.capsuleai.outfitadviceanduse.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Published language: contextual signals influencing deterministic outfit evaluation.
 * All collections are defensively copied and immutable; null inputs default to empty/absent.
 */
public record EvaluationContext(
        Set<String> styleCodes,
        Map<String, Integer> needPriorities,
        Double temperatureCelsius,
        String weatherCondition,
        Map<UUID, Integer> likedGarmentCounts,
        Map<UUID, Integer> dislikedGarmentCounts,
        Map<UUID, Integer> wearCountsByGarmentId) {

    public EvaluationContext {
        styleCodes = styleCodes == null
                ? Set.of()
                : Collections.unmodifiableSet(new LinkedHashSet<>(styleCodes));
        needPriorities = needPriorities == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(needPriorities));
        likedGarmentCounts = likedGarmentCounts == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(likedGarmentCounts));
        dislikedGarmentCounts = dislikedGarmentCounts == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(dislikedGarmentCounts));
        wearCountsByGarmentId = wearCountsByGarmentId == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(wearCountsByGarmentId));
    }

    public static EvaluationContext empty() {
        return new EvaluationContext(Set.of(), Map.of(), null, null, Map.of(), Map.of(), Map.of());
    }
}
