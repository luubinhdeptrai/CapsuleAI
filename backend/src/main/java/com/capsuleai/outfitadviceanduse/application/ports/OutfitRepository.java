package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.SavedOutfit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OutfitRepository {

    void insert(SavedOutfit outfit);

    Optional<SavedOutfit> findById(UUID ownerAccountId, UUID outfitId);

    List<SavedOutfit> findAllByOwner(UUID ownerAccountId);

    List<SavedOutfit> findByGarmentId(UUID ownerAccountId, UUID garmentId);

    boolean deleteById(UUID ownerAccountId, UUID outfitId);
}
