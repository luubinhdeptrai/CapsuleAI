package com.capsuleai.outfitadviceanduse.domain;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/** Canonical outfit identity derived deterministically from a garment set. */
public final class OutfitKey {

    private OutfitKey() {
    }

    public static String canonical(Collection<UUID> garmentIds) {
        Objects.requireNonNull(garmentIds, "garmentIds");
        return garmentIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .sorted(Comparator.comparing(UUID::toString))
                .map(UUID::toString)
                .collect(Collectors.joining(","));
    }

    public static UUID deterministicId(Collection<UUID> garmentIds) {
        String key = canonical(garmentIds);
        if (key.isEmpty()) {
            throw new IllegalArgumentException("garmentIds must not be empty");
        }
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }

    public static UUID deterministicIdFromKey(String canonicalKey) {
        Objects.requireNonNull(canonicalKey, "canonicalKey");
        if (canonicalKey.isBlank()) {
            throw new IllegalArgumentException("canonicalKey must not be blank");
        }
        return UUID.nameUUIDFromBytes(canonicalKey.getBytes(StandardCharsets.UTF_8));
    }
}
