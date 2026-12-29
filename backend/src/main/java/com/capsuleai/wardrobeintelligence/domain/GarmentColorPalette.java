package com.capsuleai.wardrobeintelligence.domain;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Complete color metadata mapping for all 34 Wardrobe {@code GarmentColor} codes. */
public final class GarmentColorPalette {

    public record ColorMeta(
            String code,
            String name,
            String hex,
            boolean neutral,
            boolean hasBorder,
            String description) {
    }

    private static final ColorMeta FALLBACK = new ColorMeta(
            "GRAY", "Neutral", "#8E8E93", true, false, "Versatile neutral tone");

    private static final Map<String, ColorMeta> BY_CODE;

    static {
        Map<String, ColorMeta> m = new LinkedHashMap<>();
        put(m, "WHITE", "White", "#FFFFFF", true, true, "Crisp light neutral");
        put(m, "IVORY", "Ivory", "#F8F4EC", true, true, "Soft warm off-white");
        put(m, "BEIGE", "Beige", "#DFD3BF", true, true, "Warm capsule neutral");
        put(m, "LIGHT_GRAY", "Light Gray", "#C7C9CC", true, false, "Cool light neutral");
        put(m, "DARK_GRAY", "Dark Gray", "#4A4E54", true, false, "Structured mid-dark anchor");
        put(m, "BLACK", "Black", "#1C1C1E", true, false, "Timeless dark foundation");
        put(m, "LIGHT_YELLOW", "Light Yellow", "#F7E79C", false, true, "Soft sunlit accent");
        put(m, "YELLOW", "Yellow", "#EAB308", false, false, "Bright energizing hue");
        put(m, "TURMERIC", "Turmeric", "#C98A1C", false, false, "Spiced golden ochre");
        put(m, "ORANGE", "Orange", "#EA580C", false, false, "Warm statement accent");
        put(m, "CORAL", "Coral", "#F07167", false, false, "Lively warm pink-orange");
        put(m, "RED", "Red", "#C81E1E", false, false, "Bold classic focal hue");
        put(m, "PINK", "Pink", "#F2A6B3", false, false, "Soft rosy tone");
        put(m, "HOT_PINK", "Hot Pink", "#DB2777", false, false, "Vibrant magenta-pink");
        put(m, "LIGHT_GREEN", "Light Green", "#A7D7A9", false, false, "Fresh soft botanical");
        put(m, "GREEN", "Green", "#2E7D32", false, false, "Balanced forest tone");
        put(m, "OLIVE", "Olive", "#6B7042", true, false, "Earthy muted green");
        put(m, "DARK_OLIVE", "Dark Olive", "#3F4529", true, false, "Deep utilitarian green");
        put(m, "TEAL", "Teal", "#0F766E", false, false, "Rich blue-green accent");
        put(m, "KHAKI", "Khaki", "#B5A57E", true, false, "Utilitarian warm neutral");
        put(m, "CYAN", "Cyan", "#06B6D4", false, false, "Clear cool aqua");
        put(m, "SKY_BLUE", "Sky Blue", "#7CC4FA", false, false, "Airy daytime blue");
        put(m, "BLUE", "Blue", "#2563EB", false, false, "Clean everyday blue");
        put(m, "NAVY", "Navy", "#1E3A5F", true, false, "Polished dark blue anchor");
        put(m, "LAVENDER", "Lavender", "#B7A6E6", false, false, "Muted cool pastel");
        put(m, "PURPLE", "Purple", "#6D28D9", false, false, "Rich jewel-toned accent");
        put(m, "BURGUNDY", "Burgundy", "#6E1D2A", false, false, "Deep wine accent");
        put(m, "CAMEL", "Camel", "#C19A6B", true, false, "Elevated warm neutral");
        put(m, "BROWN", "Brown", "#7A4B2A", true, false, "Grounded earth neutral");
        put(m, "DARK_BROWN", "Dark Brown", "#3E2723", true, false, "Deep espresso neutral");
        put(m, "MAGENTA", "Magenta", "#BE185D", false, false, "Bold berry accent");
        put(m, "GOLD", "Gold", "#C8A137", true, false, "Warm metallic accent");
        put(m, "SILVER", "Silver", "#BFC5CC", true, true, "Cool metallic neutral");
        put(m, "COLORFUL", "Colorful", "#7C3AED", false, false, "Multicolored statement piece");
        BY_CODE = Map.copyOf(m);
    }

    private GarmentColorPalette() {
    }

    public static ColorMeta lookup(String colorCode) {
        if (colorCode == null || colorCode.isBlank()) {
            return FALLBACK;
        }
        String normalized = colorCode.trim().toUpperCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
        return BY_CODE.getOrDefault(normalized, FALLBACK);
    }

    public static int size() {
        return BY_CODE.size();
    }

    public static boolean isNeutral(String colorCode) {
        return lookup(colorCode).neutral();
    }

    public static String hexOf(String colorCode) {
        return lookup(colorCode).hex();
    }

    private static void put(Map<String, ColorMeta> map, String code, String name, String hex,
                            boolean neutral, boolean hasBorder, String description) {
        map.put(code, new ColorMeta(code, name, hex, neutral, hasBorder, description));
    }
}
