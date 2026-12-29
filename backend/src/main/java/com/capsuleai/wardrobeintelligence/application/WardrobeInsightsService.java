package com.capsuleai.wardrobeintelligence.application;

import com.capsuleai.outfitadviceanduse.api.EvaluationContext;
import com.capsuleai.outfitadviceanduse.api.EvaluationGarment;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationPolicy;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationReport;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummary;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummaryQuery;
import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.AboutRowView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.BreakdownStatView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.CapsuleRotationView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.ColorSwatchView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.GapLookPreviewView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.GapView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.MarkGapOwnedView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.MostPairedView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.OverviewView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.PairedPieceView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.RewearSavingsView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationBalanceView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationHighlightView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.RotationTierView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.SlotSummaryView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.StyleBalanceSliceView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.TraitView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.UnwornItemView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.VersatilityCategoryStatView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.VersatilityView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.WardrobeDnaView;
import com.capsuleai.wardrobeintelligence.application.InsightsViews.WidgetsView;
import com.capsuleai.wardrobeintelligence.application.ports.GapStateRepository;
import com.capsuleai.wardrobeintelligence.domain.CapsuleGapCatalog;
import com.capsuleai.wardrobeintelligence.domain.GapCandidate;
import com.capsuleai.wardrobeintelligence.domain.GapState;
import com.capsuleai.wardrobeintelligence.domain.InsightsCategoryFilter;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.DnaSummary;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.EvaluatedCombo;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.GapLookPreview;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.InsightGarment;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.PairedPiece;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.RewearSavings;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.RotationBalance;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.SlotSummary;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.UnwornItem;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.Versatility;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Orchestrates published module contracts and persisted gap state to compute live wardrobe insights. */
public final class WardrobeInsightsService {

    private static final int PREVIEW_LIMIT = 4;

    private final CurrentWardrobeSnapshot wardrobeSnapshot;
    private final CurrentPersonalContextSnapshot personalContextSnapshot;
    private final OutfitEvaluationPolicy evaluationPolicy;
    private final ReportedUseSummaryQuery reportedUseSummaryQuery;
    private final GapStateRepository gapStateRepository;
    private final Clock clock;

    public WardrobeInsightsService(
            CurrentWardrobeSnapshot wardrobeSnapshot,
            CurrentPersonalContextSnapshot personalContextSnapshot,
            OutfitEvaluationPolicy evaluationPolicy,
            ReportedUseSummaryQuery reportedUseSummaryQuery,
            GapStateRepository gapStateRepository,
            Clock clock) {
        this.wardrobeSnapshot = wardrobeSnapshot;
        this.personalContextSnapshot = personalContextSnapshot;
        this.evaluationPolicy = evaluationPolicy;
        this.reportedUseSummaryQuery = reportedUseSummaryQuery;
        this.gapStateRepository = gapStateRepository;
        this.clock = clock;
    }

    public OverviewView getOverview(UUID accountId) {
        LoadedContext ctx = loadContext(accountId);
        List<SlotSummary> slots = WardrobeInsightsCalculator.computeSlots(ctx.insightGarments());
        int essentialsTotal = WardrobeInsightsCalculator.essentialsTotal();
        int essentialsOwned = WardrobeInsightsCalculator.computeEssentialsOwned(slots);
        int coveragePct = WardrobeInsightsCalculator.percent(essentialsOwned, essentialsTotal);
        int piecesInCloset = ctx.insightGarments().size();

        OutfitEvaluationReport baseline = evaluationPolicy.evaluate(ctx.evalGarments(), ctx.evalContext());
        int outfitsReadyCount = baseline.totalValidOutfits();

        int activePieces = (int) ctx.insightGarments().stream()
                .filter(g -> ctx.useSummary().wearCountsByGarmentId().getOrDefault(g.id(), 0) > 0)
                .count();
        int wornPct = WardrobeInsightsCalculator.percent(activePieces, piecesInCloset);

        List<GapView> activeGaps = evaluateActiveGaps(ctx, baseline);
        int gapsCount = activeGaps.size();
        int totalOutfitsUnlocked = activeGaps.stream().mapToInt(GapView::unlockedOutfitsCount).sum();
        boolean isComplete = essentialsOwned >= essentialsTotal && gapsCount == 0;

        LocalDate today = clock.instant().atZone(ZoneOffset.UTC).toLocalDate();
        List<UnwornItem> unwornItems = WardrobeInsightsCalculator.computeUnwornItems(
                ctx.insightGarments(),
                ctx.useSummary().wearCountsByGarmentId(),
                ctx.useSummary().lastWornDateByGarmentId(),
                today);
        String idleSummary = WardrobeInsightsCalculator.idleSummaryLabel(piecesInCloset, unwornItems.size());

        WardrobeDnaView dna = toDnaView(WardrobeInsightsCalculator.computeWardrobeDna(ctx.insightGarments()));
        List<PairedPiece> allPaired = WardrobeInsightsCalculator.computeMostPaired(
                ctx.insightGarments(), baseline.garmentPairingCounts(), InsightsCategoryFilter.all());
        List<PairedPieceView> mostPairedPreview = allPaired.stream()
                .limit(PREVIEW_LIMIT)
                .map(WardrobeInsightsService::toPairedView)
                .toList();
        List<UnwornItemView> unwornPreview = unwornItems.stream()
                .limit(PREVIEW_LIMIT)
                .map(WardrobeInsightsService::toUnwornView)
                .toList();

        List<AboutRowView> aboutRows = WardrobeInsightsCalculator.buildAboutRows(
                        piecesInCloset, essentialsOwned, essentialsTotal, gapsCount, unwornItems.size()).stream()
                .map(r -> new AboutRowView(r.id(), r.icon(), r.title(), r.subtitle()))
                .toList();

        RotationBalance rotation = WardrobeInsightsCalculator.computeRotationBalance(
                ctx.insightGarments(), ctx.useSummary().wearCountsByGarmentId());
        RewearSavings savings = WardrobeInsightsCalculator.computeRewearSavings(
                ctx.insightGarments(),
                ctx.useSummary().wearCountsByGarmentId(),
                ctx.useSummary().lastWornDateByGarmentId(),
                today);
        List<StyleBalanceSliceView> styleBalance = WardrobeInsightsCalculator.computeStyleBalance(
                        ctx.insightGarments(), baseline.garmentPairingCounts()).stream()
                .map(s -> new StyleBalanceSliceView(s.id(), s.label(), s.pct(), s.looksCount(),
                        s.filterStyle(), s.itemIds()))
                .toList();
        Versatility versatility = WardrobeInsightsCalculator.computeVersatility(
                ctx.insightGarments(), baseline.garmentPairingCounts());

        WidgetsView widgets = new WidgetsView(
                toRotationView(rotation),
                toSavingsView(savings),
                styleBalance,
                toVersatilityView(versatility));

        return new OverviewView(
                coveragePct,
                essentialsOwned,
                essentialsTotal,
                outfitsReadyCount,
                piecesInCloset,
                wornPct,
                gapsCount,
                totalOutfitsUnlocked,
                isComplete,
                idleSummary,
                slots.stream().map(WardrobeInsightsService::toSlotView).toList(),
                dna,
                mostPairedPreview,
                unwornPreview,
                activeGaps,
                aboutRows,
                widgets);
    }

    public CapsuleRotationView getCapsule(UUID accountId) {
        List<OwnedGarmentSnapshot> owned = wardrobeSnapshot.findCurrentGarments(accountId);
        List<InsightGarment> garments = owned.stream().map(WardrobeInsightsService::toInsightGarment).toList();
        ReportedUseSummary useSummary = reportedUseSummaryQuery.findSummary(accountId);
        LocalDate today = clock.instant().atZone(ZoneOffset.UTC).toLocalDate();

        List<SlotSummary> slots = WardrobeInsightsCalculator.computeSlots(garments);
        int essentialsTotal = WardrobeInsightsCalculator.essentialsTotal();
        int essentialsOwned = WardrobeInsightsCalculator.computeEssentialsOwned(slots);
        int missingCount = Math.max(0, essentialsTotal - essentialsOwned);

        List<UnwornItem> unwornItems = WardrobeInsightsCalculator.computeUnwornItems(
                garments,
                useSummary.wearCountsByGarmentId(),
                useSummary.lastWornDateByGarmentId(),
                today);
        String idleSummary = WardrobeInsightsCalculator.idleSummaryLabel(garments.size(), unwornItems.size());

        return new CapsuleRotationView(
                essentialsOwned,
                essentialsTotal,
                missingCount,
                unwornItems.size(),
                idleSummary,
                slots.stream().map(WardrobeInsightsService::toSlotView).toList(),
                unwornItems.stream().map(WardrobeInsightsService::toUnwornView).toList());
    }

    public MostPairedView getMostPaired(UUID accountId, String rawCategory) {
        InsightsCategoryFilter filter = InsightsCategoryFilter.parse(rawCategory);
        if (!filter.isValid()) {
            throw new InsightValidationException(List.of(
                    new InsightFieldViolation("category", "UNSUPPORTED_VALUE")));
        }
        LoadedContext ctx = loadContext(accountId);
        OutfitEvaluationReport baseline = evaluationPolicy.evaluate(ctx.evalGarments(), ctx.evalContext());
        List<PairedPiece> items = WardrobeInsightsCalculator.computeMostPaired(
                ctx.insightGarments(), baseline.garmentPairingCounts(), filter);
        return new MostPairedView(
                items.size(),
                items.stream().map(WardrobeInsightsService::toPairedView).toList());
    }

    public WardrobeDnaView getWardrobeDna(UUID accountId) {
        List<OwnedGarmentSnapshot> owned = wardrobeSnapshot.findCurrentGarments(accountId);
        List<InsightGarment> garments = owned.stream().map(WardrobeInsightsService::toInsightGarment).toList();
        return toDnaView(WardrobeInsightsCalculator.computeWardrobeDna(garments));
    }

    public GapView getGap(UUID accountId, String gapId) {
        GapCandidate candidate = CapsuleGapCatalog.findById(gapId)
                .orElseThrow(() -> new GapNotFoundException(gapId));
        LoadedContext ctx = loadContext(accountId);
        OutfitEvaluationReport baseline = evaluationPolicy.evaluate(ctx.evalGarments(), ctx.evalContext());
        GapState state = ctx.statesByGapId().get(candidate.id());
        boolean wishlisted = state != null && state.wishlisted();
        return evaluateGap(candidate, ctx, baseline, wishlisted);
    }

    public MarkGapOwnedView markGapOwned(UUID accountId, String gapId) {
        GapCandidate candidate = CapsuleGapCatalog.findById(gapId)
                .orElseThrow(() -> new GapNotFoundException(gapId));
        GapState existing = gapStateRepository.find(accountId, candidate.id()).orElse(null);
        Instant now = clock.instant();
        boolean wishlisted = existing != null && existing.wishlisted();
        gapStateRepository.upsert(new GapState(accountId, candidate.id(), wishlisted, true, now));

        Map<String, GapState> states = mapStates(gapStateRepository.findByOwner(accountId));
        int remaining = (int) CapsuleGapCatalog.all().stream()
                .filter(c -> {
                    GapState s = states.get(c.id());
                    return s == null || !s.ownedMarked();
                })
                .count();
        return new MarkGapOwnedView(candidate.id(), remaining);
    }

    public GapView toggleWishlist(UUID accountId, String gapId) {
        GapCandidate candidate = CapsuleGapCatalog.findById(gapId)
                .orElseThrow(() -> new GapNotFoundException(gapId));
        GapState existing = gapStateRepository.find(accountId, candidate.id()).orElse(null);
        boolean nextWishlisted = existing == null || !existing.wishlisted();
        boolean ownedMarked = existing != null && existing.ownedMarked();
        gapStateRepository.upsert(new GapState(accountId, candidate.id(), nextWishlisted, ownedMarked, clock.instant()));

        LoadedContext ctx = loadContext(accountId);
        OutfitEvaluationReport baseline = evaluationPolicy.evaluate(ctx.evalGarments(), ctx.evalContext());
        return evaluateGap(candidate, ctx, baseline, nextWishlisted);
    }

    private LoadedContext loadContext(UUID accountId) {
        List<OwnedGarmentSnapshot> owned = wardrobeSnapshot.findCurrentGarments(accountId);
        PersonalContextSnapshot personalContext = personalContextSnapshot.findSnapshot(accountId);
        ReportedUseSummary useSummary = reportedUseSummaryQuery.findSummary(accountId);
        Map<String, GapState> states = mapStates(gapStateRepository.findByOwner(accountId));

        List<InsightGarment> insightGarments = owned.stream()
                .map(WardrobeInsightsService::toInsightGarment)
                .toList();
        List<EvaluationGarment> evalGarments = owned.stream()
                .map(WardrobeInsightsService::toEvaluationGarment)
                .toList();
        boolean useWeather = personalContext.weatherAwareSuggestions()
                && "CURRENT".equals(personalContext.weatherStatus());
        EvaluationContext evalContext = new EvaluationContext(
                personalContext.styleCodes(),
                personalContext.needPriorities(),
                useWeather ? personalContext.temperatureCelsius() : null,
                useWeather ? personalContext.weatherCondition() : null,
                Map.of(),
                Map.of(),
                useSummary.wearCountsByGarmentId());
        return new LoadedContext(insightGarments, evalGarments, evalContext, useSummary, states);
    }

    private List<GapView> evaluateActiveGaps(LoadedContext ctx, OutfitEvaluationReport baseline) {
        List<GapView> result = new ArrayList<>();
        for (GapCandidate candidate : CapsuleGapCatalog.all()) {
            GapState state = ctx.statesByGapId().get(candidate.id());
            if (state != null && state.ownedMarked()) {
                continue;
            }
            boolean wishlisted = state != null && state.wishlisted();
            result.add(evaluateGap(candidate, ctx, baseline, wishlisted));
        }
        result.sort(Comparator.comparingInt(GapView::unlockedOutfitsCount).reversed()
                .thenComparingInt(g -> catalogIndex(g.id())));
        return result;
    }

    private GapView evaluateGap(
            GapCandidate candidate,
            LoadedContext ctx,
            OutfitEvaluationReport baseline,
            boolean wishlisted) {
        List<EvaluationGarment> augmented = new ArrayList<>(ctx.evalGarments().size() + 1);
        augmented.addAll(ctx.evalGarments());
        augmented.add(toEvaluationGarment(candidate));

        OutfitEvaluationReport withCandidate = evaluationPolicy.evaluate(augmented, ctx.evalContext());
        int baseDelta = Math.max(0, withCandidate.totalValidOutfits() - baseline.totalValidOutfits());
        int pairingCount = withCandidate.garmentPairingCounts().getOrDefault(candidate.syntheticGarmentId(), 0);
        int unlockedOutfitsCount = baseDelta > 0 ? baseDelta : pairingCount;

        int matchedOwnedItems = WardrobeInsightsCalculator.countMatchedOwnedItems(candidate, ctx.insightGarments());
        List<EvaluatedCombo> combos = withCandidate.topOutfits().stream()
                .map(o -> new EvaluatedCombo(o.outfitId(), o.contextLabel(), o.garmentIds()))
                .toList();
        List<GapLookPreview> looks = WardrobeInsightsCalculator.buildGapLookPreviews(
                candidate, ctx.insightGarments(), combos);
        int extraPairedCount = Math.max(0, unlockedOutfitsCount - looks.size());

        List<GapLookPreviewView> lookViews = looks.stream()
                .map(l -> new GapLookPreviewView(l.id(), l.tag(), l.outfitId(), l.topName(),
                        l.bottomName(), l.proposedLabel()))
                .toList();

        return new GapView(
                candidate.id(),
                candidate.title(),
                WardrobeInsightsCalculator.categoryLabel(candidate.category()),
                candidate.estimatedPrice(),
                candidate.wearDuration(),
                candidate.thumbLabel(),
                unlockedOutfitsCount,
                matchedOwnedItems,
                extraPairedCount,
                wishlisted,
                candidate.icon(),
                lookViews);
    }

    private static int catalogIndex(String gapId) {
        List<GapCandidate> all = CapsuleGapCatalog.all();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).id().equals(gapId)) {
                return i;
            }
        }
        return Integer.MAX_VALUE;
    }

    private static Map<String, GapState> mapStates(List<GapState> states) {
        Map<String, GapState> map = new LinkedHashMap<>();
        for (GapState s : states) {
            map.put(s.gapId(), s);
        }
        return map;
    }

    private static InsightGarment toInsightGarment(OwnedGarmentSnapshot g) {
        return new InsightGarment(
                g.id(),
                g.displayName(),
                g.category(),
                g.subtype(),
                g.color(),
                g.materials(),
                g.pattern(),
                g.styles(),
                g.fit(),
                g.sleeveLength(),
                g.brand(),
                g.priceAmount(),
                g.hasPhoto(),
                g.createdAt());
    }

    private static EvaluationGarment toEvaluationGarment(OwnedGarmentSnapshot g) {
        return new EvaluationGarment(
                g.id(),
                g.displayName(),
                g.category(),
                g.subtype(),
                g.color(),
                g.materials(),
                g.pattern(),
                g.styles(),
                g.fit(),
                g.sleeveLength(),
                g.brand(),
                g.hasPhoto());
    }

    private static EvaluationGarment toEvaluationGarment(GapCandidate c) {
        return new EvaluationGarment(
                c.syntheticGarmentId(),
                c.thumbLabel(),
                c.category(),
                c.subtype(),
                c.color(),
                c.materials(),
                c.pattern(),
                c.styles(),
                c.fit(),
                c.sleeveLength(),
                null,
                false);
    }

    private static SlotSummaryView toSlotView(SlotSummary s) {
        return new SlotSummaryView(s.id(), s.label(), s.fullLabel(), s.category(), s.icon(),
                s.owned(), s.total(), s.warningLabel(), s.itemIds());
    }

    private static PairedPieceView toPairedView(PairedPiece p) {
        return new PairedPieceView(p.id(), p.itemId(), p.name(), p.category(), p.looksCount(), p.icon());
    }

    private static UnwornItemView toUnwornView(UnwornItem u) {
        return new UnwornItemView(u.id(), u.itemId(), u.name(), u.category(),
                u.idleLabel(), u.idleDays(), u.wearCount(), u.icon());
    }

    private static WardrobeDnaView toDnaView(DnaSummary dna) {
        return new WardrobeDnaView(
                dna.neutralPct(),
                dna.archetypeTitle(),
                dna.archetypeSummary(),
                dna.swatches().stream()
                        .map(s -> new ColorSwatchView(s.id(), s.name(), s.hex(), s.count(), s.pct(),
                                s.description(), s.closetFilterColor(), s.hasBorder(), s.itemIds()))
                        .toList(),
                dna.traits().stream()
                        .map(t -> new TraitView(t.id(), t.value(), t.label()))
                        .toList(),
                dna.fabrics().stream()
                        .map(f -> new BreakdownStatView(f.id(), f.name(), f.pct(), f.itemIds()))
                        .toList(),
                dna.seasons().stream()
                        .map(s -> new BreakdownStatView(s.id(), s.name(), s.pct(), s.itemIds()))
                        .toList());
    }

    private static RotationBalanceView toRotationView(RotationBalance r) {
        return new RotationBalanceView(
                r.balanceScorePct(),
                r.statusLabel(),
                r.avgWearsPerPiece(),
                r.activePiecesCount(),
                r.totalPiecesCount(),
                r.tiers().stream()
                        .map(t -> new RotationTierView(t.id(), t.label(), t.rangeLabel(), t.itemsCount(),
                                t.pct(), t.tone(), t.itemIds()))
                        .toList(),
                r.mostRepeated() == null
                        ? null
                        : new RotationHighlightView(r.mostRepeated().itemId(), r.mostRepeated().name(),
                                r.mostRepeated().wearCount()),
                r.leastWorn() == null
                        ? null
                        : new RotationHighlightView(r.leastWorn().itemId(), r.leastWorn().name(),
                                r.leastWorn().wearCount()));
    }

    private static RewearSavingsView toSavingsView(RewearSavings s) {
        return new RewearSavingsView(
                s.totalSavedAmount(),
                s.monthlySavedAmount(),
                s.rewearCount(),
                s.monthlyRewearCount(),
                s.avgSavedPerRewear(),
                s.savingsGoalAmount(),
                s.topSaverPieceName(),
                s.topSaverRewearCount(),
                s.topSaverAmount(),
                s.topSaverItemId());
    }

    private static VersatilityView toVersatilityView(Versatility v) {
        return new VersatilityView(
                v.avgLooksPerPiece(),
                v.reusablePiecesPct(),
                v.categories().stream()
                        .map(c -> new VersatilityCategoryStatView(c.id(), c.label(), c.pct(), c.avgLooks(),
                                c.filterCategory(), c.itemIds()))
                        .toList());
    }

    private record LoadedContext(
            List<InsightGarment> insightGarments,
            List<EvaluationGarment> evalGarments,
            EvaluationContext evalContext,
            ReportedUseSummary useSummary,
            Map<String, GapState> statesByGapId) {
    }
}
