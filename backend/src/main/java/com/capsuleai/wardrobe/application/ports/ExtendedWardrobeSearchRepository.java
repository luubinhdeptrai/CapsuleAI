package com.capsuleai.wardrobe.application.ports;

import com.capsuleai.wardrobe.application.WardrobeExtendedSearchCriteria;
import com.capsuleai.wardrobe.application.WardrobeSearchQuery;
import com.capsuleai.wardrobe.domain.Garment;
import java.util.List;
import java.util.UUID;

/**
 * Wardrobe-owned read port for extended filtering (subtype, material, pattern, style, category-specific
 * properties) and custom sort orders (OLDEST, BRAND_ASC).
 */
public interface ExtendedWardrobeSearchRepository {

    List<Garment> findCurrentMatching(UUID ownerAccountId, WardrobeExtendedSearchCriteria criteria,
                                      WardrobeSearchQuery baseQuery, int offset, int maximumCount);
}
