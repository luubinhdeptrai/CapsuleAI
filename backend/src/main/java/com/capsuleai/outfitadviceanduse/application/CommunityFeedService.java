package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitPosition;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitRepository;
import com.capsuleai.outfitadviceanduse.domain.SharedOutfit;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/** Browses outfits shared by other users, most recently shared first (US-COM-001). */
public final class CommunityFeedService {

    static final int DEFAULT_LIMIT = 10;
    static final int MAX_LIMIT = 50;

    private final SharedOutfitRepository sharedOutfits;
    private final CurrentAccountIdentity accountIdentity;

    public CommunityFeedService(SharedOutfitRepository sharedOutfits, CurrentAccountIdentity accountIdentity) {
        this.sharedOutfits = Objects.requireNonNull(sharedOutfits, "sharedOutfits");
        this.accountIdentity = Objects.requireNonNull(accountIdentity, "accountIdentity");
    }

    public CommunityFeedPage browse(
            UUID viewerAccountId, boolean savedOnly, Optional<SharedOutfitPosition> after, Integer requestedLimit) {
        int limit = requestedLimit == null ? DEFAULT_LIMIT : Math.max(1, Math.min(MAX_LIMIT, requestedLimit));
        // One extra row tells whether another page follows.
        List<SharedOutfit> found = sharedOutfits.findPage(viewerAccountId, savedOnly, after, limit + 1);
        List<SharedOutfit> page = found.subList(0, Math.min(limit, found.size()));

        Map<UUID, AccountIdentitySummary> creators = accountIdentity.findByAccountIds(
                page.stream().map(shared -> shared.outfit().ownerAccountId()).collect(Collectors.toSet()));
        List<OutfitView> views = page.stream()
                .map(shared -> CommunityOutfitViews.toView(shared, creators.get(shared.outfit().ownerAccountId())))
                .toList();
        return new CommunityFeedPage(views, found.size() > limit ? Optional.of(positionOf(page.getLast())) : Optional.empty());
    }

    private static SharedOutfitPosition positionOf(SharedOutfit shared) {
        return new SharedOutfitPosition(shared.outfit().sharedAt(), shared.outfit().id());
    }
}
