package com.capsuleai.outfitadviceanduse.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record ChatMessage(
        UUID id,
        UUID ownerAccountId,
        ChatRole role,
        String text,
        Instant createdAt) {

    public ChatMessage {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(role, "role");
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(createdAt, "createdAt");
    }
}
