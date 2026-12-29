package com.capsuleai.identity.adapter.in.web;

import com.capsuleai.identity.application.AccountProfile;
import java.util.UUID;

/** JSON response for {@code GET /api/v1/auth/me}. */
public record AccountProfileResponse(UUID accountId, String email, String displayName, String handle, String createdAt) {

    static AccountProfileResponse from(AccountProfile profile) {
        return new AccountProfileResponse(
                profile.accountId(),
                profile.email(),
                profile.displayName(),
                profile.handle(),
                profile.createdAt().toString());
    }
}
