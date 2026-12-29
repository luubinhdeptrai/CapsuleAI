package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.outfitadviceanduse.domain.FeedbackSentiment;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfitGarment;
import com.capsuleai.outfitadviceanduse.domain.SharedOutfit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * What a shared outfit shows to people other than its creator (BRULE-COM-001): the outfit's own
 * snapshot and the creator's chosen display name. It leaves out the creator's location, email-derived
 * handle and garment photos, and the stored summary, which can mention the weather where they live.
 */
final class CommunityOutfitViews {

    static final String POST_TYPE = "COMMUNITY";
    static final String ANONYMOUS_CREATOR = "CapsuleAI member";

    private CommunityOutfitViews() {
    }

    /** @param creator the creator's account, or {@code null} when it no longer exists */
    static OutfitView toView(SharedOutfit shared, AccountIdentitySummary creator) {
        List<OutfitPieceView> pieces = shared.outfit().garments().stream()
                .sorted(Comparator.comparingInt(SavedOutfitGarment::displayOrder))
                .map(CommunityOutfitViews::toPieceView)
                .toList();
        String pieceNames = pieces.stream().map(OutfitPieceView::name).collect(Collectors.joining(" + "));
        return new OutfitView(
                shared.outfit().id(),
                shared.outfit().id().toString(),
                shared.outfit().title(),
                shared.outfit().contextLabel(),
                shared.outfit().matchScore(),
                shared.outfit().contextLabel() + " look with " + pieceNames + ".",
                shared.outfit().origin().name(),
                creatorName(creator),
                null,
                shared.likeCount(),
                0,
                POST_TYPE,
                shared.likedByViewer() ? FeedbackSentiment.LIKE.name() : null,
                shared.savedByViewer(),
                true,
                pieces);
    }

    private static OutfitPieceView toPieceView(SavedOutfitGarment garment) {
        return new OutfitPieceView(
                garment.garmentId(),
                garment.garmentId(),
                garment.snapshotName(),
                garment.slotRole().name(),
                garment.snapshotCategory(),
                garment.snapshotSubtype(),
                garment.snapshotColor(),
                garment.snapshotBrand(),
                false);
    }

    private static String creatorName(AccountIdentitySummary creator) {
        return creator == null || creator.displayName() == null || creator.displayName().isBlank()
                ? ANONYMOUS_CREATOR
                : creator.displayName().trim();
    }
}
