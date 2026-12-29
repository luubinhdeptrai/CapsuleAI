package com.capsuleai.outfitadviceanduse.domain;

import java.util.Optional;

public enum FeedbackSentiment {
    LIKE,
    DISLIKE;

    public static Optional<FeedbackSentiment> fromCode(String code) {
        if (code == null) {
            return Optional.empty();
        }
        String normalized = code.trim().toUpperCase();
        return switch (normalized) {
            case "LIKE" -> Optional.of(LIKE);
            case "DISLIKE" -> Optional.of(DISLIKE);
            default -> Optional.empty();
        };
    }
}
