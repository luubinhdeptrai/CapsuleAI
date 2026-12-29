package com.capsuleai.wardrobeintelligence.domain;

import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.DnaSummary;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.GapLookPreview;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.InsightGarment;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.PairedPiece;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.RewearSavings;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.RotationBalance;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.SlotSummary;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.UnwornItem;
import com.capsuleai.wardrobeintelligence.domain.WardrobeInsightsCalculator.Versatility;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WardrobeInsightsCalculatorTest {

    private static final Instant NOW = Instant.parse("2026-12-29T10:00:00Z");
    private static final LocalDate TODAY = LocalDate.of(2026, 12, 29);

    @Test
    void handlesEmptyClosetWithoutDivisionByZero() {
        List<SlotSummary> slots = WardrobeInsightsCalculator.computeSlots(List.of());
        assertThat(WardrobeInsightsCalculator.computeEssentialsOwned(slots)).isZero();
        assertThat(WardrobeInsightsCalculator.percent(0, 0)).isZero();
        assertThat(WardrobeInsightsCalculator.idleSummaryLabel(0, 0))
                .contains("Add pieces");

        DnaSummary dna = WardrobeInsightsCalculator.computeWardrobeDna(List.of());
        assertThat(dna.neutralPct()).isZero();
        assertThat(dna.archetypeTitle()).isEqualTo("Blank Canvas");
        assertThat(dna.swatches()).isEmpty();
        assertThat(dna.fabrics()).isEmpty();
        assertThat(dna.seasons()).isEmpty();

        RotationBalance rotation = WardrobeInsightsCalculator.computeRotationBalance(List.of(), Map.of());
        assertThat(rotation.balanceScorePct()).isZero();
        assertThat(rotation.avgWearsPerPiece()).isZero();
        assertThat(rotation.mostRepeated()).isNull();
        assertThat(rotation.leastWorn()).isNull();
        assertThat(rotation.tiers()).hasSize(4);

        RewearSavings savings = WardrobeInsightsCalculator.computeRewearSavings(
                List.of(), Map.of(), Map.of(), TODAY);
        assertThat(savings.totalSavedAmount()).isZero();
        assertThat(savings.rewearCount()).isZero();
        assertThat(savings.topSaverPieceName()).isNull();
        assertThat(savings.topSaverItemId()).isNull();

        Versatility versatility = WardrobeInsightsCalculator.computeVersatility(List.of(), Map.of());
        assertThat(versatility.avgLooksPerPiece()).isZero();
        assertThat(versatility.reusablePiecesPct()).isZero();
        assertThat(versatility.categories()).isEmpty();
    }

    @Test
    void mapsAll34GarmentColorsToValidHexCodes() {
        List<String> allCodes = List.of(
                "WHITE", "IVORY", "BEIGE", "LIGHT_GRAY", "DARK_GRAY", "BLACK",
                "LIGHT_YELLOW", "YELLOW", "TURMERIC", "ORANGE", "CORAL", "RED",
                "PINK", "HOT_PINK", "LIGHT_GREEN", "GREEN", "OLIVE", "DARK_OLIVE",
                "TEAL", "KHAKI", "CYAN", "SKY_BLUE", "BLUE", "NAVY",
                "LAVENDER", "PURPLE", "BURGUNDY", "CAMEL", "BROWN", "DARK_BROWN",
                "MAGENTA", "GOLD", "SILVER", "COLORFUL");

        assertThat(GarmentColorPalette.size()).isEqualTo(34);
        for (String code : allCodes) {
            GarmentColorPalette.ColorMeta meta = GarmentColorPalette.lookup(code);
            assertThat(meta.code()).isEqualTo(code);
            assertThat(meta.hex()).matches("^#[0-9A-F]{6}$");
            assertThat(meta.name()).isNotBlank();
        }
        assertThat(GarmentColorPalette.isNeutral("WHITE")).isTrue();
        assertThat(GarmentColorPalette.isNeutral("NAVY")).isTrue();
        assertThat(GarmentColorPalette.isNeutral("RED")).isFalse();
        assertThat(GarmentColorPalette.lookup("WHITE").hasBorder()).isTrue();
    }

    @Test
    void normalizesCategoryFilterAliases() {
        assertThat(InsightsCategoryFilter.parse(null).matches("TOPS")).isTrue();
        assertThat(InsightsCategoryFilter.parse("All").matches("BAGS")).isTrue();
        assertThat(InsightsCategoryFilter.parse("Outer").matches("OUTERWEAR")).isTrue();
        assertThat(InsightsCategoryFilter.parse("Outer").matches("TOPS")).isFalse();
        assertThat(InsightsCategoryFilter.parse("Bottoms").matches("PANTS")).isTrue();
        assertThat(InsightsCategoryFilter.parse("Bottoms").matches("SKIRTS")).isTrue();
        assertThat(InsightsCategoryFilter.parse("Bottoms").matches("TOPS")).isFalse();
        assertThat(InsightsCategoryFilter.parse("Dresses/Jumpsuits").matches("DRESSES_JUMPSUITS")).isTrue();
        assertThat(InsightsCategoryFilter.parse("INVALID_CAT").isValid()).isFalse();
    }

    @Test
    void computesDnaRotationSavingsVersatilityAndUnwornItems() {
        UUID topId = UUID.randomUUID();
        UUID pantsId = UUID.randomUUID();
        UUID coatId = UUID.randomUUID();
        UUID redTopId = UUID.randomUUID();

        List<InsightGarment> garments = List.of(
                new InsightGarment(topId, "White Tee", "TOPS", "T_SHIRTS", "WHITE",
                        List.of("LINEN"), "SOLID", List.of("MINIMALIST"), "REGULAR", "SHORT_SLEEVE",
                        "Uniqlo", new BigDecimal("30.00"), true, NOW.minusSeconds(86400 * 30L)),
                new InsightGarment(pantsId, "Black Trousers", "PANTS", "TROUSERS", "BLACK",
                        List.of("COTTON"), "SOLID", List.of("BUSINESS_CASUAL", "MINIMALIST"), null, null,
                        "COS", new BigDecimal("90.00"), true, NOW.minusSeconds(86400 * 20L)),
                new InsightGarment(coatId, "Camel Wool Coat", "OUTERWEAR", "COATS", "CAMEL",
                        List.of("WOOL"), "SOLID", List.of("CLASSIC"), null, null,
                        "Mango", null, false, NOW.minusSeconds(86400 * 25L)),
                new InsightGarment(redTopId, "Red Silk Blouse", "TOPS", "BLOUSES", "RED",
                        List.of("SILK"), "SOLID", List.of("DRESSY"), "REGULAR", "SLEEVELESS",
                        "Zara", new BigDecimal("60.00"), true, NOW.minusSeconds(86400 * 2L)));

        DnaSummary dna = WardrobeInsightsCalculator.computeWardrobeDna(garments);
        assertThat(dna.neutralPct()).isEqualTo(75);
        assertThat(dna.archetypeTitle()).isEqualTo("Minimalist Neutral");
        assertThat(dna.swatches()).hasSize(4);
        assertThat(dna.fabrics()).isNotEmpty();
        assertThat(dna.seasons()).extracting(WardrobeInsightsCalculator.BreakdownStat::id)
                .contains("fall-winter", "spring-summer", "all-season");

        Map<UUID, Integer> wears = Map.of(topId, 5, pantsId, 2, coatId, 1);
        Map<UUID, LocalDate> lastWorn = Map.of(
                topId, TODAY.minusDays(1),
                pantsId, TODAY.minusDays(5),
                coatId, TODAY.minusDays(20));

        RotationBalance rotation = WardrobeInsightsCalculator.computeRotationBalance(garments, wears);
        assertThat(rotation.activePiecesCount()).isEqualTo(3);
        assertThat(rotation.totalPiecesCount()).isEqualTo(4);
        assertThat(rotation.balanceScorePct()).isEqualTo(75);
        assertThat(rotation.mostRepeated().itemId()).isEqualTo(topId);
        assertThat(rotation.mostRepeated().wearCount()).isEqualTo(5);
        assertThat(rotation.leastWorn().itemId()).isEqualTo(redTopId);
        assertThat(rotation.leastWorn().wearCount()).isZero();

        RewearSavings savings = WardrobeInsightsCalculator.computeRewearSavings(garments, wears, lastWorn, TODAY);
        // top: 4 rewears * max(5, round(30/6)=5) = 20; pants: 1 rewear * max(5, round(90/6)=15) = 15
        assertThat(savings.rewearCount()).isEqualTo(5);
        assertThat(savings.totalSavedAmount()).isEqualTo(35);
        assertThat(savings.topSaverItemId()).isEqualTo(topId);
        assertThat(savings.topSaverAmount()).isEqualTo(20);

        List<UnwornItem> unworn = WardrobeInsightsCalculator.computeUnwornItems(garments, wears, lastWorn, TODAY);
        assertThat(unworn).extracting(UnwornItem::itemId).containsExactly(redTopId, coatId);
        assertThat(unworn).extracting(UnwornItem::category).containsExactly("TOPS", "OUTERWEAR");

        Map<UUID, Integer> pairings = Map.of(topId, 6, pantsId, 8, coatId, 4, redTopId, 1);
        List<PairedPiece> bottoms = WardrobeInsightsCalculator.computeMostPaired(
                garments, pairings, InsightsCategoryFilter.parse("Bottoms"));
        assertThat(bottoms).extracting(PairedPiece::itemId).containsExactly(pantsId);

        Versatility versatility = WardrobeInsightsCalculator.computeVersatility(garments, pairings);
        assertThat(versatility.reusablePiecesPct()).isEqualTo(75);

        GapCandidate blazer = CapsuleGapCatalog.findById("gap-navy-blazer").orElseThrow();
        assertThat(WardrobeInsightsCalculator.countMatchedOwnedItems(blazer, garments)).isEqualTo(3);
        List<GapLookPreview> previews = WardrobeInsightsCalculator.buildGapLookPreviews(blazer, garments, List.of());
        assertThat(previews).isNotEmpty();
        assertThat(previews.getFirst().proposedLabel()).isEqualTo("Navy Blazer");
    }

    @Test
    void catalogHasTenDistinctCuratedCandidates() {
        List<GapCandidate> all = CapsuleGapCatalog.all();
        assertThat(all).hasSize(10);
        assertThat(all).extracting(GapCandidate::id).doesNotHaveDuplicates().contains(
                "gap-white-oxford", "gap-navy-blazer", "gap-beige-trench", "gap-charcoal-trousers",
                "gap-white-sneakers", "gap-dark-jeans", "gap-knit-cardigan", "gap-leather-loafers",
                "gap-structured-tote", "gap-midi-skirt");
    }
}
