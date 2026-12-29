package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WearEventRepository {

    void insert(WearEvent event);

    boolean update(WearEvent event);

    Optional<WearEvent> findById(UUID ownerAccountId, UUID wearEventId);

    List<WearEvent> findAllByOwner(UUID ownerAccountId);

    boolean deleteById(UUID ownerAccountId, UUID wearEventId);
}
