package com.capsuleai.wardrobe.api;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Published Wardrobe query: read-only snapshots of an account's current garments. Downstream modules
 * use this interface instead of Wardrobe's tables, domain types, or repositories (AR-03).
 */
public interface CurrentWardrobeSnapshot {

    /** @return all current garments of the account, newest first */
    List<OwnedGarmentSnapshot> findCurrentGarments(UUID accountId);

    /** @return the current garment if owned by the account and not removed; empty otherwise */
    Optional<OwnedGarmentSnapshot> findCurrentGarment(UUID accountId, UUID garmentId);

    /** @return the current garments owned by the account whose ids are in {@code garmentIds}, newest first */
    List<OwnedGarmentSnapshot> findCurrentGarmentsByIds(UUID accountId, Collection<UUID> garmentIds);
}
