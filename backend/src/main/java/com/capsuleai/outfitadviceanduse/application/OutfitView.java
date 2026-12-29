package com.capsuleai.outfitadviceanduse.application;

import java.util.List;
import java.util.UUID;

public record OutfitView(
        UUID id,
        String outfitKey,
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
        List<OutfitPieceView> pieces) {
}
