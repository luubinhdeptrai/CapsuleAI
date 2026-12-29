package com.capsuleai.outfitadviceanduse.domain;

import java.util.Objects;

/** An outfit its creator has shared, with the state that depends on who is looking at it. */
public record SharedOutfit(
        SavedOutfit outfit,
        int likeCount,
        boolean likedByViewer,
        boolean savedByViewer) {

    public SharedOutfit {
        Objects.requireNonNull(outfit, "outfit");
        Objects.requireNonNull(outfit.sharedAt(), "sharedAt");
    }
}
