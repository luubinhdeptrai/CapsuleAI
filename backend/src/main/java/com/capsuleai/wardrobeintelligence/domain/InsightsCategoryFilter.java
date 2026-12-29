package com.capsuleai.wardrobeintelligence.domain;

import java.util.Locale;
import java.util.Set;

/** Normalizes category query parameters accepting both Wardrobe enum codes and UI labels. */
public final class InsightsCategoryFilter {

    private static final Set<String> ALL_CATEGORIES = Set.of(
            "TOPS", "DRESSES_JUMPSUITS", "PANTS", "SKIRTS",
            "OUTERWEAR", "SHOES", "BAGS", "HEADWEAR");

    private final Set<String> matchedCategories;
    private final String canonical;

    private InsightsCategoryFilter(String canonical, Set<String> matchedCategories) {
        this.canonical = canonical;
        this.matchedCategories = matchedCategories;
    }

    public static InsightsCategoryFilter parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return all();
        }
        String norm = raw.trim().toUpperCase(Locale.ROOT)
                .replace('/', '_')
                .replace('-', '_')
                .replace(' ', '_');
        return switch (norm) {
            case "ALL" -> all();
            case "TOP", "TOPS" -> new InsightsCategoryFilter("TOPS", Set.of("TOPS"));
            case "BOTTOM", "BOTTOMS" -> new InsightsCategoryFilter("BOTTOMS", Set.of("PANTS", "SKIRTS"));
            case "PANT", "PANTS" -> new InsightsCategoryFilter("PANTS", Set.of("PANTS"));
            case "SKIRT", "SKIRTS" -> new InsightsCategoryFilter("SKIRTS", Set.of("SKIRTS"));
            case "OUTER", "OUTERWEAR" -> new InsightsCategoryFilter("OUTERWEAR", Set.of("OUTERWEAR"));
            case "SHOE", "SHOES" -> new InsightsCategoryFilter("SHOES", Set.of("SHOES"));
            case "DRESS", "DRESSES", "DRESSES_JUMPSUITS", "JUMPSUITS" ->
                    new InsightsCategoryFilter("DRESSES_JUMPSUITS", Set.of("DRESSES_JUMPSUITS"));
            case "BAG", "BAGS" -> new InsightsCategoryFilter("BAGS", Set.of("BAGS"));
            case "HEADWEAR", "HAT", "HATS" -> new InsightsCategoryFilter("HEADWEAR", Set.of("HEADWEAR"));
            default -> new InsightsCategoryFilter(norm, Set.of());
        };
    }

    public static InsightsCategoryFilter all() {
        return new InsightsCategoryFilter("ALL", ALL_CATEGORIES);
    }

    public boolean isValid() {
        return !matchedCategories.isEmpty();
    }

    public String canonical() {
        return canonical;
    }

    public boolean matches(String garmentCategory) {
        if (garmentCategory == null) {
            return false;
        }
        return matchedCategories.contains(garmentCategory.trim().toUpperCase(Locale.ROOT));
    }
}
