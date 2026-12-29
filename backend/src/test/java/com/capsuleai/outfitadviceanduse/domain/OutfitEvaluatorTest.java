package com.capsuleai.outfitadviceanduse.domain;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OutfitEvaluatorTest {

    private final OutfitEvaluator evaluator = new OutfitEvaluator();

    private static OutfitEvaluator.GarmentInput garment(
            UUID id, String name, String category, String color, List<String> materials, List<String> styles,
            String sleeve) {
        return new OutfitEvaluator.GarmentInput(
                id, name, category, null, color, materials, "SOLID", styles, null, sleeve, "Uniqlo", false);
    }

    @Test
    void returnsEmptyReportForEmptyCloset() {
        OutfitEvaluator.Result result = evaluator.evaluate(List.of(), OutfitEvaluator.ScoringContext.empty());
        assertThat(result.totalValidOutfits()).isZero();
        assertThat(result.topOutfits()).isEmpty();
        assertThat(result.garmentPairingCounts()).isEmpty();
    }

    @Test
    void fallsBackToTwoPiecePairsWhenClosetHasNoShoes() {
        UUID topId = UUID.randomUUID();
        UUID pantsId = UUID.randomUUID();
        List<OutfitEvaluator.GarmentInput> items = List.of(
                garment(topId, "White Tee", "TOPS", "WHITE", List.of("COTTON"), List.of("MINIMALIST"), "SHORT_SLEEVE"),
                garment(pantsId, "Black Trousers", "PANTS", "BLACK", List.of("COTTON"), List.of("CLASSIC"), null));

        OutfitEvaluator.Result result = evaluator.evaluate(items, OutfitEvaluator.ScoringContext.empty());
        assertThat(result.totalValidOutfits()).isEqualTo(1);
        assertThat(result.topOutfits()).hasSize(1);
        assertThat(result.topOutfits().getFirst().summary()).contains("Add shoes");
        assertThat(result.topOutfits().getFirst().garmentIds()).containsExactlyInAnyOrder(topId, pantsId);
    }

    @Test
    void generatesCompleteDeterministicOutfitsAndPairingCounts() {
        UUID top1 = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID top2 = UUID.fromString("00000000-0000-0000-0000-000000000002");
        UUID pants = UUID.fromString("00000000-0000-0000-0000-000000000003");
        UUID dress = UUID.fromString("00000000-0000-0000-0000-000000000004");
        UUID shoes = UUID.fromString("00000000-0000-0000-0000-000000000005");

        List<OutfitEvaluator.GarmentInput> items = List.of(
                garment(top1, "Oxford Shirt", "TOPS", "WHITE", List.of("COTTON"), List.of("CLASSIC"), "LONG_SLEEVE"),
                garment(top2, "Linen Tee", "TOPS", "NAVY", List.of("LINEN"), List.of("CASUAL"), "SHORT_SLEEVE"),
                garment(pants, "Chinos", "PANTS", "BEIGE", List.of("COTTON"), List.of("BUSINESS_CASUAL"), null),
                garment(dress, "Midi Dress", "DRESSES_JUMPSUITS", "BLACK", List.of("SILK"), List.of("FORMAL"), null),
                garment(shoes, "Loafers", "SHOES", "BROWN", List.of("LEATHER"), List.of("CLASSIC"), null));

        OutfitEvaluator.ScoringContext ctx = new OutfitEvaluator.ScoringContext(
                Set.of("CLASSIC"), Map.of(), 24.0, "CLEAR", Map.of(), Map.of(), Map.of());

        OutfitEvaluator.Result first = evaluator.evaluate(items, ctx);
        OutfitEvaluator.Result second = evaluator.evaluate(items.reversed(), ctx);

        // 2*1*1 three-piece + 1*1 dress = 3
        assertThat(first.totalValidOutfits()).isEqualTo(3);
        assertThat(first.topOutfits()).hasSize(3);
        assertThat(first.topOutfits()).isEqualTo(second.topOutfits());
        assertThat(first.garmentPairingCounts().get(shoes)).isEqualTo(3);
        assertThat(first.garmentPairingCounts().get(top1)).isEqualTo(1);
    }

    @Test
    void boostsLikedAndDownranksDislikedAndRespectsWeather() {
        UUID likedTop = UUID.fromString("00000000-0000-0000-0000-000000000010");
        UUID dislikedTop = UUID.fromString("00000000-0000-0000-0000-000000000011");
        UUID pants = UUID.fromString("00000000-0000-0000-0000-000000000012");
        UUID shoes = UUID.fromString("00000000-0000-0000-0000-000000000013");

        List<OutfitEvaluator.GarmentInput> items = List.of(
                garment(likedTop, "Linen Shirt", "TOPS", "WHITE", List.of("LINEN"), List.of("MINIMALIST"), "SHORT_SLEEVE"),
                garment(dislikedTop, "Wool Sweater", "TOPS", "WHITE", List.of("WOOL"), List.of("MINIMALIST"), "LONG_SLEEVE"),
                garment(pants, "Navy Pants", "PANTS", "NAVY", List.of("COTTON"), List.of("MINIMALIST"), null),
                garment(shoes, "Sneakers", "SHOES", "WHITE", List.of("LEATHER"), List.of("MINIMALIST"), null));

        OutfitEvaluator.ScoringContext hotAndLiked = new OutfitEvaluator.ScoringContext(
                Set.of("MINIMAL"), Map.of(), 32.0, "CLEAR",
                Map.of(likedTop, 2), Map.of(dislikedTop, 2), Map.of());

        OutfitEvaluator.Result result = evaluator.evaluate(items, hotAndLiked);
        assertThat(result.topOutfits().getFirst().garmentIds()).contains(likedTop);
        assertThat(result.topOutfits().getFirst().matchScore())
                .isGreaterThan(result.topOutfits().getLast().matchScore());
    }

    @Test
    void shuffleSlotSwapsToAnotherGarmentInSameCategory() {
        UUID top1 = UUID.randomUUID();
        UUID top2 = UUID.randomUUID();
        UUID pants = UUID.randomUUID();
        UUID shoes = UUID.randomUUID();

        var gTop1 = garment(top1, "Top 1", "TOPS", "WHITE", List.of("COTTON"), List.of("CASUAL"), "SHORT_SLEEVE");
        var gTop2 = garment(top2, "Top 2", "TOPS", "BLACK", List.of("COTTON"), List.of("CASUAL"), "SHORT_SLEEVE");
        var gPants = garment(pants, "Pants", "PANTS", "NAVY", List.of("COTTON"), List.of("CASUAL"), null);
        var gShoes = garment(shoes, "Shoes", "SHOES", "WHITE", List.of("LEATHER"), List.of("CASUAL"), null);

        List<OutfitEvaluator.GarmentInput> shuffled = evaluator.shuffleSlot(
                List.of(gTop1, gPants, gShoes),
                OutfitSlot.TOP,
                List.of(gTop1, gTop2, gPants, gShoes),
                OutfitEvaluator.ScoringContext.empty());

        assertThat(shuffled).extracting(OutfitEvaluator.GarmentInput::id)
                .containsExactlyInAnyOrder(top2, pants, shoes);
    }
}
