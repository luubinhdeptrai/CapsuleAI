package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.application.ports.CatalogItemRepository;
import com.capsuleai.wardrobe.application.ports.CatalogItemRepository.CatalogSearchResult;
import com.capsuleai.wardrobe.domain.CatalogItem;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/** Read-only query service for the internal curated garment catalog. */
public final class CatalogService {

    public static final int DEFAULT_LIMIT = 30;
    public static final int MAX_LIMIT = 100;

    private static final Pattern CANONICAL_UUID =
            Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    private final CatalogItemRepository catalogItemRepository;

    public CatalogService(CatalogItemRepository catalogItemRepository) {
        this.catalogItemRepository = Objects.requireNonNull(catalogItemRepository, "catalogItemRepository");
    }

    public CatalogSearchResult search(Optional<String> query, Set<GarmentCategory> categories, int limit) {
        if (limit < 1 || limit > MAX_LIMIT) {
            throw new IllegalArgumentException("limit must be from 1 to " + MAX_LIMIT);
        }
        return catalogItemRepository.search(query, categories, limit);
    }

    public CatalogItem getById(String catalogItemIdText) {
        if (catalogItemIdText == null || !CANONICAL_UUID.matcher(catalogItemIdText).matches()) {
            throw new CatalogItemNotFoundException();
        }
        return catalogItemRepository.findById(UUID.fromString(catalogItemIdText))
                .orElseThrow(CatalogItemNotFoundException::new);
    }
}
