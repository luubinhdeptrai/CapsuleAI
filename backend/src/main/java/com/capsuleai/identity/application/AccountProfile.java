package com.capsuleai.identity.application;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Application read model for {@code GET /api/v1/auth/me}.
 *
 * <p>{@code displayName} is {@code null} when the user omitted it.
 */
public record AccountProfile(UUID accountId, String email, String displayName, String handle, Instant createdAt) {

    public AccountProfile {
        Objects.requireNonNull(accountId, "accountId");
        Objects.requireNonNull(email, "email");
        Objects.requireNonNull(handle, "handle");
        Objects.requireNonNull(createdAt, "createdAt");
    }
}
