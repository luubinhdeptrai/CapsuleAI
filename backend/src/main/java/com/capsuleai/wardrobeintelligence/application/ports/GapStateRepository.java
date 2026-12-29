package com.capsuleai.wardrobeintelligence.application.ports;

import com.capsuleai.wardrobeintelligence.domain.GapState;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Port for persisting account-scoped capsule gap wishlist and owned-marked flags. */
public interface GapStateRepository {

    List<GapState> findByOwner(UUID ownerAccountId);

    Optional<GapState> find(UUID ownerAccountId, String gapId);

    GapState upsert(GapState state);
}
