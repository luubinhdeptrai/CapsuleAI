package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.OutfitView;
import java.util.List;
import java.util.UUID;

public record OutfitResponse(
        UUID id,
        String title,
        String contextLabel,
        int matchScore,
        String summary,
        String origin,
        String creatorName,
        String creatorLocation,
        int likeCount,
        int remixCount,
        String postType,
        String userFeedback,
        boolean isSaved,
        boolean isShared,
        List<OutfitPieceResponse> pieces) {

    static OutfitResponse from(OutfitView view) {
        return new OutfitResponse(
                view.id(),
                view.title(),
                view.contextLabel(),
                view.matchScore(),
                view.summary(),
                view.origin(),
                view.creatorName(),
                view.creatorLocation(),
                view.likeCount(),
                view.remixCount(),
                view.postType(),
                view.userFeedback(),
                view.isSaved(),
                view.isShared(),
                view.pieces().stream().map(OutfitPieceResponse::from).toList());
    }
}
