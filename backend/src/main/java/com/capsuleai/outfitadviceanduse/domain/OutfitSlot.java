package com.capsuleai.outfitadviceanduse.domain;

import java.util.Locale;
import java.util.Optional;
import java.util.Set;

/** Display/shuffle slot role for garments inside an outfit. */
public enum OutfitSlot {
    TOP(1, Set.of("TOPS")),
    DRESS(1, Set.of("DRESSES_JUMPSUITS")),
    BOTTOM(2, Set.of("PANTS", "SKIRTS")),
    OUTERWEAR(3, Set.of("OUTERWEAR")),
    SHOES(4, Set.of("SHOES")),
    BAG(5, Set.of("BAGS")),
    HEADWEAR(6, Set.of("HEADWEAR"));

    private final int displayOrder;
    private final Set<String> categories;

    OutfitSlot(int displayOrder, Set<String> categories) {
        this.displayOrder = displayOrder;
        this.categories = categories;
    }

    public int displayOrder() {
        return displayOrder;
    }

    public Set<String> acceptedCategories() {
        return categories;
    }

    public boolean acceptsCategory(String category) {
        return category != null && categories.contains(category.trim().toUpperCase(Locale.ROOT));
    }

    public static OutfitSlot fromCategory(String category) {
        if (category == null) {
            return TOP;
        }
        return switch (category.trim().toUpperCase(Locale.ROOT)) {
            case "TOPS" -> TOP;
            case "DRESSES_JUMPSUITS" -> DRESS;
            case "PANTS", "SKIRTS" -> BOTTOM;
            case "OUTERWEAR" -> OUTERWEAR;
            case "SHOES" -> SHOES;
            case "BAGS" -> BAG;
            case "HEADWEAR" -> HEADWEAR;
            default -> TOP;
        };
    }

    public static Optional<OutfitSlot> parseRequestedSlot(String raw) {
        if (raw == null || raw.isBlank()) {
            return Optional.empty();
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "TOP", "TOPS" -> Optional.of(TOP);
            case "DRESS", "DRESSES", "DRESSES_JUMPSUITS", "JUMPSUIT" -> Optional.of(DRESS);
            case "BOTTOM", "BOTTOMS", "PANTS", "SKIRT", "SKIRTS" -> Optional.of(BOTTOM);
            case "OUTERWEAR", "JACKET", "COAT", "LAYER" -> Optional.of(OUTERWEAR);
            case "SHOE", "SHOES", "FOOTWEAR" -> Optional.of(SHOES);
            case "BAG", "BAGS", "ACCESSORY" -> Optional.of(BAG);
            case "HEADWEAR", "HAT", "CAP" -> Optional.of(HEADWEAR);
            default -> Optional.empty();
        };
    }
}
