package com.capsuleai.wardrobeintelligence.application;

import java.util.List;
import java.util.UUID;

/** Framework-free application view records returned by {@link WardrobeInsightsService}. */
public final class InsightsViews {

    private InsightsViews() {
    }

    public record SlotSummaryView(
            String id,
            String label,
            String fullLabel,
            String category,
            String icon,
            int owned,
            int total,
            String warningLabel,
            List<UUID> itemIds) {
    }

    public record PairedPieceView(
            String id,
            UUID itemId,
            String name,
            String category,
            int looksCount,
            String icon) {
    }

    public record UnwornItemView(
            String id,
            UUID itemId,
            String name,
            String category,
            String idleLabel,
            int idleDays,
            int wearCount,
            String icon) {
    }

    public record AboutRowView(String id, String icon, String title, String subtitle) {
    }

    public record ColorSwatchView(
            String id,
            String name,
            String hex,
            int count,
            int pct,
            String description,
            String closetFilterColor,
            boolean hasBorder,
            List<UUID> itemIds) {
    }

    public record TraitView(String id, String value, String label) {
    }

    public record BreakdownStatView(String id, String name, int pct, List<UUID> itemIds) {
    }

    public record WardrobeDnaView(
            int neutralPct,
            String archetypeTitle,
            String archetypeSummary,
            List<ColorSwatchView> swatches,
            List<TraitView> traits,
            List<BreakdownStatView> fabrics,
            List<BreakdownStatView> seasons) {
    }

    public record RotationTierView(
            String id,
            String label,
            String rangeLabel,
            int itemsCount,
            int pct,
            String tone,
            List<UUID> itemIds) {
    }

    public record RotationHighlightView(UUID itemId, String name, int wearCount) {
    }

    public record RotationBalanceView(
            int balanceScorePct,
            String statusLabel,
            double avgWearsPerPiece,
            int activePiecesCount,
            int totalPiecesCount,
            List<RotationTierView> tiers,
            RotationHighlightView mostRepeated,
            RotationHighlightView leastWorn) {
    }

    public record RewearSavingsView(
            int totalSavedAmount,
            int monthlySavedAmount,
            int rewearCount,
            int monthlyRewearCount,
            int avgSavedPerRewear,
            int savingsGoalAmount,
            String topSaverPieceName,
            int topSaverRewearCount,
            int topSaverAmount,
            UUID topSaverItemId) {
    }

    public record StyleBalanceSliceView(
            String id,
            String label,
            int pct,
            int looksCount,
            String filterStyle,
            List<UUID> itemIds) {
    }

    public record VersatilityCategoryStatView(
            String id,
            String label,
            int pct,
            double avgLooks,
            String filterCategory,
            List<UUID> itemIds) {
    }

    public record VersatilityView(
            double avgLooksPerPiece,
            int reusablePiecesPct,
            List<VersatilityCategoryStatView> categories) {
    }

    public record WidgetsView(
            RotationBalanceView rotationBalance,
            RewearSavingsView rewearSavings,
            List<StyleBalanceSliceView> styleBalance,
            VersatilityView versatility) {
    }

    public record GapLookPreviewView(
            String id,
            String tag,
            UUID outfitId,
            String topName,
            String bottomName,
            String proposedLabel) {
    }

    public record GapView(
            String id,
            String title,
            String category,
            String estimatedPrice,
            String wearDuration,
            String thumbLabel,
            int unlockedOutfitsCount,
            int matchedOwnedItemsCount,
            int extraPairedCount,
            boolean isWishlisted,
            String icon,
            List<GapLookPreviewView> looks) {
    }

    public record OverviewView(
            int coveragePct,
            int essentialsOwned,
            int essentialsTotal,
            int outfitsReadyCount,
            int piecesInCloset,
            int wornPct,
            int gapsCount,
            int totalOutfitsUnlocked,
            boolean isComplete,
            String idleSummaryLabel,
            List<SlotSummaryView> slotBars,
            WardrobeDnaView wardrobeDna,
            List<PairedPieceView> mostPairedPreview,
            List<UnwornItemView> unwornPreview,
            List<GapView> gaps,
            List<AboutRowView> aboutRows,
            WidgetsView widgets) {
    }

    public record CapsuleRotationView(
            int essentialsOwned,
            int essentialsTotal,
            int missingCount,
            int unwornCount,
            String idleSummaryLabel,
            List<SlotSummaryView> slots,
            List<UnwornItemView> unwornItems) {
    }

    public record MostPairedView(int totalItemsCount, List<PairedPieceView> items) {
    }

    public record MarkGapOwnedView(String ownedId, int remainingGapsCount) {
    }
}
