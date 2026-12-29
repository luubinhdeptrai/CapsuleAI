package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.identity.support.IdentityIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.ResultActions;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * End-to-end connected user journey exercising Identity, Personal Context, Wardrobe,
 * Outfit Advice & Use, Stylist Chat, and Wardrobe Intelligence against Testcontainers PostgreSQL (V1–V19).
 */
class ConnectedJourneyE2EIT extends IdentityIntegrationTestSupport {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    @BeforeEach
    void resetAllUserSchemas() {
        truncateSchema("wardrobe_intelligence", null);
        truncateSchema("outfit_advice_and_use", null);
        truncateSchema("wardrobe", "wardrobe_catalog_item");
        truncateSchema("personal_context", null);
    }

    @Test
    void fullConnectedUserJourneyAcrossAllModules() throws Exception {
        // 1. Register -> Login -> GET /api/v1/auth/me
        IssuedTokens alice = registerAndLogIn("e2e-journey@example.com");
        String token = alice.accessToken();
        getAuthed("/api/v1/auth/me", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("e2e-journey@example.com"))
                .andExpect(jsonPath("$.handle").isNotEmpty());

        // 2. Personal Context preferences, app-preferences, and location search
        getAuthed("/api/v1/personal-context/preferences", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").doesNotExist());

        Map<String, Object> prefsPatch = new LinkedHashMap<>();
        prefsPatch.put("expectedRevision", null);
        prefsPatch.put("styles", List.of("MINIMAL", "SMART_CASUAL"));
        prefsPatch.put("commonNeeds", Map.of("WORK_PROFESSIONAL", 3));
        patchAuthed("/api/v1/personal-context/preferences", prefsPatch, token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("1"));

        getAuthed("/api/v1/personal-context/app-preferences", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.temperatureUnit").value("CELSIUS"));

        Map<String, Object> appPrefsPatch = new LinkedHashMap<>();
        appPrefsPatch.put("expectedRevision", null);
        appPrefsPatch.put("temperatureUnit", "FAHRENHEIT");
        appPrefsPatch.put("weatherAwareSuggestions", true);
        appPrefsPatch.put("morningReminder", true);
        appPrefsPatch.put("morningReminderTime", "07:30");
        appPrefsPatch.put("clothingSize", "M");
        appPrefsPatch.put("fitPreference", "REGULAR");
        patchAuthed("/api/v1/personal-context/app-preferences", appPrefsPatch, token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.temperatureUnit").value("FAHRENHEIT"))
                .andExpect(jsonPath("$.revision").value("1"));

        mockMvc.perform(get("/api/v1/personal-context/locations/search")
                        .param("q", "Ho Chi Minh")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results[0].city").isNotEmpty());

        // 3. Wardrobe catalog browse & detail
        String catalogBody = bodyOf(getAuthed("/api/v1/wardrobe/catalog?category=TOPS", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isNotEmpty()));
        String catalogId = JsonPath.read(catalogBody, "$.items[0].id");
        getAuthed("/api/v1/wardrobe/catalog/" + catalogId, token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(catalogId));

        // 4. Upload photo -> AI draft -> latest
        UUID stagedPhoto1 = uploadPhoto(token, solidJpeg(600, 600, new Color(245, 245, 245)));
        postAuthed("/api/v1/wardrobe/ai-drafts", Map.of("photoUploadId", stagedPhoto1.toString()), token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("READY"));
        getAuthed("/api/v1/wardrobe/ai-drafts/latest", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.photoUploadId").value(stagedPhoto1.toString()));

        // 5. Create garments -> enriched list (BRAND_ASC) -> photo replacement
        CreatedGarment top = addGarment(token, "TOPS", "WHITE", "COS", List.of("COTTON"), List.of("MINIMALIST"),
                stagedPhoto1);
        addGarment(token, "PANTS", "BLACK", "Arket", List.of("WOOL"), List.of("BUSINESS_CASUAL"), null);
        addGarment(token, "SHOES", "WHITE", "Veja", List.of("LEATHER"), List.of("MINIMALIST"), null);
        addGarment(token, "OUTERWEAR", "BEIGE", "Zara", List.of("COTTON"), List.of("CLASSIC"), null);

        getAuthed("/api/v1/wardrobe/garments?sort=BRAND_ASC", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments.length()").value(4))
                .andExpect(jsonPath("$.garments[0].brand").value("Arket"))
                .andExpect(jsonPath("$.garments[0].displayName").isNotEmpty())
                .andExpect(jsonPath("$.garments[0].revision").isNotEmpty())
                .andExpect(jsonPath("$.garments[?(@.id == '" + top.id() + "')].hasPhoto").value(true));

        UUID replacementPhoto = uploadPhoto(token, solidJpeg(600, 600, new Color(25, 45, 90)));
        postAuthed("/api/v1/wardrobe/garments/" + top.id() + "/photo-replacement",
                Map.of("photoUploadId", replacementPhoto.toString(),
                        "expectedRevision", top.revision(),
                        "confirmed", true),
                token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(top.id().toString()));

        // 6. Bulk import start -> link photo -> queue -> review -> patch review -> accept batch
        String batchBody = bodyOf(postIdempotent("/api/v1/wardrobe/bulk-imports", Map.of("itemCount", 1), token)
                .andExpect(status().isCreated()));
        String batchId = JsonPath.read(batchBody, "$.id");
        String itemId = JsonPath.read(batchBody, "$.items[0].id");
        String itemRev = JsonPath.read(batchBody, "$.items[0].revision");

        UUID bulkPhoto = uploadPhoto(token, solidJpeg(520, 780, new Color(110, 80, 60)));
        String linkedBody = bodyOf(postAuthed(
                "/api/v1/wardrobe/bulk-imports/" + batchId + "/items/" + itemId + "/photo",
                Map.of("expectedRevision", itemRev, "photoUploadId", bulkPhoto.toString()),
                token)
                .andExpect(status().isOk()));
        String linkedRev = JsonPath.read(linkedBody, "$.items[0].revision");

        getAuthed("/api/v1/wardrobe/bulk-imports/" + batchId + "/queue", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(1));

        getAuthed("/api/v1/wardrobe/bulk-imports/" + batchId + "/review", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].draft.id").isString());

        patchAuthed("/api/v1/wardrobe/bulk-imports/" + batchId + "/items/" + itemId + "/review",
                Map.of("selected", true, "category", "PANTS", "color", "DARK_GRAY"),
                token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.draft.proposedColor").value("DARK_GRAY"));

        postAuthed("/api/v1/wardrobe/bulk-imports/" + batchId + "/acceptance",
                Map.of("confirmed", true,
                        "items", List.of(Map.of(
                                "itemId", itemId,
                                "expectedRevision", linkedRev,
                                "category", "PANTS",
                                "color", "DARK_GRAY"))),
                token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.acceptedGarments.length()").value(1));

        // 7. Home -> outfit detail -> shuffle -> feedback -> save -> try-on -> custom outfit (wearToday) -> by-garment
        String homeBody = bodyOf(getAuthed("/api/v1/home", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isClosetEmpty").value(false))
                .andExpect(jsonPath("$.suggestedOutfits").isNotEmpty()));
        String outfitId = JsonPath.read(homeBody, "$.suggestedOutfits[0].id");

        getAuthed("/api/v1/outfits/" + outfitId, token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(outfitId));

        postAuthed("/api/v1/outfits/" + outfitId + "/shuffle", Map.of("slot", "BOTTOM"), token)
                .andExpect(status().isOk());

        postAuthed("/api/v1/outfits/" + outfitId + "/feedback", Map.of("sentiment", "LIKE"), token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sentiment").value("LIKE"));

        postAuthed("/api/v1/outfits/" + outfitId + "/save", Map.of(), token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfitId").value(outfitId));

        postAuthed("/api/v1/outfits/" + outfitId + "/try-on", Map.of(), token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("READY"));

        String customBody = bodyOf(postAuthed("/api/v1/outfits",
                Map.of("title", "Studio Monday",
                        "contextLabel", "Work",
                        "garmentIds", List.of(top.id().toString()),
                        "wearToday", true),
                token)
                .andExpect(status().isCreated()));
        assertThat((String) JsonPath.read(customBody, "$.title")).isEqualTo("Studio Monday");

        getAuthed("/api/v1/outfits/by-garment/" + top.id(), token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfits").isNotEmpty());

        // 8. Wear events -> profile summary -> wear-today
        getAuthed("/api/v1/wear-events", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalOutfitsWorn").value(1))
                .andExpect(jsonPath("$.dayStreak").value(1));

        String profileBody = bodyOf(getAuthed("/api/v1/profile", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itemsCount").value(5)));
        int outfitsWorn = JsonPath.read(profileBody, "$.outfitsWornCount");
        int dayStreak = JsonPath.read(profileBody, "$.dayStreak");
        assertThat(outfitsWorn).isGreaterThanOrEqualTo(1);
        assertThat(dayStreak).isGreaterThanOrEqualTo(1);

        postAuthed("/api/v1/profile/wear-today",
                Map.of("outfitTitle", "Evening Walk", "garmentIds", List.of(top.id().toString())),
                token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.outfitTitle").value("Evening Walk"));

        // 9. Stylist chat session -> send message -> reset
        getAuthed("/api/v1/chat", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.greeting").isNotEmpty());

        postAuthed("/api/v1/chat/messages", Map.of("text", "What should I wear to work today?"), token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.assistantMessage.text").isNotEmpty());

        postAuthed("/api/v1/chat/reset", Map.of(), token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.messages").isEmpty());

        // 10. Wardrobe intelligence endpoints end-to-end
        getAuthed("/api/v1/insights", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.piecesInCloset").value(5))
                .andExpect(jsonPath("$.gapsCount").value(10))
                .andExpect(jsonPath("$.outfitsReadyCount").value(2));

        getAuthed("/api/v1/insights/capsule", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.essentialsOwned").value(5));

        getAuthed("/api/v1/insights/most-paired?category=Tops", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalItemsCount").value(1))
                .andExpect(jsonPath("$.items[0].itemId").value(top.id().toString()));

        getAuthed("/api/v1/insights/wardrobe-dna", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.neutralPct").value(100))
                .andExpect(jsonPath("$.swatches").isNotEmpty());

        getAuthed("/api/v1/insights/gaps/gap-navy-blazer", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("gap-navy-blazer"))
                .andExpect(jsonPath("$.isWishlisted").value(false));

        postAuthed("/api/v1/insights/wishlist/gap-navy-blazer", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isWishlisted").value(true));

        postAuthed("/api/v1/insights/gaps/gap-navy-blazer/own", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ownedId").value("gap-navy-blazer"))
                .andExpect(jsonPath("$.remainingGapsCount").value(9));
    }

    private record CreatedGarment(UUID id, String revision) {
    }

    private CreatedGarment addGarment(String token, String category, String color, String brand,
                                      List<String> materials, List<String> styles, UUID photoId) throws Exception {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("category", category);
        body.put("color", color);
        body.put("brand", brand);
        body.put("materials", materials);
        body.put("styles", styles);
        body.put("confirmed", true);
        if (photoId != null) {
            body.put("photoUploadId", photoId.toString());
        }
        String response = postIdempotent("/api/v1/wardrobe/garments", body, token)
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        return new CreatedGarment(
                UUID.fromString(JsonPath.read(response, "$.id")),
                JsonPath.read(response, "$.revision"));
    }

    private UUID uploadPhoto(String token, byte[] bytes) throws Exception {
        String response = mockMvc.perform(multipart("/api/v1/wardrobe/photo-uploads")
                        .file(new MockMultipartFile("photo", "garment.jpg", "image/jpeg", bytes))
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .header("Idempotency-Key", UUID.randomUUID().toString()))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        return UUID.fromString(JsonPath.read(response, "$.id"));
    }

    private ResultActions getAuthed(String path, String token) throws Exception {
        return mockMvc.perform(get(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + token));
    }

    private ResultActions postAuthed(String path, Map<String, ?> body, String token) throws Exception {
        return mockMvc.perform(post(path)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    private ResultActions postAuthed(String path, String token) throws Exception {
        return mockMvc.perform(post(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + token));
    }

    private ResultActions postIdempotent(String path, Map<String, ?> body, String token) throws Exception {
        return mockMvc.perform(post(path)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .header("Idempotency-Key", UUID.randomUUID().toString())
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    private ResultActions patchAuthed(String path, Map<String, ?> body, String token) throws Exception {
        return mockMvc.perform(patch(path)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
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

    private static byte[] solidJpeg(int width, int height, Color color) throws Exception {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(color);
        g.fillRect(0, 0, width, height);
        g.dispose();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(img, "jpg", out);
        return out.toByteArray();
    }
}
