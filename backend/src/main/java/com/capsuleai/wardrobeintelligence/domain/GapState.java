package com.capsuleai.wardrobeintelligence.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/** Account-scoped persisted state for a single capsule gap candidate. */
public record GapState(
        UUID ownerAccountId,
        String gapId,
        boolean wishlisted,
        boolean ownedMarked,
        Instant updatedAt) {

    public GapState {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(gapId, "gapId");
        Objects.requireNonNull(updatedAt, "updatedAt");
    }
}
