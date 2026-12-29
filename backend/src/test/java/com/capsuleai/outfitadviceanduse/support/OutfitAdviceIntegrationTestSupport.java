package com.capsuleai.outfitadviceanduse.support;

import com.capsuleai.identity.support.IdentityIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;
import tools.jackson.databind.json.JsonMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Base support for Outfit Advice and Use integration tests on real PostgreSQL + MockMvc. */
public abstract class OutfitAdviceIntegrationTestSupport extends IdentityIntegrationTestSupport {

    protected static final String HOME = "/api/v1/home";
    protected static final String OUTFITS = "/api/v1/outfits";
    protected static final String WEAR_EVENTS = "/api/v1/wear-events";
    protected static final String PROFILE = "/api/v1/profile";
    protected static final String CHAT = "/api/v1/chat";

    private static final String GARMENTS = "/api/v1/wardrobe/garments";
    private static final JsonMapper JSON = JsonMapper.builder().build();

    public record CreatedGarment(UUID id, String revision) {
    }

    @BeforeEach
    protected void resetOutfitAdviceAndWardrobeState() {
        truncateSchema("outfit_advice_and_use", null);
        truncateSchema("wardrobe", "wardrobe_catalog_item");
        truncateSchema("personal_context", null);
    }

    private void truncateSchema(String schema, String excludeTable) {
        String sql = excludeTable == null
                ? "SELECT format('%I.%I', schemaname, tablename) FROM pg_tables WHERE schemaname = :schema"
                : "SELECT format('%I.%I', schemaname, tablename) FROM pg_tables WHERE schemaname = :schema AND tablename <> :exclude";
        var spec = jdbc.sql(sql).param("schema", schema);
        if (excludeTable != null) {
            spec = spec.param("exclude", excludeTable);
        }
        java.util.List<String> tables = spec.query(String.class).list();
        if (!tables.isEmpty()) {
            jdbc.sql("TRUNCATE TABLE " + String.join(", ", tables) + " CASCADE").update();
        }
    }

    protected CreatedGarment addGarment(String accessToken, String category, String color, String brand,
                                        String... styles) throws Exception {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("category", category);
        body.put("color", color);
        body.put("confirmed", true);
        if (brand != null) {
            body.put("brand", brand);
        }
        if (styles.length > 0) {
            body.put("styles", java.util.List.of(styles));
        }
        String response = mockMvc.perform(post(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                        .header("Idempotency-Key", UUID.randomUUID().toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(body)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(StandardCharsets.UTF_8);
        return new CreatedGarment(
                UUID.fromString(JsonPath.read(response, "$.id")),
                JsonPath.read(response, "$.revision"));
    }

    protected void removeGarment(String accessToken, CreatedGarment garment) throws Exception {
        mockMvc.perform(post(GARMENTS + "/" + garment.id() + "/removal")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "expectedRevision", garment.revision(),
                                "confirmed", true))))
                .andExpect(status().isOk());
    }

    protected ResultActions getAuthed(String path, String accessToken) throws Exception {
        return mockMvc.perform(get(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    protected ResultActions postAuthed(String path, Map<String, ?> body, String accessToken) throws Exception {
        return mockMvc.perform(post(path)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    protected ResultActions patchAuthed(String path, Map<String, ?> body, String accessToken) throws Exception {
        return mockMvc.perform(patch(path)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    protected ResultActions deleteAuthed(String path, String accessToken) throws Exception {
        return mockMvc.perform(delete(path).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    protected String bodyOf(ResultActions actions) throws Exception {
        return actions.andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
    }

    protected static Map<String, Object> json(Object... kv) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) {
            map.put((String) kv[i], kv[i + 1]);
        }
        return map;
    }
}
