package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.SavedOutfit;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OutfitRepository {

    void insert(SavedOutfit outfit);

    Optional<SavedOutfit> findById(UUID ownerAccountId, UUID outfitId);

    List<SavedOutfit> findAllByOwner(UUID ownerAccountId);

    List<SavedOutfit> findByGarmentId(UUID ownerAccountId, UUID garmentId);

    /**
     * Shares a user-created outfit; one that is already shared keeps its original time.
     *
     * @return whether the owner has such an outfit
     */
    boolean share(UUID ownerAccountId, UUID outfitId, Instant sharedAt);

    /** @return whether the owner has such an outfit, shared or not */
    boolean unshare(UUID ownerAccountId, UUID outfitId);

    boolean deleteById(UUID ownerAccountId, UUID outfitId);
}
