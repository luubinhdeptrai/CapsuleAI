package com.capsuleai.wardrobe.application.ports;

import com.capsuleai.wardrobe.domain.AiPhotoDraft;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Wardrobe-owned persistence of unconfirmed AI garment photo drafts. */
public interface AiPhotoDraftRepository {

    void save(AiPhotoDraft draft);

    void update(AiPhotoDraft draft);

    Optional<AiPhotoDraft> findOwned(UUID ownerAccountId, UUID draftId);

    Optional<AiPhotoDraft> findLatestOwned(UUID ownerAccountId);

    Optional<AiPhotoDraft> findLatestByBulkImportItem(UUID ownerAccountId, UUID bulkImportItemId);

    List<AiPhotoDraft> findLatestByBulkImportItems(UUID ownerAccountId, Collection<UUID> bulkImportItemIds);
}
