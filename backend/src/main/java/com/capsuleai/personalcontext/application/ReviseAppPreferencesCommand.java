package com.capsuleai.personalcontext.application;

import java.util.Objects;
import java.util.UUID;

public record ReviseAppPreferencesCommand(
        UUID ownerAccountId,
        ExpectedRevision expectedRevision,
        AppPreferencesChanges changes) {

    public ReviseAppPreferencesCommand {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(expectedRevision, "expectedRevision");
        Objects.requireNonNull(changes, "changes");
    }
}
