package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record OutfitFeedback(
        UUID ownerAccountId,
        String outfitKey,
        FeedbackSentiment sentiment,
        Instant createdAt,
        Instant updatedAt) {

    public OutfitFeedback {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(outfitKey, "outfitKey");
        Objects.requireNonNull(sentiment, "sentiment");
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(updatedAt, "updatedAt");
    }
}
