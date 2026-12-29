package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.ports.CatalogItemRepository.CatalogSearchResult;
import java.util.List;

/** Search result from GET /api/v1/wardrobe/catalog. */
public record CatalogSearchResponse(List<CatalogItemResponse> items, int totalCount) {

    static CatalogSearchResponse from(CatalogSearchResult result) {
        return new CatalogSearchResponse(
                result.items().stream().map(CatalogItemResponse::from).toList(),
                result.totalCount());
    }
}
