package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.identity.support.IdentityIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Integration tests for Wardrobe Intelligence endpoints on real PostgreSQL migrated through V19. */
class WardrobeInsightsApiIT extends IdentityIntegrationTestSupport {

    private static final String INSIGHTS = "/api/v1/insights";
    private static final String GARMENTS = "/api/v1/wardrobe/garments";
    private static final String WEAR_EVENTS = "/api/v1/wear-events";
    private static final JsonMapper JSON = JsonMapper.builder().build();

    @BeforeEach
    void resetCrossModuleState() {
        truncateSchema("wardrobe_intelligence", null);
        truncateSchema("outfit_advice_and_use", null);
        truncateSchema("wardrobe", "wardrobe_catalog_item");
        truncateSchema("personal_context", null);
    }

    @Test
    void requiresAuthentication() throws Exception {
        mockMvc.perform(get(INSIGHTS)).andExpect(status().isUnauthorized());
        mockMvc.perform(get(INSIGHTS + "/capsule")).andExpect(status().isUnauthorized());
        mockMvc.perform(get(INSIGHTS + "/most-paired")).andExpect(status().isUnauthorized());
        mockMvc.perform(get(INSIGHTS + "/wardrobe-dna")).andExpect(status().isUnauthorized());
        mockMvc.perform(get(INSIGHTS + "/gaps/gap-navy-blazer")).andExpect(status().isUnauthorized());
        mockMvc.perform(post(INSIGHTS + "/gaps/gap-navy-blazer/own")).andExpect(status().isUnauthorized());
        mockMvc.perform(post(INSIGHTS + "/wishlist/gap-navy-blazer")).andExpect(status().isUnauthorized());
    }

    @Test
    void emptyClosetReturnsZeroMetricsAndCuratedGaps() throws Exception {
        IssuedTokens alice = registerAndLogIn("insights-empty@example.com");

        getAuthed(INSIGHTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.coveragePct").value(0))
                .andExpect(jsonPath("$.essentialsOwned").value(0))
                .andExpect(jsonPath("$.essentialsTotal").value(15))
                .andExpect(jsonPath("$.outfitsReadyCount").value(0))
                .andExpect(jsonPath("$.piecesInCloset").value(0))
                .andExpect(jsonPath("$.wornPct").value(0))
                .andExpect(jsonPath("$.gapsCount").value(10))
                .andExpect(jsonPath("$.isComplete").value(false))
                .andExpect(jsonPath("$.wardrobeDna.neutralPct").value(0))
                .andExpect(jsonPath("$.wardrobeDna.archetypeTitle").value("Blank Canvas"))
                .andExpect(jsonPath("$.widgets.rotationBalance.mostRepeated").doesNotExist())
                .andExpect(jsonPath("$.widgets.rotationBalance.leastWorn").doesNotExist())
                .andExpect(jsonPath("$.gaps.length()").value(10));

        getAuthed(INSIGHTS + "/capsule", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.essentialsOwned").value(0))
                .andExpect(jsonPath("$.missingCount").value(15))
                .andExpect(jsonPath("$.unwornCount").value(0));

        getAuthed(INSIGHTS + "/wardrobe-dna", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.swatches").isEmpty());
    }

    @Test
    void populatedClosetComputesLiveInsightsGapDeltasWishlistOwnAndIsolatesAccounts() throws Exception {
        IssuedTokens alice = registerAndLogIn("insights-alice@example.com");
        IssuedTokens bob = registerAndLogIn("insights-bob@example.com");

        UUID top1 = addGarment(alice.accessToken(), "TOPS", "WHITE", List.of("COTTON"), List.of("MINIMALIST"), "45.00");
        UUID top2 = addGarment(alice.accessToken(), "TOPS", "NAVY", List.of("LINEN"), List.of("CLASSIC"), "60.00");
        UUID pants = addGarment(alice.accessToken(), "PANTS", "BLACK", List.of("WOOL"), List.of("BUSINESS_CASUAL"),
                "90.00");
        UUID shoes = addGarment(alice.accessToken(), "SHOES", "WHITE", List.of("LEATHER"), List.of("MINIMALIST"),
                "120.00");
        UUID outer = addGarment(alice.accessToken(), "OUTERWEAR", "BEIGE", List.of("WOOL"), List.of("CLASSIC"),
                "180.00");

        // Record wears: top1 (3x -> 2 rewears), pants (2x -> 1 rewear), shoes (2x -> 1 rewear)
        LocalDate today = clock.instant().atZone(ZoneOffset.UTC).toLocalDate();
        recordWear(alice.accessToken(), "Work Look 1", List.of(top1, pants, shoes), today.minusDays(2).toString());
        recordWear(alice.accessToken(), "Work Look 2", List.of(top1, shoes), today.minusDays(1).toString());
        recordWear(alice.accessToken(), "Casual Look 3", List.of(top1, pants), today.toString());

        String overviewBody = bodyOf(getAuthed(INSIGHTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.piecesInCloset").value(5))
                .andExpect(jsonPath("$.essentialsOwned").value(5))
                .andExpect(jsonPath("$.outfitsReadyCount").value(2))
                .andExpect(jsonPath("$.wornPct").value(60))
                .andExpect(jsonPath("$.gapsCount").value(10))
                .andExpect(jsonPath("$.wardrobeDna.neutralPct").value(100))
                .andExpect(jsonPath("$.widgets.rotationBalance.activePiecesCount").value(3))
                .andExpect(jsonPath("$.widgets.rotationBalance.mostRepeated.itemId").value(top1.toString()))
                .andExpect(jsonPath("$.widgets.rotationBalance.mostRepeated.wearCount").value(3))
                .andExpect(jsonPath("$.widgets.rewearSavings.rewearCount").value(4)));

        int totalUnlocked = JsonPath.read(overviewBody, "$.totalOutfitsUnlocked");
        assertThat(totalUnlocked).isGreaterThan(0);

        // Live gap delta for trousers (adds 2 tops * 1 shoe = 2 new valid base outfits)
        String trousersGap = bodyOf(getAuthed(INSIGHTS + "/gaps/gap-charcoal-trousers", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("gap-charcoal-trousers"))
                .andExpect(jsonPath("$.category").value("PANTS"))
                .andExpect(jsonPath("$.unlockedOutfitsCount").value(2))
                .andExpect(jsonPath("$.isWishlisted").value(false)));
        List<?> trouserLooks = JsonPath.read(trousersGap, "$.looks");
        assertThat(trouserLooks).isNotEmpty();

        // Category alias filters on most-paired
        getAuthed(INSIGHTS + "/most-paired?category=Outer", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalItemsCount").value(1))
                .andExpect(jsonPath("$.items[0].itemId").value(outer.toString()));

        getAuthed(INSIGHTS + "/most-paired?category=Bottoms", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalItemsCount").value(1))
                .andExpect(jsonPath("$.items[0].itemId").value(pants.toString()))
                .andExpect(jsonPath("$.items[0].category").value("PANTS"));

        getAuthed(INSIGHTS + "/most-paired?category=NOT_A_CATEGORY", alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("category"));

        // Wishlist toggle persists on -> off -> on
        postAuthed(INSIGHTS + "/wishlist/gap-navy-blazer", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(true));

        getAuthed(INSIGHTS + "/gaps/gap-navy-blazer", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(true));

        postAuthed(INSIGHTS + "/wishlist/gap-navy-blazer", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(false));

        postAuthed(INSIGHTS + "/wishlist/gap-navy-blazer", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(true));

        // Mark-as-owned decrements remainingGapsCount and is idempotent
        postAuthed(INSIGHTS + "/gaps/gap-navy-blazer/own", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ownedId").value("gap-navy-blazer"))
                .andExpect(jsonPath("$.remainingGapsCount").value(9));

        postAuthed(INSIGHTS + "/gaps/gap-navy-blazer/own", alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.remainingGapsCount").value(9));

        getAuthed(INSIGHTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.gapsCount").value(9));

        // Unknown gap ID returns 404 GAP_NOT_FOUND
        getAuthed(INSIGHTS + "/gaps/does-not-exist", alice.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("GAP_NOT_FOUND"));
        postAuthed(INSIGHTS + "/gaps/does-not-exist/own", alice.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("GAP_NOT_FOUND"));
        postAuthed(INSIGHTS + "/wishlist/does-not-exist", alice.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("GAP_NOT_FOUND"));

        // Cross-account isolation: Bob sees empty closet & untouched gap state
        getAuthed(INSIGHTS, bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.piecesInCloset").value(0))
                .andExpect(jsonPath("$.gapsCount").value(10));
        getAuthed(INSIGHTS + "/gaps/gap-navy-blazer", bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(false));
        assertThat(top2).isNotNull();
    }

    private UUID addGarment(String token, String category, String color, List<String> materials,
                            List<String> styles, String price) throws Exception {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("category", category);
        body.put("color", color);
        body.put("materials", materials);
        body.put("styles", styles);
        body.put("confirmed", true);
        body.put("price", Map.of("amount", price, "currency", "USD"));
        String response = mockMvc.perform(post(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .header("Idempotency-Key", UUID.randomUUID().toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(body)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        return UUID.fromString(JsonPath.read(response, "$.id"));
    }

    private void recordWear(String token, String title, List<UUID> garmentIds, String wornOn) throws Exception {
        Map<String, Object> body = Map.of(
                "outfitTitle", title,
                "garmentIds", garmentIds.stream().map(UUID::toString).toList(),
                "wornOn", wornOn);
        mockMvc.perform(post(WEAR_EVENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(body)))
                .andExpect(status().isCreated());
    }

    private ResultActions getAuthed(String path, String token) throws Exception {
        return mockMvc.perform(get(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + token));
    }

    private ResultActions postAuthed(String path, String token) throws Exception {
        return mockMvc.perform(post(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + token));
    }

    private String bodyOf(ResultActions actions) throws Exception {
        return actions.andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
    }

    private void truncateSchema(String schema, String excludeTable) {
        String sql = excludeTable == null
                ? "SELECT format('%I.%I', schemaname, tablename) FROM pg_tables WHERE schemaname = :schema"
                : "SELECT format('%I.%I', schemaname, tablename) FROM pg_tables WHERE schemaname = :schema AND tablename <> :exclude";
        var spec = jdbc.sql(sql).param("schema", schema);
        if (excludeTable != null) {
            spec = spec.param("exclude", excludeTable);
        }
        List<String> tables = spec.query(String.class).list();
        if (!tables.isEmpty()) {
            jdbc.sql("TRUNCATE TABLE " + String.join(", ", tables) + " CASCADE").update();
        }
    }
}
