package com.capsuleai.wardrobeintelligence.domain;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Fixed catalog of 10 curated capsule essential candidates. */
public final class CapsuleGapCatalog {

    private static final List<GapCandidate> ALL = List.of(
            candidate(
                    "gap-white-oxford",
                    "Crisp White Oxford Shirt",
                    "TOPS",
                    "SHIRTS",
                    "WHITE",
                    List.of("COTTON"),
                    "SOLID",
                    List.of("CLASSIC", "BUSINESS_CASUAL", "MINIMALIST"),
                    "REGULAR",
                    "LONG_SLEEVE",
                    "$68",
                    "3–5 yrs",
                    "White Oxford",
                    "tshirt"),
            candidate(
                    "gap-navy-blazer",
                    "Tailored Navy Blazer",
                    "OUTERWEAR",
                    "BLAZERS",
                    "NAVY",
                    List.of("WOOL", "COTTON"),
                    "SOLID",
                    List.of("BUSINESS_CASUAL", "CLASSIC", "FORMAL"),
                    null,
                    null,
                    "$195",
                    "5+ yrs",
                    "Navy Blazer",
                    "jacket"),
            candidate(
                    "gap-beige-trench",
                    "Classic Beige Trench Coat",
                    "OUTERWEAR",
                    "TRENCH_COATS",
                    "BEIGE",
                    List.of("COTTON", "POLYESTER"),
                    "SOLID",
                    List.of("CLASSIC", "MINIMALIST", "BUSINESS_CASUAL"),
                    null,
                    null,
                    "$210",
                    "5+ yrs",
                    "Beige Trench",
                    "coat"),
            candidate(
                    "gap-charcoal-trousers",
                    "Charcoal Tailored Trousers",
                    "PANTS",
                    "TROUSERS",
                    "DARK_GRAY",
                    List.of("WOOL", "POLYESTER"),
                    "SOLID",
                    List.of("BUSINESS_CASUAL", "MINIMALIST", "CLASSIC"),
                    null,
                    null,
                    "$110",
                    "3–4 yrs",
                    "Charcoal Trousers",
                    "pants"),
            candidate(
                    "gap-white-sneakers",
                    "Minimal White Leather Sneakers",
                    "SHOES",
                    "SNEAKERS",
                    "WHITE",
                    List.of("LEATHER"),
                    "SOLID",
                    List.of("CASUAL", "MINIMALIST", "COMFORTABLE"),
                    null,
                    null,
                    "$125",
                    "2–3 yrs",
                    "White Sneakers",
                    "shoe"),
            candidate(
                    "gap-dark-jeans",
                    "Dark Wash Straight Jeans",
                    "PANTS",
                    "JEANS",
                    "NAVY",
                    List.of("DENIM", "COTTON"),
                    "SOLID",
                    List.of("CASUAL", "CLASSIC", "MODERN"),
                    null,
                    null,
                    "$95",
                    "4+ yrs",
                    "Dark Jeans",
                    "pants"),
            candidate(
                    "gap-knit-cardigan",
                    "Camel Knit Cardigan",
                    "OUTERWEAR",
                    "CARDIGANS",
                    "CAMEL",
                    List.of("WOOL", "CASHMERE"),
                    "SOLID",
                    List.of("CLASSIC", "COMFORTABLE", "MINIMALIST"),
                    null,
                    null,
                    "$120",
                    "3–5 yrs",
                    "Knit Cardigan",
                    "cardigan"),
            candidate(
                    "gap-leather-loafers",
                    "Dark Brown Leather Loafers",
                    "SHOES",
                    "LOAFERS_AND_LOAFER_MULES",
                    "DARK_BROWN",
                    List.of("LEATHER"),
                    "SOLID",
                    List.of("CLASSIC", "BUSINESS_CASUAL", "FORMAL"),
                    null,
                    null,
                    "$165",
                    "4–6 yrs",
                    "Leather Loafers",
                    "shoe"),
            candidate(
                    "gap-structured-tote",
                    "Structured Black Tote",
                    "BAGS",
                    "TOTE",
                    "BLACK",
                    List.of("LEATHER"),
                    "SOLID",
                    List.of("MINIMALIST", "BUSINESS_CASUAL", "MODERN"),
                    null,
                    null,
                    "$185",
                    "5+ yrs",
                    "Structured Tote",
                    "bag"),
            candidate(
                    "gap-midi-skirt",
                    "Black Bias Midi Skirt",
                    "SKIRTS",
                    "MIDI_SKIRTS",
                    "BLACK",
                    List.of("VISCOSE", "SILK"),
                    "SOLID",
                    List.of("CLASSIC", "MINIMALIST", "DRESSY"),
                    null,
                    null,
                    "$88",
                    "3–4 yrs",
                    "Midi Skirt",
                    "skirt"));

    private static final Map<String, GapCandidate> BY_ID;

    static {
        Map<String, GapCandidate> index = new LinkedHashMap<>();
        for (GapCandidate c : ALL) {
            index.put(c.id(), c);
        }
        BY_ID = Map.copyOf(index);
    }

    private CapsuleGapCatalog() {
    }

    public static List<GapCandidate> all() {
        return ALL;
    }

    public static Optional<GapCandidate> findById(String gapId) {
        if (gapId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_ID.get(gapId.trim()));
    }

    private static GapCandidate candidate(
            String id,
            String title,
            String category,
            String subtype,
            String color,
            List<String> materials,
            String pattern,
            List<String> styles,
            String fit,
            String sleeveLength,
            String estimatedPrice,
            String wearDuration,
            String thumbLabel,
            String icon) {
        return new GapCandidate(
                id,
                GapCandidate.deterministicCandidateId(id),
                title,
                category,
                subtype,
                color,
                materials,
                pattern,
                styles,
                fit,
                sleeveLength,
                estimatedPrice,
                wearDuration,
                thumbLabel,
                icon);
    }
}
