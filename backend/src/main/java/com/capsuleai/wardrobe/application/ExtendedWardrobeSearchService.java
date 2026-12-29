package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.application.ports.ExtendedWardrobeSearchRepository;
import com.capsuleai.wardrobe.application.ports.WardrobeSearchRepository;
import com.capsuleai.wardrobe.application.ports.WardrobeTransactions;
import com.capsuleai.wardrobe.domain.Garment;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.UUID;

/** Read-only service for extended wardrobe filters and sort orders (OLDEST, BRAND_ASC). */
public final class ExtendedWardrobeSearchService {

    public record ExtendedSearchPage(List<Garment> garments, OptionalInt nextOffset, WardrobeResultState resultState) {
        public ExtendedSearchPage {
            garments = List.copyOf(garments);
        }
    }

    private final ExtendedWardrobeSearchRepository extendedRepository;
    private final WardrobeSearchRepository wardrobeSearchRepository;
    private final WardrobeTransactions wardrobeTransactions;

    public ExtendedWardrobeSearchService(ExtendedWardrobeSearchRepository extendedRepository,
                                         WardrobeSearchRepository wardrobeSearchRepository,
                                         WardrobeTransactions wardrobeTransactions) {
        this.extendedRepository = Objects.requireNonNull(extendedRepository, "extendedRepository");
        this.wardrobeSearchRepository = Objects.requireNonNull(wardrobeSearchRepository, "wardrobeSearchRepository");
        this.wardrobeTransactions = Objects.requireNonNull(wardrobeTransactions, "wardrobeTransactions");
    }

    public ExtendedSearchPage search(UUID ownerAccountId, WardrobeExtendedSearchCriteria criteria,
                                     int pageSize, int offset) {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(criteria, "criteria");
        if (pageSize < 1 || pageSize > BrowseWardrobeService.MAXIMUM_PAGE_SIZE) {
            throw new IllegalArgumentException("pageSize must be from 1 to " + BrowseWardrobeService.MAXIMUM_PAGE_SIZE);
        }
        if (offset < 0) {
            throw new IllegalArgumentException("offset must not be negative");
        }
        WardrobeSearchQuery baseQuery = DescriptorMatcher.queryFor(criteria.base());
        return wardrobeTransactions.inReadOnlySnapshot(() -> {
            List<Garment> found = extendedRepository.findCurrentMatching(
                    ownerAccountId, criteria, baseQuery, offset, pageSize + 1);
            if (!found.isEmpty()) {
                if (found.size() <= pageSize) {
                    return new ExtendedSearchPage(found, OptionalInt.empty(), WardrobeResultState.HAS_RESULTS);
                }
                List<Garment> page = found.subList(0, pageSize);
                return new ExtendedSearchPage(page, OptionalInt.of(offset + pageSize), WardrobeResultState.HAS_RESULTS);
            }
            if (offset > 0) {
                return new ExtendedSearchPage(List.of(), OptionalInt.empty(), WardrobeResultState.END_OF_RESULTS);
            }
            WardrobeResultState emptyMeaning = wardrobeSearchRepository.hasCurrentGarment(ownerAccountId)
                    ? WardrobeResultState.NO_MATCH : WardrobeResultState.EMPTY_WARDROBE;
            return new ExtendedSearchPage(List.of(), OptionalInt.empty(), emptyMeaning);
        });
    }
}
