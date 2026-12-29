package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.SavedLook;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SavedLookRepository {

    SavedLook upsert(SavedLook look);

    Optional<SavedLook> find(UUID ownerAccountId, String outfitKey);

    List<SavedLook> findAllByOwner(UUID ownerAccountId);

    void delete(UUID ownerAccountId, String outfitKey);
}
