package com.capsuleai.identity.api;

import java.util.Objects;
import java.util.UUID;

/**
 * Published Identity contract: basic public-to-modules summary of an account.
 *
 * <p>{@code displayName} is {@code null} when the user omitted it.
 */
public record AccountIdentitySummary(UUID accountId, String email, String displayName, String handle) {

    public AccountIdentitySummary {
        Objects.requireNonNull(accountId, "accountId");
        Objects.requireNonNull(email, "email");
        Objects.requireNonNull(handle, "handle");
    }
}
