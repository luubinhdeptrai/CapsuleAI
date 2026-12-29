package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.application.ports.OutfitFeedbackRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitTransactions;
import com.capsuleai.outfitadviceanduse.application.ports.SavedLookRepository;
import com.capsuleai.outfitadviceanduse.application.ports.TryOnPreviewRepository;
import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.FeedbackSentiment;
import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import com.capsuleai.outfitadviceanduse.domain.OutfitFeedback;
import com.capsuleai.outfitadviceanduse.domain.OutfitKey;
import com.capsuleai.outfitadviceanduse.domain.OutfitOrigin;
import com.capsuleai.outfitadviceanduse.domain.OutfitSlot;
import com.capsuleai.outfitadviceanduse.domain.SavedLook;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfit;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfitGarment;
import com.capsuleai.outfitadviceanduse.domain.TryOnPreview;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Use cases for outfits: browse, create, detail, delete, shuffle, feedback, save, and try-on preview. */
public final class OutfitService {

    private static final int DEFAULT_LIMIT = 24;
    private static final int MAX_LIMIT = 50;

    private final OutfitAssemblySupport assembly;
    private final OutfitRepository outfits;
    private final OutfitFeedbackRepository feedback;
    private final SavedLookRepository savedLooks;
    private final WearEventRepository wearEvents;
    private final TryOnPreviewRepository tryOnPreviews;
    private final OutfitTransactions transactions;
    private final Clock clock;

    public OutfitService(
            OutfitAssemblySupport assembly,
            OutfitRepository outfits,
            OutfitFeedbackRepository feedback,
            SavedLookRepository savedLooks,
            WearEventRepository wearEvents,
            TryOnPreviewRepository tryOnPreviews,
            OutfitTransactions transactions,
            Clock clock) {
        this.assembly = Objects.requireNonNull(assembly, "assembly");
        this.outfits = Objects.requireNonNull(outfits, "outfits");
        this.feedback = Objects.requireNonNull(feedback, "feedback");
        this.savedLooks = Objects.requireNonNull(savedLooks, "savedLooks");
        this.wearEvents = Objects.requireNonNull(wearEvents, "wearEvents");
        this.tryOnPreviews = Objects.requireNonNull(tryOnPreviews, "tryOnPreviews");
        this.transactions = Objects.requireNonNull(transactions, "transactions");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public List<OutfitView> listOutfits(UUID accountId, String contextFilter, Integer requestedLimit) {
        int limit = requestedLimit == null ? DEFAULT_LIMIT : Math.max(1, Math.min(MAX_LIMIT, requestedLimit));
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        List<OutfitView> results = new ArrayList<>();

        for (SavedOutfit userOutfit : snapshot.userOutfits()) {
            OutfitView view = assembly.toView(userOutfit, snapshot);
            if (OutfitAssemblySupport.matchesContext(view.contextLabel(), contextFilter)) {
                results.add(view);
            }
        }
        OutfitEvaluator.Result evaluated = assembly.evaluate(snapshot, MAX_LIMIT);
        for (OutfitEvaluator.Candidate candidate : evaluated.topOutfits()) {
            OutfitView view = assembly.toView(candidate, snapshot);
            if (OutfitAssemblySupport.matchesContext(view.contextLabel(), contextFilter)) {
                results.add(view);
            }
        }
        return results.stream().limit(limit).toList();
    }

    public List<OutfitView> findByGarment(UUID accountId, UUID garmentId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        List<OutfitView> results = new ArrayList<>();

        for (SavedOutfit outfit : outfits.findByGarmentId(accountId, garmentId)) {
            results.add(assembly.toView(outfit, snapshot));
        }
        OutfitEvaluator.Result evaluated = assembly.evaluate(snapshot, MAX_LIMIT);
        for (OutfitEvaluator.Candidate candidate : evaluated.allEvaluatedOutfits()) {
            if (candidate.garmentIds().contains(garmentId)) {
                results.add(assembly.toView(candidate, snapshot));
            }
        }
        return results.stream().limit(DEFAULT_LIMIT).toList();
    }

    public OutfitView getOutfit(UUID accountId, String outfitId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        return assembly.resolveOutfit(snapshot, outfitId)
                .map(OutfitAssemblySupport.ResolvedOutfit::view)
                .orElseThrow(OutfitNotFoundException::outfitNotFound);
    }

    public OutfitView createOutfit(CreateOutfitCommand command) {
        List<OwnedGarmentSnapshot> owned = assembly.resolveOwnedGarmentsOrThrow(
                command.ownerAccountId(), command.garmentIds());
        List<OwnedGarmentSnapshot> ordered = owned.stream()
                .sorted(Comparator.comparingInt((OwnedGarmentSnapshot g) -> OutfitSlot.fromCategory(g.category()).displayOrder())
                        .thenComparing(g -> g.id().toString()))
                .toList();

        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(command.ownerAccountId());
        List<OutfitEvaluator.GarmentInput> inputs = ordered.stream()
                .map(OutfitAssemblySupport::toGarmentInput)
                .toList();
        OutfitEvaluator.Candidate scored = assembly.scoreSingle(inputs, snapshot);

        Instant now = clock.instant();
        UUID outfitId = UUID.randomUUID();
        List<SavedOutfitGarment> savedGarments = new ArrayList<>();
        for (int i = 0; i < ordered.size(); i++) {
            OwnedGarmentSnapshot g = ordered.get(i);
            savedGarments.add(new SavedOutfitGarment(
                    g.id(),
                    OutfitSlot.fromCategory(g.category()),
                    i + 1,
                    g.displayName(),
                    g.category(),
                    g.subtype(),
                    g.color(),
                    g.brand()));
        }

        SavedOutfit outfit = new SavedOutfit(
                outfitId,
                command.ownerAccountId(),
                command.title().trim(),
                command.contextLabel().trim(),
                scored.summary(),
                OutfitOrigin.USER_CREATED,
                scored.matchScore(),
                savedGarments,
                now,
                now,
                null);

        transactions.inTransaction(() -> {
            outfits.insert(outfit);
            if (command.wearToday()) {
                LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
                List<WearEventGarment> wearGarments = ordered.stream()
                        .map(g -> new WearEventGarment(g.id(), g.displayName(), g.category(), g.color()))
                        .toList();
                wearEvents.insert(new WearEvent(
                        UUID.randomUUID(),
                        command.ownerAccountId(),
                        outfitId,
                        outfit.title(),
                        today,
                        wearGarments,
                        now,
                        now));
            }
            return null;
        });

        return assembly.toView(outfit, snapshot);
    }

    public void deleteOutfit(UUID accountId, UUID outfitId) {
        boolean deleted = outfits.deleteById(accountId, outfitId);
        if (!deleted) {
            throw OutfitNotFoundException.outfitNotFound();
        }
    }

    /** Shows one of the caller's own outfits to other users. Sharing it again keeps its place in the feed. */
    public void shareOutfit(UUID accountId, UUID outfitId) {
        if (!outfits.share(accountId, outfitId, clock.instant())) {
            throw OutfitNotFoundException.outfitNotFound();
        }
    }

    /** Withdraws an outfit from other users; it stays with its owner. */
    public void unshareOutfit(UUID accountId, UUID outfitId) {
        if (!outfits.unshare(accountId, outfitId)) {
            throw OutfitNotFoundException.outfitNotFound();
        }
    }

    public OutfitView shuffleOutfit(UUID accountId, String outfitId, OutfitSlot slot) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        OutfitAssemblySupport.ResolvedOutfit resolved = assembly.resolveOutfit(snapshot, outfitId)
                .orElseThrow(OutfitNotFoundException::outfitNotFound);

        List<OutfitEvaluator.GarmentInput> currentInputs = resolved.garmentIds().stream()
                .map(snapshot.garmentsById()::get)
                .filter(Objects::nonNull)
                .map(OutfitAssemblySupport::toGarmentInput)
                .toList();
        if (currentInputs.isEmpty()) {
            return resolved.view();
        }

        List<OutfitEvaluator.GarmentInput> shuffled = assembly.shuffleSlot(currentInputs, slot, snapshot);
        OutfitEvaluator.Candidate candidate = assembly.scoreSingle(shuffled, snapshot);
        return assembly.toView(candidate, snapshot);
    }

    public OutfitFeedback recordFeedback(UUID accountId, String outfitId, FeedbackSentiment sentiment) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        OutfitAssemblySupport.ResolvedOutfit resolved = assembly.resolveOutfit(snapshot, outfitId)
                .orElseThrow(OutfitNotFoundException::outfitNotFound);
        if (resolved.isCommunity() && sentiment == FeedbackSentiment.DISLIKE) {
            throw OutfitValidationException.single("sentiment", "UNSUPPORTED_VALUE");
        }
        return feedback.upsert(accountId, resolved.outfitKey(), sentiment, clock.instant());
    }

    public void clearFeedback(UUID accountId, String outfitId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        feedback.delete(accountId, outfitId);
        assembly.resolveOutfit(snapshot, outfitId)
                .ifPresent(resolved -> feedback.delete(accountId, resolved.outfitKey()));
    }

    public SavedLook saveLook(UUID accountId, String outfitId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        OutfitAssemblySupport.ResolvedOutfit resolved = assembly.resolveOutfit(snapshot, outfitId)
                .orElseThrow(OutfitNotFoundException::outfitNotFound);
        SavedLook look = new SavedLook(
                accountId,
                resolved.outfitKey(),
                resolved.view().title(),
                resolved.view().contextLabel(),
                resolved.garmentIds(),
                clock.instant());
        return savedLooks.upsert(look);
    }

    public void unsaveLook(UUID accountId, String outfitId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        savedLooks.delete(accountId, outfitId);
        assembly.resolveOutfit(snapshot, outfitId)
                .ifPresent(resolved -> savedLooks.delete(accountId, resolved.outfitKey()));
    }

    public TryOnPreview createTryOnPreview(UUID accountId, String outfitId, String modelPreset) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        OutfitAssemblySupport.ResolvedOutfit resolved = assembly.resolveOutfit(snapshot, outfitId)
                .orElseThrow(OutfitNotFoundException::outfitNotFound);
        String preset = (modelPreset == null || modelPreset.isBlank()) ? "GENERIC_NEUTRAL" : modelPreset.trim();
        String summary = "Prepared " + preset + " try-on preview for \"" + resolved.view().title()
                + "\" (" + resolved.garmentIds().size() + " pieces).";
        TryOnPreview preview = new TryOnPreview(
                UUID.randomUUID(),
                accountId,
                outfitId,
                preset,
                "READY",
                summary,
                resolved.garmentIds(),
                clock.instant());
        tryOnPreviews.insert(preview);
        return preview;
    }

    public static String canonicalKeyFor(List<UUID> garmentIds) {
        return OutfitKey.canonical(garmentIds);
    }
}
