package com.capsuleai.personalcontext.api;

import java.util.UUID;

/**
 * Published Personal Context contract: read the combined snapshot of preferences,
 * optional context, location/weather, and app preferences for an account.
 */
public interface CurrentPersonalContextSnapshot {

    PersonalContextSnapshot findSnapshot(UUID accountId);
}
