package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.application.ports.AppPreferencesRepository;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Read-only query for the owner's saved app preferences (absent means defaults apply). */
public final class ViewAppPreferencesService {

    private final AppPreferencesRepository repository;

    public ViewAppPreferencesService(AppPreferencesRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository");
    }

    public Optional<AppPreferencesProfile> view(UUID ownerAccountId) {
        return repository.find(Objects.requireNonNull(ownerAccountId, "ownerAccountId"));
    }
}
