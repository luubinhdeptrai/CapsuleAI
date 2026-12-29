package com.capsuleai.outfitadviceanduse.api;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Published Outfit Advice and Use contract: shared deterministic outfit-evaluation semantics
 * consumed by downstream modules (such as Wardrobe Intelligence).
 */
public interface OutfitEvaluationPolicy {

    OutfitEvaluationReport evaluate(List<EvaluationGarment> garments, EvaluationContext context);

    /** Canonical sorted, deduplicated comma-joined UUID key for an outfit's garment set. */
    static String canonicalOutfitKey(Collection<UUID> garmentIds) {
        Objects.requireNonNull(garmentIds, "garmentIds");
        return garmentIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .sorted(Comparator.comparing(UUID::toString))
                .map(UUID::toString)
                .collect(Collectors.joining(","));
    }

    /** Deterministic UUIDv3 identifier derived from {@link #canonicalOutfitKey(Collection)}. */
    static UUID deterministicOutfitId(Collection<UUID> garmentIds) {
        String key = canonicalOutfitKey(garmentIds);
        if (key.isEmpty()) {
            throw new IllegalArgumentException("garmentIds must not be empty");
        }
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }
}
