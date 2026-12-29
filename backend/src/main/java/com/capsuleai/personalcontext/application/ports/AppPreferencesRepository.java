package com.capsuleai.personalcontext.application.ports;

import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

/** Personal Context-owned persistence of app preferences (V16). */
public interface AppPreferencesRepository {

    Optional<AppPreferencesProfile> find(UUID ownerAccountId);

    boolean createIfAbsent(AppPreferencesProfile profile);

    boolean reviseIfCurrentAt(UUID ownerAccountId, long expectedRevision, AppPreferences values, Instant updatedAt);
}
