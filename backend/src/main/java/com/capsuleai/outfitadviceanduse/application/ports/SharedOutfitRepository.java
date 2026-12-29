package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.SharedOutfit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Reads outfits that accounts other than the viewer have shared. Private outfits are never returned. */
public interface SharedOutfitRepository {

    /**
     * @param savedOnly only outfits the viewer has saved
     * @param after     the last outfit of the previous page, or empty for the first page
     * @return at most {@code limit} outfits, most recently shared first
     */
    List<SharedOutfit> findPage(
            UUID viewerAccountId, boolean savedOnly, Optional<SharedOutfitPosition> after, int limit);

    Optional<SharedOutfit> findById(UUID viewerAccountId, UUID outfitId);
}
