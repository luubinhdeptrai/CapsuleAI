package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitFeedbackRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitRepository;
import com.capsuleai.outfitadviceanduse.application.ports.SavedLookRepository;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitRepository;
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
import com.capsuleai.outfitadviceanduse.domain.SharedOutfit;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Shared read-assembly helper used by Home, Outfits, Profile, and Stylist Chat services. */
public final class OutfitAssemblySupport {

    public record AccountSnapshot(
            UUID accountId,
            Optional<AccountIdentitySummary> identity,
            PersonalContextSnapshot context,
            List<OwnedGarmentSnapshot> currentGarments,
            Map<UUID, OwnedGarmentSnapshot> garmentsById,
            List<OutfitEvaluator.GarmentInput> garmentInputs,
            List<SavedOutfit> userOutfits,
            Map<String, FeedbackSentiment> feedbackByKey,
            Map<String, SavedLook> savedLooksByKey,
            Set<UUID> savedOutfitIds,
            List<WearEvent> wearEvents,
            OutfitEvaluator.ScoringContext scoringContext) {

        public String greetingName() {
            return identity
                    .map(id -> {
                        if (id.displayName() != null && !id.displayName().isBlank()) {
                            return id.displayName().trim();
                        }
                        int at = id.email().indexOf('@');
                        return at > 0 ? id.email().substring(0, at) : "there";
                    })
                    .orElse("there");
        }

        public String creatorDisplayName() {
            return identity
                    .map(id -> id.displayName() != null && !id.displayName().isBlank()
                            ? id.displayName().trim()
                            : id.handle())
                    .orElse("You");
        }
    }

    public record ResolvedOutfit(
            OutfitView view,
            String outfitKey,
            List<UUID> garmentIds,
            boolean userCreated) {

        /** Shared by another user, so the caller owns none of its garments. */
        public boolean isCommunity() {
            return CommunityOutfitViews.POST_TYPE.equals(view.postType());
        }
    }

    private final CurrentAccountIdentity accountIdentity;
    private final CurrentPersonalContextSnapshot personalContext;
    private final CurrentWardrobeSnapshot wardrobeSnapshot;
    private final OutfitRepository outfits;
    private final SharedOutfitRepository sharedOutfits;
    private final OutfitFeedbackRepository feedback;
    private final SavedLookRepository savedLooks;
    private final WearEventRepository wearEvents;
    private final OutfitEvaluator evaluator;

    public OutfitAssemblySupport(
            CurrentAccountIdentity accountIdentity,
            CurrentPersonalContextSnapshot personalContext,
            CurrentWardrobeSnapshot wardrobeSnapshot,
            OutfitRepository outfits,
            SharedOutfitRepository sharedOutfits,
            OutfitFeedbackRepository feedback,
            SavedLookRepository savedLooks,
            WearEventRepository wearEvents,
            OutfitEvaluator evaluator) {
        this.accountIdentity = Objects.requireNonNull(accountIdentity, "accountIdentity");
        this.personalContext = Objects.requireNonNull(personalContext, "personalContext");
        this.wardrobeSnapshot = Objects.requireNonNull(wardrobeSnapshot, "wardrobeSnapshot");
        this.outfits = Objects.requireNonNull(outfits, "outfits");
        this.sharedOutfits = Objects.requireNonNull(sharedOutfits, "sharedOutfits");
        this.feedback = Objects.requireNonNull(feedback, "feedback");
        this.savedLooks = Objects.requireNonNull(savedLooks, "savedLooks");
        this.wearEvents = Objects.requireNonNull(wearEvents, "wearEvents");
        this.evaluator = Objects.requireNonNull(evaluator, "evaluator");
    }

    public AccountSnapshot loadSnapshot(UUID accountId) {
        Optional<AccountIdentitySummary> identity = accountIdentity.findByAccountId(accountId);
        PersonalContextSnapshot ctx = personalContext.findSnapshot(accountId);
        List<OwnedGarmentSnapshot> current = wardrobeSnapshot.findCurrentGarments(accountId);
        Map<UUID, OwnedGarmentSnapshot> garmentsById = new LinkedHashMap<>();
        for (OwnedGarmentSnapshot g : current) {
            garmentsById.put(g.id(), g);
        }
        List<OutfitEvaluator.GarmentInput> inputs = current.stream()
                .map(OutfitAssemblySupport::toGarmentInput)
                .toList();

        List<SavedOutfit> userOutfits = outfits.findAllByOwner(accountId);
        List<OutfitFeedback> feedbackRows = feedback.findAllByOwner(accountId);
        Map<String, FeedbackSentiment> feedbackByKey = new LinkedHashMap<>();
        for (OutfitFeedback row : feedbackRows) {
            feedbackByKey.put(row.outfitKey(), row.sentiment());
        }

        List<SavedLook> savedRows = savedLooks.findAllByOwner(accountId);
        Map<String, SavedLook> savedByKey = new LinkedHashMap<>();
        Set<UUID> savedIds = new HashSet<>();
        for (SavedLook row : savedRows) {
            savedByKey.put(row.outfitKey(), row);
            if (!row.garmentIds().isEmpty()) {
                savedIds.add(OutfitKey.deterministicId(row.garmentIds()));
            }
            try {
                savedIds.add(UUID.fromString(row.outfitKey()));
            } catch (IllegalArgumentException ignored) {
                // Multi-UUID canonical key rather than a single UUID string.
            }
        }

        List<WearEvent> events = wearEvents.findAllByOwner(accountId);
        Map<UUID, Integer> wearCounts = new LinkedHashMap<>();
        for (WearEvent event : events) {
            for (WearEventGarment g : event.garments()) {
                wearCounts.merge(g.garmentId(), 1, Integer::sum);
            }
        }

        Map<UUID, SavedOutfit> userOutfitsById = new HashMap<>();
        for (SavedOutfit o : userOutfits) {
            userOutfitsById.put(o.id(), o);
        }

        Map<UUID, Integer> likedCounts = new LinkedHashMap<>();
        Map<UUID, Integer> dislikedCounts = new LinkedHashMap<>();
        for (OutfitFeedback row : feedbackRows) {
            Collection<UUID> ids = extractGarmentIdsFromFeedbackKey(row.outfitKey(), userOutfitsById, savedByKey);
            Map<UUID, Integer> target = row.sentiment() == FeedbackSentiment.LIKE ? likedCounts : dislikedCounts;
            for (UUID gid : ids) {
                target.merge(gid, 1, Integer::sum);
            }
        }

        Double effectiveTemp = ctx.weatherAwareSuggestions() && "CURRENT".equals(ctx.weatherStatus())
                ? ctx.temperatureCelsius()
                : null;
        String effectiveCondition = ctx.weatherAwareSuggestions() && "CURRENT".equals(ctx.weatherStatus())
                ? ctx.weatherCondition()
                : null;

        OutfitEvaluator.ScoringContext scoringContext = new OutfitEvaluator.ScoringContext(
                ctx.styleCodes(),
                ctx.needPriorities(),
                effectiveTemp,
                effectiveCondition,
                likedCounts,
                dislikedCounts,
                wearCounts);

        return new AccountSnapshot(
                accountId, identity, ctx, current, garmentsById, inputs, userOutfits,
                feedbackByKey, savedByKey, savedIds, events, scoringContext);
    }

    public OutfitEvaluator.Result evaluate(AccountSnapshot snapshot) {
        return evaluator.evaluate(snapshot.garmentInputs(), snapshot.scoringContext());
    }

    public OutfitEvaluator.Result evaluate(AccountSnapshot snapshot, int maxTop) {
        return evaluator.evaluate(snapshot.garmentInputs(), snapshot.scoringContext(), maxTop);
    }

    public OutfitEvaluator.Candidate scoreSingle(List<OutfitEvaluator.GarmentInput> combo, AccountSnapshot snapshot) {
        return evaluator.scoreSingle(combo, snapshot.scoringContext());
    }

    public List<OutfitEvaluator.GarmentInput> shuffleSlot(
            List<OutfitEvaluator.GarmentInput> current,
            OutfitSlot slot,
            AccountSnapshot snapshot) {
        return evaluator.shuffleSlot(current, slot, snapshot.garmentInputs(), snapshot.scoringContext());
    }

    public OutfitView toView(SavedOutfit outfit, AccountSnapshot snapshot) {
        String idKey = outfit.id().toString();
        String canonicalKey = OutfitKey.canonical(outfit.garments().stream().map(SavedOutfitGarment::garmentId).toList());
        FeedbackSentiment sentiment = lookupFeedback(snapshot, idKey, canonicalKey);
        boolean saved = snapshot.savedLooksByKey().containsKey(idKey)
                || snapshot.savedLooksByKey().containsKey(canonicalKey)
                || snapshot.savedOutfitIds().contains(outfit.id());
        List<OutfitPieceView> pieces = outfit.garments().stream()
                .sorted(Comparator.comparingInt(SavedOutfitGarment::displayOrder))
                .map(g -> {
                    OwnedGarmentSnapshot live = snapshot.garmentsById().get(g.garmentId());
                    return new OutfitPieceView(
                            g.garmentId(),
                            g.garmentId(),
                            live != null ? live.displayName() : g.snapshotName(),
                            g.slotRole().name(),
                            live != null ? live.category() : g.snapshotCategory(),
                            live != null ? live.subtype() : g.snapshotSubtype(),
                            live != null ? live.color() : g.snapshotColor(),
                            live != null ? live.brand() : g.snapshotBrand(),
                            live != null && live.hasPhoto());
                })
                .toList();
        return new OutfitView(
                outfit.id(),
                idKey,
                outfit.title(),
                outfit.contextLabel(),
                outfit.matchScore(),
                outfit.summary(),
                outfit.origin().name(),
                snapshot.creatorDisplayName(),
                snapshot.context().locationLabel(),
                sentiment == FeedbackSentiment.LIKE ? 1 : 0,
                0,
                outfit.origin() == OutfitOrigin.USER_CREATED ? "USER_OUTFIT" : "GENERATED",
                sentiment == null ? null : sentiment.name(),
                saved,
                outfit.sharedAt() != null,
                pieces);
    }

    public OutfitView toView(OutfitEvaluator.Candidate candidate, AccountSnapshot snapshot) {
        String idKey = candidate.outfitId().toString();
        FeedbackSentiment sentiment = lookupFeedback(snapshot, idKey, candidate.outfitKey());
        boolean saved = snapshot.savedLooksByKey().containsKey(candidate.outfitKey())
                || snapshot.savedLooksByKey().containsKey(idKey)
                || snapshot.savedOutfitIds().contains(candidate.outfitId());
        List<OutfitPieceView> pieces = candidate.garmentIds().stream()
                .map(snapshot.garmentsById()::get)
                .filter(Objects::nonNull)
                .map(g -> new OutfitPieceView(
                        g.id(),
                        g.id(),
                        g.displayName(),
                        OutfitSlot.fromCategory(g.category()).name(),
                        g.category(),
                        g.subtype(),
                        g.color(),
                        g.brand(),
                        g.hasPhoto()))
                .toList();
        return new OutfitView(
                candidate.outfitId(),
                candidate.outfitKey(),
                candidate.title(),
                candidate.contextLabel(),
                candidate.matchScore(),
                candidate.summary(),
                OutfitOrigin.GENERATED_SNAPSHOT.name(),
                "CapsuleAI",
                snapshot.context().locationLabel(),
                sentiment == FeedbackSentiment.LIKE ? 1 : 0,
                0,
                "GENERATED",
                sentiment == null ? null : sentiment.name(),
                saved,
                false,
                pieces);
    }

    public Optional<ResolvedOutfit> resolveOutfit(AccountSnapshot snapshot, String rawOutfitId) {
        if (rawOutfitId == null || rawOutfitId.isBlank()) {
            return Optional.empty();
        }
        String trimmed = rawOutfitId.trim();
        UUID parsedUuid = parseUuidOrNull(trimmed);

        // 1. User-created outfit owned by caller
        if (parsedUuid != null) {
            for (SavedOutfit outfit : snapshot.userOutfits()) {
                if (outfit.id().equals(parsedUuid)) {
                    List<UUID> gids = outfit.garments().stream().map(SavedOutfitGarment::garmentId).toList();
                    return Optional.of(new ResolvedOutfit(toView(outfit, snapshot), outfit.id().toString(), gids, true));
                }
            }
        }

        // 2. Outfit another user has shared
        if (parsedUuid != null) {
            Optional<SharedOutfit> shared = sharedOutfits.findById(snapshot.accountId(), parsedUuid);
            if (shared.isPresent()) {
                return Optional.of(resolveShared(shared.get()));
            }
        }

        // 3. Generated outfits (search all evaluated combinations, not just top 20)
        OutfitEvaluator.Result evaluated = evaluate(snapshot);
        for (OutfitEvaluator.Candidate candidate : evaluated.allEvaluatedOutfits()) {
            boolean matches = (parsedUuid != null && candidate.outfitId().equals(parsedUuid))
                    || candidate.outfitKey().equals(trimmed);
            if (matches) {
                return Optional.of(new ResolvedOutfit(
                        toView(candidate, snapshot), candidate.outfitKey(), candidate.garmentIds(), false));
            }
        }

        // 4. Saved look owned by caller (e.g. from a shuffled combo or older closet state)
        for (SavedLook saved : snapshot.savedLooksByKey().values()) {
            UUID detId = saved.garmentIds().isEmpty() ? null : OutfitKey.deterministicId(saved.garmentIds());
            boolean matches = saved.outfitKey().equals(trimmed)
                    || (parsedUuid != null && parsedUuid.equals(detId));
            if (matches) {
                List<OutfitPieceView> pieces = saved.garmentIds().stream()
                        .map(snapshot.garmentsById()::get)
                        .filter(Objects::nonNull)
                        .map(g -> new OutfitPieceView(
                                g.id(),
                                g.id(),
                                g.displayName(),
                                OutfitSlot.fromCategory(g.category()).name(),
                                g.category(),
                                g.subtype(),
                                g.color(),
                                g.brand(),
                                g.hasPhoto()))
                        .toList();
                if (pieces.isEmpty() && parseUuidOrNull(saved.outfitKey()) != null) {
                    // Saved from an outfit that has since been withdrawn by its creator.
                    continue;
                }
                UUID id = detId != null ? detId : OutfitKey.deterministicIdFromKey(saved.outfitKey());
                FeedbackSentiment sentiment = lookupFeedback(snapshot, id.toString(), saved.outfitKey());
                List<OutfitEvaluator.GarmentInput> liveInputs = saved.garmentIds().stream()
                        .map(snapshot.garmentsById()::get)
                        .filter(Objects::nonNull)
                        .map(OutfitAssemblySupport::toGarmentInput)
                        .toList();
                int score = liveInputs.isEmpty() ? 70 : scoreSingle(liveInputs, snapshot).matchScore();
                String summary = liveInputs.isEmpty()
                        ? "Saved look from your wardrobe history."
                        : scoreSingle(liveInputs, snapshot).summary();
                OutfitView view = new OutfitView(
                        id,
                        saved.outfitKey(),
                        saved.title(),
                        saved.contextLabel(),
                        score,
                        summary,
                        OutfitOrigin.GENERATED_SNAPSHOT.name(),
                        "CapsuleAI",
                        snapshot.context().locationLabel(),
                        sentiment == FeedbackSentiment.LIKE ? 1 : 0,
                        0,
                        "GENERATED",
                        sentiment == null ? null : sentiment.name(),
                        true,
                        false,
                        pieces);
                return Optional.of(new ResolvedOutfit(view, saved.outfitKey(), saved.garmentIds(), false));
            }
        }

        return Optional.empty();
    }

    private ResolvedOutfit resolveShared(SharedOutfit shared) {
        AccountIdentitySummary creator = accountIdentity.findByAccountId(shared.outfit().ownerAccountId()).orElse(null);
        return new ResolvedOutfit(
                CommunityOutfitViews.toView(shared, creator),
                shared.outfit().id().toString(),
                shared.outfit().garments().stream().map(SavedOutfitGarment::garmentId).toList(),
                false);
    }

    public List<OwnedGarmentSnapshot> resolveOwnedGarmentsOrThrow(UUID accountId, List<UUID> requestedIds) {
        List<UUID> uniqueIds = requestedIds.stream().distinct().toList();
        List<OwnedGarmentSnapshot> found = wardrobeSnapshot.findCurrentGarmentsByIds(accountId, uniqueIds);
        if (found.size() != uniqueIds.size()) {
            throw OutfitNotFoundException.garmentNotFound();
        }
        Map<UUID, OwnedGarmentSnapshot> byId = new LinkedHashMap<>();
        for (OwnedGarmentSnapshot g : found) {
            byId.put(g.id(), g);
        }
        List<OwnedGarmentSnapshot> ordered = new ArrayList<>();
        for (UUID id : uniqueIds) {
            ordered.add(byId.get(id));
        }
        return ordered;
    }

    public static OutfitEvaluator.GarmentInput toGarmentInput(OwnedGarmentSnapshot g) {
        return new OutfitEvaluator.GarmentInput(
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

    public static boolean matchesContext(String contextLabel, String requestedContext) {
        if (requestedContext == null || requestedContext.isBlank()
                || "ALL".equalsIgnoreCase(requestedContext.trim())) {
            return true;
        }
        String needle = requestedContext.trim().toLowerCase(Locale.ROOT);
        return contextLabel != null && contextLabel.toLowerCase(Locale.ROOT).contains(needle);
    }

    private static FeedbackSentiment lookupFeedback(AccountSnapshot snapshot, String idKey, String canonicalKey) {
        FeedbackSentiment byCanonical = snapshot.feedbackByKey().get(canonicalKey);
        if (byCanonical != null) {
            return byCanonical;
        }
        return snapshot.feedbackByKey().get(idKey);
    }

    private static Collection<UUID> extractGarmentIdsFromFeedbackKey(
            String key,
            Map<UUID, SavedOutfit> userOutfitsById,
            Map<String, SavedLook> savedByKey) {
        if (key == null || key.isBlank()) {
            return List.of();
        }
        if (key.contains(",")) {
            Set<UUID> ids = new LinkedHashSet<>();
            for (String part : key.split(",")) {
                UUID id = parseUuidOrNull(part.trim());
                if (id != null) {
                    ids.add(id);
                }
            }
            return ids;
        }
        UUID single = parseUuidOrNull(key.trim());
        if (single != null && userOutfitsById.containsKey(single)) {
            return userOutfitsById.get(single).garments().stream().map(SavedOutfitGarment::garmentId).toList();
        }
        SavedLook look = savedByKey.get(key);
        return look == null ? List.of() : look.garmentIds();
    }

    private static UUID parseUuidOrNull(String value) {
        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }
}
