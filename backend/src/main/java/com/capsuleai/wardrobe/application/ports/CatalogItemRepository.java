package com.capsuleai.wardrobe.application.ports;

import com.capsuleai.wardrobe.domain.CatalogItem;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Read-only access to the internal curated garment catalog. */
public interface CatalogItemRepository {

    record CatalogSearchResult(List<CatalogItem> items, int totalCount) {
        public CatalogSearchResult {
            items = List.copyOf(items);
        }
    }

    CatalogSearchResult search(Optional<String> query, Set<GarmentCategory> categories, int limit);

    Optional<CatalogItem> findById(UUID catalogItemId);
}
