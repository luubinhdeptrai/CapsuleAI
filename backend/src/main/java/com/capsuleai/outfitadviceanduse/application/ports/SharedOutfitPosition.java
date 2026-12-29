package com.capsuleai.outfitadviceanduse.application.ports;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/** The last outfit of a community feed page: the next page starts right after it. */
public record SharedOutfitPosition(Instant sharedAt, UUID outfitId) {

    public SharedOutfitPosition {
        Objects.requireNonNull(sharedAt, "sharedAt");
        Objects.requireNonNull(outfitId, "outfitId");
    }
}
