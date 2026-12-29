package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitPosition;
import java.util.List;
import java.util.Optional;

/** One page of the community feed; {@code next} is empty on the last page. */
public record CommunityFeedPage(List<OutfitView> outfits, Optional<SharedOutfitPosition> next) {

    public CommunityFeedPage {
        outfits = List.copyOf(outfits);
    }
}
