package com.capsuleai.wardrobeintelligence.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/** Pure domain calculator for capsule coverage, Wardrobe DNA, rotation balance, savings, and gaps. */
public final class WardrobeInsightsCalculator {

    private static final int SAVINGS_GOAL_AMOUNT = 500;
    private static final int IDLE_THRESHOLD_DAYS = 14;

    private static final List<SlotSpec> CAPSULE_SLOTS = List.of(
            new SlotSpec("tops", "Tops", "Tops & Shirts", "TOPS", "tshirt", 5, Set.of("TOPS")),
            new SlotSpec("bottoms", "Bottoms", "Pants & Skirts", "BOTTOMS", "pants", 4, Set.of("PANTS", "SKIRTS")),
            new SlotSpec("outerwear", "Outer", "Outerwear & Layers", "OUTERWEAR", "jacket", 2, Set.of("OUTERWEAR")),
            new SlotSpec("shoes", "Shoes", "Footwear", "SHOES", "shoe", 2, Set.of("SHOES")),
            new SlotSpec("bags", "Bags", "Bags & Carry", "BAGS", "bag", 1, Set.of("BAGS")),
            new SlotSpec("dresses", "Dresses", "Dresses & Jumpsuits", "DRESSES_JUMPSUITS", "dress", 1,
                    Set.of("DRESSES_JUMPSUITS")));

    private static final Set<String> COLD_MATERIALS = Set.of(
            "WOOL", "CASHMERE", "DOWN", "FUR", "CORDUROY", "VELVET", "ALPACA", "MOHAIR", "ANGORA", "TWEED");

    private static final Set<String> WARM_MATERIALS = Set.of(
            "LINEN", "SILK", "CHIFFON", "LACE");

    private static final Map<String, Integer> DEFAULT_CATEGORY_PRICES = Map.of(
            "TOPS", 45,
            "PANTS", 75,
            "SKIRTS", 65,
            "OUTERWEAR", 150,
            "DRESSES_JUMPSUITS", 110,
            "SHOES", 110,
            "BAGS", 120,
            "HEADWEAR", 35);

    private WardrobeInsightsCalculator() {
    }

    public record InsightGarment(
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
            BigDecimal priceAmount,
            boolean hasPhoto,
            Instant createdAt) {

        public InsightGarment {
            materials = materials == null ? List.of() : List.copyOf(materials);
            styles = styles == null ? List.of() : List.copyOf(styles);
        }
    }

    private record SlotSpec(
            String id,
            String label,
            String fullLabel,
            String category,
            String icon,
            int target,
            Set<String> matchedCategories) {
    }

    public record SlotSummary(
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

    public record PairedPiece(
            String id,
            UUID itemId,
            String name,
            String category,
            int looksCount,
            String icon) {
    }

    public record UnwornItem(
            String id,
            UUID itemId,
            String name,
            String category,
            String idleLabel,
            int idleDays,
            int wearCount,
            String icon) {
    }

    public record ColorSwatch(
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

    public record Trait(String id, String value, String label) {
    }

    public record BreakdownStat(String id, String name, int pct, List<UUID> itemIds) {
    }

    public record DnaSummary(
            int neutralPct,
            String archetypeTitle,
            String archetypeSummary,
            List<ColorSwatch> swatches,
            List<Trait> traits,
            List<BreakdownStat> fabrics,
            List<BreakdownStat> seasons) {
    }

    public record RotationTier(
            String id,
            String label,
            String rangeLabel,
            int itemsCount,
            int pct,
            String tone,
            List<UUID> itemIds) {
    }

    public record RotationHighlight(UUID itemId, String name, int wearCount) {
    }

    public record RotationBalance(
            int balanceScorePct,
            String statusLabel,
            double avgWearsPerPiece,
            int activePiecesCount,
            int totalPiecesCount,
            List<RotationTier> tiers,
            RotationHighlight mostRepeated,
            RotationHighlight leastWorn) {
    }

    public record RewearSavings(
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

    public record StyleBalanceSlice(
            String id,
            String label,
            int pct,
            int looksCount,
            String filterStyle,
            List<UUID> itemIds) {
    }

    public record VersatilityCategoryStat(
            String id,
            String label,
            int pct,
            double avgLooks,
            String filterCategory,
            List<UUID> itemIds) {
    }

    public record Versatility(
            double avgLooksPerPiece,
            int reusablePiecesPct,
            List<VersatilityCategoryStat> categories) {
    }

    public record GapLookPreview(
            String id,
            String tag,
            UUID outfitId,
            String topName,
            String bottomName,
            String proposedLabel) {
    }

    public record AboutRow(String id, String icon, String title, String subtitle) {
    }

    public static int essentialsTotal() {
        return CAPSULE_SLOTS.stream().mapToInt(SlotSpec::target).sum();
    }

    public static List<SlotSummary> computeSlots(List<InsightGarment> garments) {
        List<SlotSummary> result = new ArrayList<>();
        for (SlotSpec spec : CAPSULE_SLOTS) {
            List<UUID> itemIds = garments.stream()
                    .filter(g -> spec.matchedCategories().contains(upper(g.category())))
                    .map(InsightGarment::id)
                    .toList();
            int owned = itemIds.size();
            String warning = null;
            if (owned == 0) {
                warning = "Add " + spec.label().toLowerCase(Locale.ROOT);
            } else if (owned < spec.target()) {
                int missing = spec.target() - owned;
                warning = missing + " short";
            }
            result.add(new SlotSummary(
                    spec.id(),
                    spec.label(),
                    spec.fullLabel(),
                    spec.category(),
                    spec.icon(),
                    owned,
                    spec.target(),
                    warning,
                    itemIds));
        }
        return result;
    }

    public static int computeEssentialsOwned(List<SlotSummary> slots) {
        return slots.stream().mapToInt(s -> Math.min(s.owned(), s.total())).sum();
    }

    public static int percent(int numerator, int denominator) {
        if (denominator <= 0 || numerator <= 0) {
            return 0;
        }
        return Math.min(100, (int) Math.round(numerator * 100.0 / denominator));
    }

    public static double roundOneDecimal(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return 0.0;
        }
        return BigDecimal.valueOf(value).setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

    public static String iconForCategory(String category) {
        return switch (upper(category)) {
            case "TOPS" -> "tshirt";
            case "PANTS" -> "pants";
            case "SKIRTS" -> "skirt";
            case "OUTERWEAR" -> "jacket";
            case "SHOES" -> "shoe";
            case "BAGS" -> "bag";
            case "DRESSES_JUMPSUITS" -> "dress";
            case "HEADWEAR" -> "hat";
            default -> "hanger";
        };
    }

    public static List<PairedPiece> computeMostPaired(
            List<InsightGarment> garments,
            Map<UUID, Integer> pairingCounts,
            InsightsCategoryFilter filter) {
        return garments.stream()
                .filter(g -> filter.matches(g.category()))
                .map(g -> new PairedPiece(
                        g.id().toString(),
                        g.id(),
                        g.displayName(),
                        categoryLabel(g.category()),
                        pairingCounts.getOrDefault(g.id(), 0),
                        iconForCategory(g.category())))
                .sorted(Comparator.comparingInt(PairedPiece::looksCount).reversed()
                        .thenComparing(PairedPiece::name, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(p -> p.itemId().toString()))
                .toList();
    }

    public static List<UnwornItem> computeUnwornItems(
            List<InsightGarment> garments,
            Map<UUID, Integer> wearCounts,
            Map<UUID, LocalDate> lastWornDates,
            LocalDate today) {
        List<UnwornItem> items = new ArrayList<>();
        for (InsightGarment g : garments) {
            int wears = wearCounts.getOrDefault(g.id(), 0);
            LocalDate lastWorn = lastWornDates.get(g.id());
            int idleDays;
            String idleLabel;
            if (lastWorn != null) {
                idleDays = (int) Math.max(0, ChronoUnit.DAYS.between(lastWorn, today));
                idleLabel = idleDays == 0 ? "Worn today" : idleDays + "d idle";
            } else {
                LocalDate createdDate = g.createdAt() != null
                        ? g.createdAt().atZone(ZoneOffset.UTC).toLocalDate()
                        : today;
                idleDays = (int) Math.max(0, ChronoUnit.DAYS.between(createdDate, today));
                idleLabel = idleDays == 0 ? "Unworn" : "Unworn · " + idleDays + "d";
            }
            if (wears == 0 || idleDays >= IDLE_THRESHOLD_DAYS) {
                items.add(new UnwornItem(
                        g.id().toString(),
                        g.id(),
                        g.displayName(),
                        categoryLabel(g.category()),
                        idleLabel,
                        idleDays,
                        wears,
                        iconForCategory(g.category())));
            }
        }
        items.sort(Comparator.comparingInt(UnwornItem::wearCount)
                .thenComparing(Comparator.comparingInt(UnwornItem::idleDays).reversed())
                .thenComparing(UnwornItem::name, String.CASE_INSENSITIVE_ORDER));
        return items;
    }

    public static String idleSummaryLabel(int totalPieces, int unwornCount) {
        if (totalPieces == 0) {
            return "Add pieces to start tracking rotation";
        }
        if (unwornCount == 0) {
            return "Every piece is active in your rotation";
        }
        return unwornCount + (unwornCount == 1 ? " piece needs rotation" : " pieces need rotation");
    }

    public static DnaSummary computeWardrobeDna(List<InsightGarment> garments) {
        if (garments.isEmpty()) {
            return new DnaSummary(
                    0,
                    "Blank Canvas",
                    "Add garments to reveal your capsule DNA, color palette, and fabric mix.",
                    List.of(),
                    List.of(),
                    List.of(),
                    List.of());
        }

        int total = garments.size();
        int neutralCount = (int) garments.stream()
                .filter(g -> GarmentColorPalette.isNeutral(g.color()))
                .count();
        int neutralPct = percent(neutralCount, total);

        Map<String, List<UUID>> byColor = new LinkedHashMap<>();
        for (InsightGarment g : garments) {
            String code = GarmentColorPalette.lookup(g.color()).code();
            byColor.computeIfAbsent(code, k -> new ArrayList<>()).add(g.id());
        }
        List<ColorSwatch> swatches = byColor.entrySet().stream()
                .map(entry -> {
                    GarmentColorPalette.ColorMeta meta = GarmentColorPalette.lookup(entry.getKey());
                    int count = entry.getValue().size();
                    return new ColorSwatch(
                            meta.code().toLowerCase(Locale.ROOT),
                            meta.name(),
                            meta.hex(),
                            count,
                            percent(count, total),
                            meta.description(),
                            meta.code(),
                            meta.hasBorder(),
                            List.copyOf(entry.getValue()));
                })
                .sorted(Comparator.comparingInt(ColorSwatch::count).reversed()
                        .thenComparing(ColorSwatch::name))
                .toList();

        List<BreakdownStat> fabrics = computeFabrics(garments);
        List<BreakdownStat> seasons = computeSeasons(garments);
        String topStyle = dominantStyle(garments);

        String archetypeTitle = deriveArchetypeTitle(neutralPct, topStyle);
        String archetypeSummary = deriveArchetypeSummary(neutralPct, swatches, topStyle);

        List<Trait> traits = new ArrayList<>();
        traits.add(new Trait("neutrals", neutralPct + "%", "Neutrals"));
        if (!swatches.isEmpty()) {
            traits.add(new Trait("dominant-color", swatches.getFirst().name(), "Top Color"));
        }
        if (topStyle != null) {
            traits.add(new Trait("top-style", humanize(topStyle), "Lead Style"));
        }
        if (!fabrics.isEmpty()) {
            traits.add(new Trait("top-fabric", fabrics.getFirst().name(), "Top Fabric"));
        }

        return new DnaSummary(neutralPct, archetypeTitle, archetypeSummary, swatches, traits, fabrics, seasons);
    }

    private static List<BreakdownStat> computeFabrics(List<InsightGarment> garments) {
        Map<String, List<UUID>> byMaterial = new LinkedHashMap<>();
        int taggedCount = 0;
        for (InsightGarment g : garments) {
            if (g.materials().isEmpty()) {
                continue;
            }
            taggedCount++;
            Set<String> seen = new LinkedHashSet<>();
            for (String mat : g.materials()) {
                if (mat != null && !mat.isBlank()) {
                    seen.add(upper(mat));
                }
            }
            for (String mat : seen) {
                byMaterial.computeIfAbsent(mat, k -> new ArrayList<>()).add(g.id());
            }
        }
        if (taggedCount == 0) {
            return List.of();
        }
        int totalRefs = byMaterial.values().stream().mapToInt(List::size).sum();
        return byMaterial.entrySet().stream()
                .map(e -> new BreakdownStat(
                        e.getKey().toLowerCase(Locale.ROOT),
                        humanize(e.getKey()),
                        percent(e.getValue().size(), totalRefs),
                        List.copyOf(e.getValue())))
                .sorted(Comparator.comparingInt(BreakdownStat::pct).reversed()
                        .thenComparing(BreakdownStat::name))
                .limit(5)
                .toList();
    }

    private static List<BreakdownStat> computeSeasons(List<InsightGarment> garments) {
        List<UUID> fallWinter = new ArrayList<>();
        List<UUID> springSummer = new ArrayList<>();
        List<UUID> allSeason = new ArrayList<>();
        for (InsightGarment g : garments) {
            Set<String> mats = g.materials().stream()
                    .filter(m -> m != null && !m.isBlank())
                    .map(WardrobeInsightsCalculator::upper)
                    .collect(Collectors.toSet());
            String subtype = upper(g.subtype());
            String sleeve = upper(g.sleeveLength());
            String category = upper(g.category());

            boolean isCold = mats.stream().anyMatch(COLD_MATERIALS::contains)
                    || subtype.contains("COAT") || subtype.contains("PARKA")
                    || subtype.contains("PUFFER") || subtype.contains("BEANIE")
                    || subtype.contains("BOOT") || subtype.contains("SWEATER")
                    || subtype.contains("CARDIGAN") || subtype.contains("HOODIE");
            boolean isWarm = !isCold && (mats.stream().anyMatch(WARM_MATERIALS::contains)
                    || sleeve.equals("SLEEVELESS") || sleeve.equals("CAP_SLEEVE")
                    || subtype.equals("SHORTS") || subtype.equals("SANDALS")
                    || subtype.equals("SLIDES") || subtype.equals("TANKS_AND_CAMIS")
                    || subtype.equals("CROP_TOPS") || subtype.equals("SUN_HATS")
                    || (category.equals("DRESSES_JUMPSUITS") && !subtype.contains("SWEATER")));
            if (isCold) {
                fallWinter.add(g.id());
            } else if (isWarm) {
                springSummer.add(g.id());
            } else {
                allSeason.add(g.id());
            }
        }
        int total = garments.size();
        List<BreakdownStat> stats = new ArrayList<>();
        if (!allSeason.isEmpty()) {
            stats.add(new BreakdownStat("all-season", "All-Season", percent(allSeason.size(), total),
                    List.copyOf(allSeason)));
        }
        if (!springSummer.isEmpty()) {
            stats.add(new BreakdownStat("spring-summer", "Spring / Summer", percent(springSummer.size(), total),
                    List.copyOf(springSummer)));
        }
        if (!fallWinter.isEmpty()) {
            stats.add(new BreakdownStat("fall-winter", "Fall / Winter", percent(fallWinter.size(), total),
                    List.copyOf(fallWinter)));
        }
        stats.sort(Comparator.comparingInt(BreakdownStat::pct).reversed()
                .thenComparing(BreakdownStat::name));
        return stats;
    }

    private static String dominantStyle(List<InsightGarment> garments) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (InsightGarment g : garments) {
            for (String s : g.styles()) {
                if (s != null && !s.isBlank()) {
                    counts.merge(upper(s), 1, Integer::sum);
                }
            }
        }
        return counts.entrySet().stream()
                .max(Map.Entry.<String, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey(Comparator.reverseOrder())))
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    private static String deriveArchetypeTitle(int neutralPct, String topStyle) {
        if (neutralPct >= 75) {
            if ("BUSINESS_CASUAL".equals(topStyle) || "FORMAL".equals(topStyle)) {
                return "Tailored Neutral";
            }
            return "Minimalist Neutral";
        }
        if (neutralPct >= 50) {
            if ("CLASSIC".equals(topStyle)) {
                return "Classic Capsule";
            }
            if ("CASUAL".equals(topStyle) || "COMFORTABLE".equals(topStyle)) {
                return "Relaxed Capsule";
            }
            return "Balanced Accent";
        }
        if ("STREET".equals(topStyle) || "TRENDY".equals(topStyle)) {
            return "Bold Street";
        }
        return "Expressive Palette";
    }

    private static String deriveArchetypeSummary(int neutralPct, List<ColorSwatch> swatches, String topStyle) {
        String leadColor = swatches.isEmpty() ? "neutral tones" : swatches.getFirst().name().toLowerCase(Locale.ROOT);
        String stylePhrase = topStyle == null ? "versatile everyday" : humanize(topStyle).toLowerCase(Locale.ROOT);
        return String.format(Locale.ROOT,
                "%d%% neutral foundation led by %s with a %s leaning.",
                neutralPct, leadColor, stylePhrase);
    }

    public static RotationBalance computeRotationBalance(
            List<InsightGarment> garments,
            Map<UUID, Integer> wearCounts) {
        int total = garments.size();
        if (total == 0) {
            List<RotationTier> emptyTiers = List.of(
                    new RotationTier("regulars", "Regulars", "4+ wears", 0, 0, "positive", List.of()),
                    new RotationTier("weekly", "Weekly", "2–3 wears", 0, 0, "accent", List.of()),
                    new RotationTier("occasional", "Occasional", "1 wear", 0, 0, "neutral", List.of()),
                    new RotationTier("unworn", "Unworn", "0 wears", 0, 0, "warning", List.of()));
            return new RotationBalance(0, "No items yet", 0.0, 0, 0, emptyTiers, null, null);
        }

        List<UUID> regulars = new ArrayList<>();
        List<UUID> weekly = new ArrayList<>();
        List<UUID> occasional = new ArrayList<>();
        List<UUID> unworn = new ArrayList<>();

        int sumWears = 0;
        int active = 0;
        InsightGarment most = null;
        int mostCount = -1;
        InsightGarment least = null;
        int leastCount = Integer.MAX_VALUE;

        for (InsightGarment g : garments) {
            int wears = wearCounts.getOrDefault(g.id(), 0);
            sumWears += wears;
            if (wears > 0) {
                active++;
            }
            if (wears >= 4) {
                regulars.add(g.id());
            } else if (wears >= 2) {
                weekly.add(g.id());
            } else if (wears == 1) {
                occasional.add(g.id());
            } else {
                unworn.add(g.id());
            }
            if (wears > mostCount || (wears == mostCount && most != null
                    && g.displayName().compareToIgnoreCase(most.displayName()) < 0)) {
                most = g;
                mostCount = wears;
            }
            if (wears < leastCount || (wears == leastCount && least != null
                    && g.displayName().compareToIgnoreCase(least.displayName()) < 0)) {
                least = g;
                leastCount = wears;
            }
        }

        int balanceScorePct = percent(active, total);
        String statusLabel = balanceScorePct >= 80 ? "Balanced"
                : balanceScorePct >= 50 ? "Growing"
                : balanceScorePct > 0 ? "Needs rotation"
                : "Not started";
        double avgWears = roundOneDecimal(sumWears / (double) total);

        List<RotationTier> tiers = List.of(
                new RotationTier("regulars", "Regulars", "4+ wears", regulars.size(),
                        percent(regulars.size(), total), "positive", List.copyOf(regulars)),
                new RotationTier("weekly", "Weekly", "2–3 wears", weekly.size(),
                        percent(weekly.size(), total), "accent", List.copyOf(weekly)),
                new RotationTier("occasional", "Occasional", "1 wear", occasional.size(),
                        percent(occasional.size(), total), "neutral", List.copyOf(occasional)),
                new RotationTier("unworn", "Unworn", "0 wears", unworn.size(),
                        percent(unworn.size(), total), "warning", List.copyOf(unworn)));

        RotationHighlight mostRepeated = (most != null && mostCount > 0)
                ? new RotationHighlight(most.id(), most.displayName(), mostCount)
                : null;
        RotationHighlight leastWorn = least != null
                ? new RotationHighlight(least.id(), least.displayName(), leastCount)
                : null;

        return new RotationBalance(balanceScorePct, statusLabel, avgWears, active, total, tiers, mostRepeated,
                leastWorn);
    }

    public static RewearSavings computeRewearSavings(
            List<InsightGarment> garments,
            Map<UUID, Integer> wearCounts,
            Map<UUID, LocalDate> lastWornDates,
            LocalDate today) {
        LocalDate thirtyDaysAgo = today.minusDays(30);
        int totalSaved = 0;
        int monthlySaved = 0;
        int totalRewears = 0;
        int monthlyRewears = 0;
        String topName = null;
        UUID topId = null;
        int topRewears = 0;
        int topAmount = 0;

        for (InsightGarment g : garments) {
            int wears = wearCounts.getOrDefault(g.id(), 0);
            int rewears = Math.max(0, wears - 1);
            if (rewears == 0) {
                continue;
            }
            int unitPrice = g.priceAmount() != null && g.priceAmount().signum() > 0
                    ? g.priceAmount().setScale(0, RoundingMode.HALF_UP).intValue()
                    : DEFAULT_CATEGORY_PRICES.getOrDefault(upper(g.category()), 60);
            int perRewear = Math.max(5, (int) Math.round(unitPrice / 6.0));
            int pieceSaved = rewears * perRewear;

            totalRewears += rewears;
            totalSaved += pieceSaved;

            LocalDate lastWorn = lastWornDates.get(g.id());
            if (lastWorn != null && !lastWorn.isBefore(thirtyDaysAgo)) {
                monthlyRewears += rewears;
                monthlySaved += pieceSaved;
            }

            if (pieceSaved > topAmount || (pieceSaved == topAmount && rewears > topRewears)) {
                topAmount = pieceSaved;
                topRewears = rewears;
                topName = g.displayName();
                topId = g.id();
            }
        }

        int avgPerRewear = totalRewears > 0 ? (int) Math.round(totalSaved / (double) totalRewears) : 0;
        return new RewearSavings(
                totalSaved,
                monthlySaved,
                totalRewears,
                monthlyRewears,
                avgPerRewear,
                SAVINGS_GOAL_AMOUNT,
                topName,
                topRewears,
                topAmount,
                topId);
    }

    public static List<StyleBalanceSlice> computeStyleBalance(
            List<InsightGarment> garments,
            Map<UUID, Integer> pairingCounts) {
        if (garments.isEmpty()) {
            return List.of();
        }
        Map<String, List<UUID>> byStyle = new LinkedHashMap<>();
        Map<String, Integer> looksByStyle = new LinkedHashMap<>();
        int totalTags = 0;

        for (InsightGarment g : garments) {
            List<String> styles = g.styles().isEmpty() ? List.of("CASUAL") : g.styles();
            int looks = pairingCounts.getOrDefault(g.id(), 0);
            Set<String> unique = new LinkedHashSet<>();
            for (String s : styles) {
                if (s != null && !s.isBlank()) {
                    unique.add(upper(s));
                }
            }
            for (String style : unique) {
                totalTags++;
                byStyle.computeIfAbsent(style, k -> new ArrayList<>()).add(g.id());
                looksByStyle.merge(style, looks, Integer::sum);
            }
        }

        int denom = Math.max(1, totalTags);
        return byStyle.entrySet().stream()
                .map(e -> new StyleBalanceSlice(
                        e.getKey().toLowerCase(Locale.ROOT),
                        humanize(e.getKey()),
                        percent(e.getValue().size(), denom),
                        looksByStyle.getOrDefault(e.getKey(), 0),
                        e.getKey(),
                        List.copyOf(e.getValue())))
                .sorted(Comparator.comparingInt(StyleBalanceSlice::pct).reversed()
                        .thenComparing(StyleBalanceSlice::label))
                .limit(5)
                .toList();
    }

    public static Versatility computeVersatility(
            List<InsightGarment> garments,
            Map<UUID, Integer> pairingCounts) {
        if (garments.isEmpty()) {
            return new Versatility(0.0, 0, List.of());
        }
        int total = garments.size();
        int totalPairs = 0;
        int reusable = 0;
        for (InsightGarment g : garments) {
            int looks = pairingCounts.getOrDefault(g.id(), 0);
            totalPairs += looks;
            if (looks >= 2) {
                reusable++;
            }
        }
        double avgLooks = roundOneDecimal(totalPairs / (double) total);
        int reusablePct = percent(reusable, total);

        Map<String, List<InsightGarment>> byCat = new LinkedHashMap<>();
        for (InsightGarment g : garments) {
            String bucket = switch (upper(g.category())) {
                case "PANTS", "SKIRTS" -> "BOTTOMS";
                default -> upper(g.category());
            };
            byCat.computeIfAbsent(bucket, k -> new ArrayList<>()).add(g);
        }

        List<VersatilityCategoryStat> categories = byCat.entrySet().stream()
                .map(e -> {
                    List<InsightGarment> list = e.getValue();
                    int catReusable = (int) list.stream()
                            .filter(g -> pairingCounts.getOrDefault(g.id(), 0) >= 2)
                            .count();
                    double catAvg = list.stream()
                            .mapToInt(g -> pairingCounts.getOrDefault(g.id(), 0))
                            .average()
                            .orElse(0.0);
                    return new VersatilityCategoryStat(
                            e.getKey().toLowerCase(Locale.ROOT),
                            categoryLabel(e.getKey()),
                            percent(catReusable, list.size()),
                            roundOneDecimal(catAvg),
                            e.getKey(),
                            list.stream().map(InsightGarment::id).toList());
                })
                .sorted(Comparator.comparingDouble(VersatilityCategoryStat::avgLooks).reversed()
                        .thenComparing(VersatilityCategoryStat::label))
                .toList();

        return new Versatility(avgLooks, reusablePct, categories);
    }

    public static int countMatchedOwnedItems(GapCandidate candidate, List<InsightGarment> owned) {
        if (owned.isEmpty()) {
            return 0;
        }
        String cat = upper(candidate.category());
        return switch (cat) {
            case "TOPS" -> (int) owned.stream().filter(g -> {
                String c = upper(g.category());
                return c.equals("PANTS") || c.equals("SKIRTS") || c.equals("SHOES") || c.equals("OUTERWEAR");
            }).count();
            case "PANTS", "SKIRTS" -> (int) owned.stream().filter(g -> {
                String c = upper(g.category());
                return c.equals("TOPS") || c.equals("SHOES") || c.equals("OUTERWEAR");
            }).count();
            case "SHOES" -> (int) owned.stream().filter(g -> {
                String c = upper(g.category());
                return c.equals("TOPS") || c.equals("PANTS") || c.equals("SKIRTS")
                        || c.equals("DRESSES_JUMPSUITS");
            }).count();
            default -> (int) owned.stream().filter(g -> !upper(g.category()).equals(cat)).count();
        };
    }

    public static List<GapLookPreview> buildGapLookPreviews(
            GapCandidate candidate,
            List<InsightGarment> owned,
            List<EvaluatedCombo> candidateCombos) {
        Map<UUID, InsightGarment> byId = owned.stream()
                .collect(Collectors.toMap(InsightGarment::id, g -> g, (a, b) -> a));

        List<GapLookPreview> previews = new ArrayList<>();
        Set<UUID> seenOutfitIds = new LinkedHashSet<>();

        for (EvaluatedCombo combo : candidateCombos) {
            if (previews.size() >= 4) {
                break;
            }
            if (!combo.garmentIds().contains(candidate.syntheticGarmentId())) {
                continue;
            }
            if (!seenOutfitIds.add(combo.outfitId())) {
                continue;
            }
            String topName = findSlotName(combo.garmentIds(), candidate, byId, Set.of("TOPS", "DRESSES_JUMPSUITS"));
            String bottomName = findSlotName(combo.garmentIds(), candidate, byId, Set.of("PANTS", "SKIRTS"));
            if (topName == null) {
                topName = candidate.thumbLabel();
            }
            if (bottomName == null) {
                bottomName = firstOtherOwnedName(combo.garmentIds(), candidate, byId);
            }
            previews.add(new GapLookPreview(
                    candidate.id() + "-look-" + (previews.size() + 1),
                    combo.contextLabel(),
                    combo.outfitId(),
                    topName,
                    bottomName == null ? "With your closet" : bottomName,
                    candidate.thumbLabel()));
        }

        // Fill remaining slots directly from compatible owned garments when topOutfits omits outerwear/bags.
        if (previews.size() < 3 && !owned.isEmpty()) {
            List<InsightGarment> tops = owned.stream()
                    .filter(g -> upper(g.category()).equals("TOPS") || upper(g.category()).equals("DRESSES_JUMPSUITS"))
                    .toList();
            List<InsightGarment> bottoms = owned.stream()
                    .filter(g -> upper(g.category()).equals("PANTS") || upper(g.category()).equals("SKIRTS"))
                    .toList();
            String cat = upper(candidate.category());

            if (!tops.isEmpty() && !bottoms.isEmpty() && !cat.equals("TOPS") && !cat.equals("PANTS")
                    && !cat.equals("SKIRTS")) {
                for (InsightGarment top : tops) {
                    for (InsightGarment bottom : bottoms) {
                        if (previews.size() >= 3) {
                            break;
                        }
                        UUID outfitId = deterministicId(
                                List.of(candidate.syntheticGarmentId(), top.id(), bottom.id()));
                        if (!seenOutfitIds.add(outfitId)) {
                            continue;
                        }
                        previews.add(new GapLookPreview(
                                candidate.id() + "-look-" + (previews.size() + 1),
                                "Smart Casual",
                                outfitId,
                                top.displayName(),
                                bottom.displayName(),
                                candidate.thumbLabel()));
                    }
                }
            } else if (cat.equals("TOPS") && !bottoms.isEmpty()) {
                for (InsightGarment bottom : bottoms) {
                    if (previews.size() >= 3) {
                        break;
                    }
                    UUID outfitId = deterministicId(List.of(candidate.syntheticGarmentId(), bottom.id()));
                    if (!seenOutfitIds.add(outfitId)) {
                        continue;
                    }
                    previews.add(new GapLookPreview(
                            candidate.id() + "-look-" + (previews.size() + 1),
                            "Everyday",
                            outfitId,
                            candidate.thumbLabel(),
                            bottom.displayName(),
                            candidate.thumbLabel()));
                }
            } else if ((cat.equals("PANTS") || cat.equals("SKIRTS")) && !tops.isEmpty()) {
                for (InsightGarment top : tops) {
                    if (previews.size() >= 3) {
                        break;
                    }
                    UUID outfitId = deterministicId(List.of(candidate.syntheticGarmentId(), top.id()));
                    if (!seenOutfitIds.add(outfitId)) {
                        continue;
                    }
                    previews.add(new GapLookPreview(
                            candidate.id() + "-look-" + (previews.size() + 1),
                            "Everyday",
                            outfitId,
                            top.displayName(),
                            candidate.thumbLabel(),
                            candidate.thumbLabel()));
                }
            }
        }
        return previews;
    }

    public record EvaluatedCombo(UUID outfitId, String contextLabel, List<UUID> garmentIds) {
    }

    public static List<AboutRow> buildAboutRows(
            int piecesInCloset,
            int essentialsOwned,
            int essentialsTotal,
            int gapsCount,
            int unwornCount) {
        if (piecesInCloset == 0) {
            return List.of(
                    new AboutRow("getting-started", "sparkles", "Build your capsule",
                            "Add tops, bottoms, and shoes to unlock outfit counts and color insights."),
                    new AboutRow("gap-engine", "lightbulb", "Smart gap scoring",
                            "Each suggested essential is tested against your real closet items."));
        }
        return List.of(
                new AboutRow("capsule-score", "target", "Capsule coverage",
                        essentialsOwned + " of " + essentialsTotal + " core slots filled across key categories."),
                new AboutRow("rotation-health", "repeat", "Rotation check",
                        unwornCount == 0
                                ? "All garments are actively worn."
                                : unwornCount + (unwornCount == 1 ? " piece is sitting idle."
                                        : " pieces are sitting idle.")),
                new AboutRow("gaps-method", "layers", "Gap multiplier",
                        gapsCount == 0
                                ? "You marked every curated essential as owned."
                                : gapsCount + " candidate essentials ranked by unlocked outfit delta."));
    }

    private static String findSlotName(
            List<UUID> ids, GapCandidate candidate, Map<UUID, InsightGarment> byId, Set<String> categories) {
        if (categories.contains(upper(candidate.category())) && ids.contains(candidate.syntheticGarmentId())) {
            return candidate.thumbLabel();
        }
        for (UUID id : ids) {
            InsightGarment g = byId.get(id);
            if (g != null && categories.contains(upper(g.category()))) {
                return g.displayName();
            }
        }
        return null;
    }

    private static String firstOtherOwnedName(
            List<UUID> ids, GapCandidate candidate, Map<UUID, InsightGarment> byId) {
        for (UUID id : ids) {
            if (id.equals(candidate.syntheticGarmentId())) {
                continue;
            }
            InsightGarment g = byId.get(id);
            if (g != null) {
                return g.displayName();
            }
        }
        return null;
    }

    private static UUID deterministicId(Collection<UUID> ids) {
        String key = ids.stream()
                .distinct()
                .sorted(Comparator.comparing(UUID::toString))
                .map(UUID::toString)
                .collect(Collectors.joining(","));
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }

    public static String categoryLabel(String category) {
        return switch (upper(category)) {
            case "TOPS" -> "Tops";
            case "BOTTOMS" -> "Bottoms";
            case "PANTS" -> "Pants";
            case "SKIRTS" -> "Skirts";
            case "OUTERWEAR" -> "Outerwear";
            case "SHOES" -> "Shoes";
            case "BAGS" -> "Bags";
            case "DRESSES_JUMPSUITS" -> "Dresses/Jumpsuits";
            case "HEADWEAR" -> "Headwear";
            default -> humanize(category);
        };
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
