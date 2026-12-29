package com.capsuleai.outfitadviceanduse.domain;

import java.util.ArrayList;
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

/**
 * Pure deterministic outfit evaluation, compatibility, scoring, and slot-shuffle engine.
 *
 * <p>Valid complete outfits follow:
 * <ul>
 *   <li>({@code TOPS} + ({@code PANTS} | {@code SKIRTS}) + {@code SHOES}), optionally plus
 *       {@code OUTERWEAR}, {@code BAGS}, {@code HEADWEAR}.</li>
 *   <li>({@code DRESSES_JUMPSUITS} + {@code SHOES}), optionally plus
 *       {@code OUTERWEAR}, {@code BAGS}, {@code HEADWEAR}.</li>
 * </ul>
 * When a closet lacks shoes or a full 3-piece combination, the engine falls back gracefully to
 * 2-piece complementary pairs ({@code TOPS} + ({@code PANTS} | {@code SKIRTS}),
 * {@code TOPS} + {@code OUTERWEAR}, or {@code DRESSES_JUMPSUITS} + {@code OUTERWEAR}) clearly marked
 * with a lower base completeness score.
 */
public final class OutfitEvaluator {

    private static final int MAX_COMBINATIONS_EXAMINED = 240;
    private static final int MAX_TOP_OUTFITS = 20;
    private static final int MAX_PER_BUCKET = 8;

    private static final Set<String> NEUTRAL_COLORS = Set.of(
            "WHITE", "IVORY", "BEIGE", "LIGHT_GRAY", "DARK_GRAY", "BLACK",
            "NAVY", "KHAKI", "CAMEL", "BROWN", "DARK_BROWN", "OLIVE", "DARK_OLIVE",
            "GOLD", "SILVER");

    private static final Set<String> COOL_COLORS = Set.of(
            "CYAN", "SKY_BLUE", "BLUE", "NAVY", "TEAL", "LIGHT_GREEN", "GREEN",
            "OLIVE", "DARK_OLIVE", "LAVENDER", "PURPLE");

    private static final Set<String> WARM_COLORS = Set.of(
            "LIGHT_YELLOW", "YELLOW", "TURMERIC", "ORANGE", "CORAL", "RED", "PINK",
            "HOT_PINK", "BURGUNDY", "MAGENTA", "CAMEL", "BROWN", "DARK_BROWN");

    private static final Set<String> WARM_MATERIALS = Set.of(
            "WOOL", "CASHMERE", "DOWN", "FUR", "CORDUROY", "VELVET", "ALPACA", "MOHAIR", "ANGORA", "TWEED");

    private static final Set<String> BREATHABLE_MATERIALS = Set.of(
            "LINEN", "COTTON", "LYOCELL", "SILK", "VISCOSE", "RAYON", "CHIFFON", "CUPRO");

    private static final Set<String> RAIN_FRIENDLY_MATERIALS = Set.of(
            "NYLON", "POLYESTER", "LEATHER");

    private static final Map<String, Set<String>> PROFILE_STYLE_TO_GARMENT_STYLES = Map.of(
            "MINIMAL", Set.of("MINIMALIST", "CLASSIC"),
            "CASUAL", Set.of("CASUAL", "COMFORTABLE"),
            "SMART_CASUAL", Set.of("BUSINESS_CASUAL", "MODERN", "CLASSIC"),
            "CLASSIC", Set.of("CLASSIC", "MINIMALIST"),
            "STREETWEAR", Set.of("STREET", "TRENDY"),
            "SPORTY", Set.of("SPORTY", "ATHLEISURE"),
            "FORMAL", Set.of("FORMAL", "DRESSY", "LUXURY"));

    public record GarmentInput(
            UUID id,
            String displayName,
            String category,
            String subtype,
            String color,
            List<String> materials,
            String pattern,
            List<String> styles,
            String fit,
            String sleeveLength,
            String brand,
            boolean hasPhoto) {

        public GarmentInput {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(displayName, "displayName");
            Objects.requireNonNull(category, "category");
            Objects.requireNonNull(color, "color");
            materials = materials == null ? List.of() : List.copyOf(materials);
            styles = styles == null ? List.of() : List.copyOf(styles);
        }
    }

    public record ScoringContext(
            Set<String> styleCodes,
            Map<String, Integer> needPriorities,
            Double temperatureCelsius,
            String weatherCondition,
            Map<UUID, Integer> likedGarmentCounts,
            Map<UUID, Integer> dislikedGarmentCounts,
            Map<UUID, Integer> wearCountsByGarmentId) {

        public ScoringContext {
            styleCodes = styleCodes == null ? Set.of() : Set.copyOf(styleCodes);
            needPriorities = needPriorities == null ? Map.of() : Map.copyOf(needPriorities);
            likedGarmentCounts = likedGarmentCounts == null ? Map.of() : Map.copyOf(likedGarmentCounts);
            dislikedGarmentCounts = dislikedGarmentCounts == null ? Map.of() : Map.copyOf(dislikedGarmentCounts);
            wearCountsByGarmentId = wearCountsByGarmentId == null ? Map.of() : Map.copyOf(wearCountsByGarmentId);
        }

        public static ScoringContext empty() {
            return new ScoringContext(Set.of(), Map.of(), null, null, Map.of(), Map.of(), Map.of());
        }
    }

    public record Candidate(
            UUID outfitId,
            String outfitKey,
            String title,
            String contextLabel,
            int matchScore,
            String summary,
            List<UUID> garmentIds) {
    }

    public record Result(
            int totalValidOutfits,
            List<Candidate> topOutfits,
            List<Candidate> allEvaluatedOutfits,
            Map<UUID, Integer> garmentPairingCounts) {
    }

    public Result evaluate(List<GarmentInput> garments, ScoringContext context) {
        return evaluate(garments, context, MAX_TOP_OUTFITS);
    }

    public Result evaluate(List<GarmentInput> garments, ScoringContext context, int maxTop) {
        if (garments == null || garments.isEmpty()) {
            return new Result(0, List.of(), List.of(), Map.of());
        }
        ScoringContext ctx = context == null ? ScoringContext.empty() : context;

        // Deterministic ordering before bucketing so IDs and tie-breaks are 100% stable.
        List<GarmentInput> sorted = garments.stream()
                .sorted(Comparator.comparing(g -> g.id().toString()))
                .toList();

        List<GarmentInput> tops = filterCategory(sorted, "TOPS");
        List<GarmentInput> bottoms = sorted.stream()
                .filter(g -> "PANTS".equalsIgnoreCase(g.category()) || "SKIRTS".equalsIgnoreCase(g.category()))
                .toList();
        List<GarmentInput> dresses = filterCategory(sorted, "DRESSES_JUMPSUITS");
        List<GarmentInput> shoes = filterCategory(sorted, "SHOES");
        List<GarmentInput> outerwear = filterCategory(sorted, "OUTERWEAR");
        List<GarmentInput> bags = filterCategory(sorted, "BAGS");
        List<GarmentInput> headwear = filterCategory(sorted, "HEADWEAR");

        // Exact valid outfit count across full base templates (without exponential optional blow-up).
        int baseThreePieceCount = tops.size() * bottoms.size() * shoes.size();
        int baseDressCount = dresses.size() * shoes.size();
        int exactValidBaseCount = baseThreePieceCount + baseDressCount;
        boolean hasFullBase = exactValidBaseCount > 0;

        // Build capped buckets ordered by weather/style/feedback affinity so the best garments are always considered.
        List<GarmentInput> topBucket = prioritizeAndCap(tops, ctx, MAX_PER_BUCKET);
        List<GarmentInput> bottomBucket = prioritizeAndCap(bottoms, ctx, MAX_PER_BUCKET);
        List<GarmentInput> dressBucket = prioritizeAndCap(dresses, ctx, MAX_PER_BUCKET);
        List<GarmentInput> shoeBucket = prioritizeAndCap(shoes, ctx, MAX_PER_BUCKET);
        List<GarmentInput> outerBucket = prioritizeAndCap(outerwear, ctx, 4);
        List<GarmentInput> bagBucket = prioritizeAndCap(bags, ctx, 2);
        List<GarmentInput> headBucket = prioritizeAndCap(headwear, ctx, 2);

        List<List<GarmentInput>> combos = new ArrayList<>();
        Set<String> seenKeys = new HashSet<>();

        boolean suggestOuterwear = shouldSuggestOuterwear(ctx);

        if (hasFullBase) {
            for (GarmentInput top : topBucket) {
                for (GarmentInput bottom : bottomBucket) {
                    for (GarmentInput shoe : shoeBucket) {
                        if (combos.size() >= MAX_COMBINATIONS_EXAMINED) {
                            break;
                        }
                        List<GarmentInput> combo = new ArrayList<>();
                        combo.add(top);
                        combo.add(bottom);
                        combo.add(shoe);
                        attachOptionalLayers(combo, outerBucket, bagBucket, headBucket, suggestOuterwear, combos.size());
                        addIfNew(combos, seenKeys, combo);
                    }
                }
            }
            for (GarmentInput dress : dressBucket) {
                for (GarmentInput shoe : shoeBucket) {
                    if (combos.size() >= MAX_COMBINATIONS_EXAMINED) {
                        break;
                    }
                    List<GarmentInput> combo = new ArrayList<>();
                    combo.add(dress);
                    combo.add(shoe);
                    attachOptionalLayers(combo, outerBucket, bagBucket, headBucket, suggestOuterwear, combos.size());
                    addIfNew(combos, seenKeys, combo);
                }
            }
        } else {
            // Graceful fallback when closet is missing shoes or full 3-piece templates.
            for (GarmentInput top : topBucket) {
                for (GarmentInput bottom : bottomBucket) {
                    if (combos.size() >= MAX_COMBINATIONS_EXAMINED) {
                        break;
                    }
                    List<GarmentInput> combo = new ArrayList<>();
                    combo.add(top);
                    combo.add(bottom);
                    if (suggestOuterwear && !outerBucket.isEmpty()) {
                        combo.add(outerBucket.get(combos.size() % outerBucket.size()));
                    }
                    addIfNew(combos, seenKeys, combo);
                }
            }
            for (GarmentInput top : topBucket) {
                for (GarmentInput outer : outerBucket) {
                    if (combos.size() >= MAX_COMBINATIONS_EXAMINED) {
                        break;
                    }
                    addIfNew(combos, seenKeys, List.of(top, outer));
                }
            }
            for (GarmentInput dress : dressBucket) {
                for (GarmentInput outer : outerBucket) {
                    if (combos.size() >= MAX_COMBINATIONS_EXAMINED) {
                        break;
                    }
                    addIfNew(combos, seenKeys, List.of(dress, outer));
                }
            }
        }

        // Compute pairing counts across garments from all valid base templates (or fallback pairs).
        Map<UUID, Integer> pairingCounts = new LinkedHashMap<>();
        for (GarmentInput g : sorted) {
            pairingCounts.put(g.id(), 0);
        }
        if (hasFullBase) {
            addPairingsForThreePiece(pairingCounts, tops, bottoms, shoes);
            addPairingsForDress(pairingCounts, dresses, shoes);
            for (GarmentInput o : outerwear) {
                pairingCounts.computeIfPresent(o.id(), (id, c) -> c + exactValidBaseCount);
            }
            for (GarmentInput b : bags) {
                pairingCounts.computeIfPresent(b.id(), (id, c) -> c + Math.min(exactValidBaseCount, 12));
            }
            for (GarmentInput h : headwear) {
                pairingCounts.computeIfPresent(h.id(), (id, c) -> c + Math.min(exactValidBaseCount, 12));
            }
        } else {
            for (List<GarmentInput> combo : combos) {
                for (GarmentInput g : combo) {
                    pairingCounts.computeIfPresent(g.id(), (id, c) -> c + 1);
                }
            }
        }

        List<Candidate> evaluated = combos.stream()
                .map(combo -> scoreCandidate(combo, ctx, hasFullBase))
                .sorted(Comparator
                        .comparingInt(Candidate::matchScore).reversed()
                        .thenComparing(Candidate::outfitKey))
                .toList();

        List<Candidate> top = evaluated.stream()
                .limit(Math.max(1, maxTop))
                .toList();

        int totalValid = hasFullBase ? exactValidBaseCount : evaluated.size();
        return new Result(totalValid, top, evaluated, pairingCounts);
    }

    /** Score a specific list of garments into a deterministic candidate (for shuffle/detail/saved looks). */
    public Candidate scoreSingle(List<GarmentInput> combo, ScoringContext context) {
        ScoringContext ctx = context == null ? ScoringContext.empty() : context;
        boolean complete = hasCompleteTemplate(combo);
        return scoreCandidate(combo, ctx, complete);
    }

    /**
     * Replaces the garment occupying {@code slot} with the next best owned garment matching that slot
     * that is not already in {@code currentGarments}. Returns the updated list (or original if no swap exists).
     */
    public List<GarmentInput> shuffleSlot(
            List<GarmentInput> currentGarments,
            OutfitSlot slot,
            List<GarmentInput> allOwnedGarments,
            ScoringContext context) {
        Objects.requireNonNull(slot, "slot");
        if (allOwnedGarments == null || allOwnedGarments.isEmpty()) {
            return currentGarments;
        }
        Set<UUID> currentIds = new HashSet<>();
        UUID replacingId = null;
        for (GarmentInput g : currentGarments) {
            currentIds.add(g.id());
            if (replacingId == null && OutfitSlot.fromCategory(g.category()) == slot) {
                replacingId = g.id();
            }
        }
        ScoringContext ctx = context == null ? ScoringContext.empty() : context;
        List<GarmentInput> alternatives = allOwnedGarments.stream()
                .filter(g -> OutfitSlot.fromCategory(g.category()) == slot)
                .filter(g -> !currentIds.contains(g.id()))
                .sorted(Comparator.comparingInt((GarmentInput g) -> singleGarmentAffinity(g, ctx)).reversed()
                        .thenComparing(g -> g.id().toString()))
                .toList();

        if (alternatives.isEmpty()) {
            return currentGarments;
        }
        // Pick the best alternative deterministically based on the current garment replaced.
        GarmentInput chosen = alternatives.getFirst();
        if (replacingId != null && alternatives.size() > 1) {
            int offset = Math.floorMod(replacingId.hashCode(), alternatives.size());
            chosen = alternatives.get(offset);
        }

        List<GarmentInput> updated = new ArrayList<>();
        boolean replaced = false;
        for (GarmentInput g : currentGarments) {
            if (!replaced && g.id().equals(replacingId)) {
                updated.add(chosen);
                replaced = true;
            } else {
                updated.add(g);
            }
        }
        if (!replaced) {
            updated.add(chosen);
        }
        updated.sort(Comparator.comparingInt((GarmentInput g) -> OutfitSlot.fromCategory(g.category()).displayOrder())
                .thenComparing(g -> g.id().toString()));
        return List.copyOf(updated);
    }

    private Candidate scoreCandidate(List<GarmentInput> combo, ScoringContext ctx, boolean complete) {
        List<GarmentInput> ordered = combo.stream()
                .sorted(Comparator.comparingInt((GarmentInput g) -> OutfitSlot.fromCategory(g.category()).displayOrder())
                        .thenComparing(g -> g.id().toString()))
                .toList();
        List<UUID> garmentIds = ordered.stream().map(GarmentInput::id).toList();
        String key = OutfitKey.canonical(garmentIds);
        UUID outfitId = OutfitKey.deterministicIdFromKey(key);

        int score = complete ? 56 : 42;
        score += colorHarmonyScore(ordered);
        score += styleOverlapScore(ordered, ctx.styleCodes());
        score += weatherSuitabilityScore(ordered, ctx);
        score += feedbackScore(ordered, ctx);
        score += wearBalanceScore(ordered, ctx.wearCountsByGarmentId());
        if (ordered.stream().allMatch(GarmentInput::hasPhoto)) {
            score += 2;
        }
        int clamped = Math.max(15, Math.min(99, score));

        String contextLabel = inferContextLabel(ordered, ctx);
        String title = buildTitle(ordered, contextLabel);
        String summary = buildSummary(ordered, contextLabel, ctx, complete);
        return new Candidate(outfitId, key, title, contextLabel, clamped, summary, garmentIds);
    }

    private int colorHarmonyScore(List<GarmentInput> combo) {
        List<String> colors = combo.stream().map(g -> upper(g.color())).toList();
        long neutralCount = colors.stream().filter(NEUTRAL_COLORS::contains).count();
        long uniqueNonNeutral = colors.stream()
                .filter(c -> !NEUTRAL_COLORS.contains(c))
                .distinct()
                .count();
        long distinctColors = colors.stream().distinct().count();
        boolean hasColorful = colors.contains("COLORFUL");

        if (hasColorful) {
            return neutralCount >= combo.size() - 1 ? 14 : 4;
        }
        if (distinctColors == 1 && combo.size() >= 2) {
            return 14; // Tonal / monochrome cohesion
        }
        if (neutralCount == combo.size()) {
            return 15; // Crisp all-neutral capsule palette
        }
        if (uniqueNonNeutral == 1 && neutralCount >= 1) {
            return 16; // Classic neutral + 1 accent hue
        }
        boolean hasWarm = colors.stream().anyMatch(WARM_COLORS::contains);
        boolean hasCool = colors.stream().anyMatch(COOL_COLORS::contains);
        if (hasWarm && hasCool && neutralCount == 0) {
            return 5;
        }
        if (hasWarm && hasCool) {
            return 10;
        }
        return 12;
    }

    private int styleOverlapScore(List<GarmentInput> combo, Set<String> profileStyles) {
        if (profileStyles == null || profileStyles.isEmpty()) {
            return 6;
        }
        Set<String> targetGarmentStyles = new HashSet<>();
        for (String profileStyle : profileStyles) {
            String upper = upper(profileStyle);
            targetGarmentStyles.add(upper);
            targetGarmentStyles.addAll(PROFILE_STYLE_TO_GARMENT_STYLES.getOrDefault(upper, Set.of()));
        }
        int matchedPieces = 0;
        for (GarmentInput g : combo) {
            boolean matches = g.styles().stream()
                    .map(OutfitEvaluator::upper)
                    .anyMatch(targetGarmentStyles::contains);
            if (matches) {
                matchedPieces++;
            }
        }
        if (matchedPieces == 0) {
            return 2;
        }
        return Math.min(12, 4 + matchedPieces * 3);
    }

    private int weatherSuitabilityScore(List<GarmentInput> combo, ScoringContext ctx) {
        Double temp = ctx.temperatureCelsius();
        String condition = upper(ctx.weatherCondition());
        boolean hasOuterwear = combo.stream().anyMatch(g -> "OUTERWEAR".equalsIgnoreCase(g.category()));
        boolean hasWarmMaterial = combo.stream().anyMatch(g -> g.materials().stream()
                .map(OutfitEvaluator::upper).anyMatch(WARM_MATERIALS::contains));
        boolean hasBreathable = combo.stream().anyMatch(g -> g.materials().stream()
                .map(OutfitEvaluator::upper).anyMatch(BREATHABLE_MATERIALS::contains));
        boolean hasLongSleeve = combo.stream().anyMatch(g -> "LONG_SLEEVE".equalsIgnoreCase(g.sleeveLength()));
        boolean hasShortSleeve = combo.stream().anyMatch(g ->
                "SHORT_SLEEVE".equalsIgnoreCase(g.sleeveLength())
                        || "SLEEVELESS".equalsIgnoreCase(g.sleeveLength())
                        || "CAP_SLEEVE".equalsIgnoreCase(g.sleeveLength()));
        boolean isRainy = condition.contains("RAIN") || condition.contains("STORM") || condition.contains("DRIZZLE");

        int delta = 5;
        if (temp != null) {
            if (temp >= 27.0) {
                if (hasOuterwear) {
                    delta -= 6;
                }
                if (hasWarmMaterial) {
                    delta -= 5;
                }
                if (hasBreathable) {
                    delta += 5;
                }
                if (hasShortSleeve) {
                    delta += 4;
                }
            } else if (temp <= 18.0) {
                if (hasOuterwear) {
                    delta += 6;
                } else {
                    delta -= 5;
                }
                if (hasWarmMaterial) {
                    delta += 4;
                }
                if (hasLongSleeve) {
                    delta += 3;
                }
            } else {
                // Mild weather (18–27°C)
                delta += 4;
                if (hasOuterwear && temp <= 22.0) {
                    delta += 2;
                }
            }
        }
        if (isRainy) {
            boolean hasRainLayer = combo.stream().anyMatch(g ->
                    "OUTERWEAR".equalsIgnoreCase(g.category())
                            || g.materials().stream().map(OutfitEvaluator::upper).anyMatch(RAIN_FRIENDLY_MATERIALS::contains));
            delta += hasRainLayer ? 4 : -2;
        }
        return Math.max(-8, Math.min(12, delta));
    }

    private int feedbackScore(List<GarmentInput> combo, ScoringContext ctx) {
        int likes = 0;
        int dislikes = 0;
        for (GarmentInput g : combo) {
            likes += ctx.likedGarmentCounts().getOrDefault(g.id(), 0);
            dislikes += ctx.dislikedGarmentCounts().getOrDefault(g.id(), 0);
        }
        int boost = Math.min(10, likes * 4);
        int penalty = Math.min(18, dislikes * 7);
        return boost - penalty;
    }

    private int wearBalanceScore(List<GarmentInput> combo, Map<UUID, Integer> wearCounts) {
        if (wearCounts == null || wearCounts.isEmpty()) {
            return 3;
        }
        double avgWears = combo.stream()
                .mapToInt(g -> wearCounts.getOrDefault(g.id(), 0))
                .average()
                .orElse(0.0);
        if (avgWears == 0.0) {
            return 5; // Surface unworn pieces gently
        }
        if (avgWears <= 2.0) {
            return 3;
        }
        if (avgWears <= 5.0) {
            return 1;
        }
        return -2;
    }

    private String inferContextLabel(List<GarmentInput> combo, ScoringContext ctx) {
        Set<String> styles = new LinkedHashSet<>();
        for (GarmentInput g : combo) {
            g.styles().forEach(s -> styles.add(upper(s)));
        }
        if (styles.contains("FORMAL") || styles.contains("DRESSY") || styles.contains("LUXURY")) {
            return "Formal";
        }
        if (styles.contains("BUSINESS_CASUAL")) {
            return "Work";
        }
        if (styles.contains("SPORTY") || styles.contains("ATHLEISURE")) {
            return "Active";
        }
        String condition = upper(ctx.weatherCondition());
        if (condition.contains("RAIN") || condition.contains("STORM") || condition.contains("DRIZZLE")) {
            return "Rainy Day";
        }
        if (ctx.needPriorities().getOrDefault("WORK_PROFESSIONAL", 0) >= 3) {
            return "Smart Casual";
        }
        if (styles.contains("MINIMALIST") || styles.contains("CLASSIC")) {
            return "Smart Casual";
        }
        return "Everyday";
    }

    private String buildTitle(List<GarmentInput> combo, String contextLabel) {
        GarmentInput anchor = combo.stream()
                .filter(g -> "DRESSES_JUMPSUITS".equalsIgnoreCase(g.category()))
                .findFirst()
                .or(() -> combo.stream().filter(g -> "OUTERWEAR".equalsIgnoreCase(g.category())).findFirst())
                .or(() -> combo.stream().filter(g -> "TOPS".equalsIgnoreCase(g.category())).findFirst())
                .orElse(combo.getFirst());
        String colorWord = humanize(anchor.color());
        String shortName = anchor.displayName().trim();
        if (shortName.toLowerCase(Locale.ROOT).startsWith(colorWord.toLowerCase(Locale.ROOT))) {
            return contextLabel + " " + shortName;
        }
        return colorWord + " " + shortName + " Look";
    }

    private String buildSummary(List<GarmentInput> combo, String contextLabel, ScoringContext ctx, boolean complete) {
        String pieceNames = combo.stream()
                .map(GarmentInput::displayName)
                .limit(3)
                .reduce((a, b) -> a + " + " + b)
                .orElse("Selected pieces");
        String weatherClause = "";
        if (ctx.temperatureCelsius() != null) {
            weatherClause = String.format(Locale.ROOT, " Tuned for %.0f°C weather.", ctx.temperatureCelsius());
        } else if (ctx.weatherCondition() != null && !ctx.weatherCondition().isBlank()) {
            weatherClause = " Tuned for " + humanize(ctx.weatherCondition()).toLowerCase(Locale.ROOT) + " conditions.";
        }
        String completenessClause = complete ? "" : " Add shoes to complete this look.";
        return contextLabel + " pairing featuring " + pieceNames + "." + weatherClause + completenessClause;
    }

    private void attachOptionalLayers(
            List<GarmentInput> combo,
            List<GarmentInput> outerBucket,
            List<GarmentInput> bagBucket,
            List<GarmentInput> headBucket,
            boolean suggestOuterwear,
            int index) {
        if (suggestOuterwear && !outerBucket.isEmpty()) {
            combo.add(outerBucket.get(index % outerBucket.size()));
        }
        if (!bagBucket.isEmpty() && index % 3 == 0) {
            combo.add(bagBucket.get(index % bagBucket.size()));
        }
        if (!headBucket.isEmpty() && index % 5 == 0) {
            combo.add(headBucket.get(index % headBucket.size()));
        }
    }

    private static boolean shouldSuggestOuterwear(ScoringContext ctx) {
        Double temp = ctx.temperatureCelsius();
        String condition = upper(ctx.weatherCondition());
        if (temp != null && temp <= 22.0) {
            return true;
        }
        return condition.contains("RAIN") || condition.contains("WIND") || condition.contains("STORM");
    }

    private int singleGarmentAffinity(GarmentInput g, ScoringContext ctx) {
        int likes = ctx.likedGarmentCounts().getOrDefault(g.id(), 0);
        int dislikes = ctx.dislikedGarmentCounts().getOrDefault(g.id(), 0);
        int wears = ctx.wearCountsByGarmentId().getOrDefault(g.id(), 0);
        int neutralBonus = NEUTRAL_COLORS.contains(upper(g.color())) ? 3 : 0;
        int styleBonus = styleOverlapScore(List.of(g), ctx.styleCodes());
        return neutralBonus + styleBonus + (likes * 4) - (dislikes * 7) - Math.min(3, wears);
    }

    private List<GarmentInput> prioritizeAndCap(List<GarmentInput> items, ScoringContext ctx, int cap) {
        return items.stream()
                .sorted(Comparator.comparingInt((GarmentInput g) -> singleGarmentAffinity(g, ctx)).reversed()
                        .thenComparing(g -> g.id().toString()))
                .limit(cap)
                .toList();
    }

    private static void addIfNew(List<List<GarmentInput>> combos, Set<String> seenKeys, List<GarmentInput> combo) {
        String key = OutfitKey.canonical(combo.stream().map(GarmentInput::id).toList());
        if (seenKeys.add(key)) {
            combos.add(combo);
        }
    }

    private static void addPairingsForThreePiece(
            Map<UUID, Integer> counts, List<GarmentInput> tops, List<GarmentInput> bottoms, List<GarmentInput> shoes) {
        if (tops.isEmpty() || bottoms.isEmpty() || shoes.isEmpty()) {
            return;
        }
        int perTop = bottoms.size() * shoes.size();
        int perBottom = tops.size() * shoes.size();
        int perShoe = tops.size() * bottoms.size();
        tops.forEach(g -> counts.computeIfPresent(g.id(), (id, c) -> c + perTop));
        bottoms.forEach(g -> counts.computeIfPresent(g.id(), (id, c) -> c + perBottom));
        shoes.forEach(g -> counts.computeIfPresent(g.id(), (id, c) -> c + perShoe));
    }

    private static void addPairingsForDress(
            Map<UUID, Integer> counts, List<GarmentInput> dresses, List<GarmentInput> shoes) {
        if (dresses.isEmpty() || shoes.isEmpty()) {
            return;
        }
        int perDress = shoes.size();
        int perShoe = dresses.size();
        dresses.forEach(g -> counts.computeIfPresent(g.id(), (id, c) -> c + perDress));
        shoes.forEach(g -> counts.computeIfPresent(g.id(), (id, c) -> c + perShoe));
    }

    private static boolean hasCompleteTemplate(List<GarmentInput> combo) {
        boolean hasTop = combo.stream().anyMatch(g -> "TOPS".equalsIgnoreCase(g.category()));
        boolean hasBottom = combo.stream().anyMatch(g ->
                "PANTS".equalsIgnoreCase(g.category()) || "SKIRTS".equalsIgnoreCase(g.category()));
        boolean hasDress = combo.stream().anyMatch(g -> "DRESSES_JUMPSUITS".equalsIgnoreCase(g.category()));
        boolean hasShoes = combo.stream().anyMatch(g -> "SHOES".equalsIgnoreCase(g.category()));
        return (hasTop && hasBottom && hasShoes) || (hasDress && hasShoes);
    }

    private static List<GarmentInput> filterCategory(List<GarmentInput> items, String category) {
        return items.stream()
                .filter(g -> category.equalsIgnoreCase(g.category()))
                .toList();
    }

    private static String upper(String value) {
        return value == null ? "" : value.trim().toUpperCase(Locale.ROOT);
    }

    private static String humanize(String code) {
        if (code == null || code.isBlank()) {
            return "";
        }
        String[] parts = code.trim().toLowerCase(Locale.ROOT).replace('-', '_').split("_");
        StringBuilder out = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            if (!out.isEmpty()) {
                out.append(' ');
            }
            out.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return out.toString();
    }
}
