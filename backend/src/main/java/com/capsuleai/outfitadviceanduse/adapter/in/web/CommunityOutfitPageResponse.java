package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.CommunityFeedPage;
import java.util.List;

/** {@code nextCursor} is {@code null} on the last page. */
public record CommunityOutfitPageResponse(List<OutfitResponse> outfits, String nextCursor) {

    static CommunityOutfitPageResponse from(CommunityFeedPage page) {
        return new CommunityOutfitPageResponse(
                page.outfits().stream().map(OutfitResponse::from).toList(),
                page.next().map(CommunityCursor::encode).orElse(null));
    }
}
