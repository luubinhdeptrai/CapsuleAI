package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.support.TestImages;
import com.capsuleai.wardrobe.support.WardrobeIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class BulkImportAiReviewApiIT extends WardrobeIntegrationTestSupport {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    @Test
    void queueReviewAnalyzeUpdateAndBatchAcceptanceWorkEndToEnd() throws Exception {
        IssuedTokens tokens = registerAndLogIn("bulk-ai@example.com");

        String started = startBulkImport(tokens.accessToken(), UUID.randomUUID().toString(), Map.of("itemCount", 2))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        String batchId = JsonPath.read(started, "$.id");
        String item1Id = JsonPath.read(started, "$.items[0].id");
        String item1Rev = JsonPath.read(started, "$.items[0].revision");
        String item2Id = JsonPath.read(started, "$.items[1].id");
        String item2Rev = JsonPath.read(started, "$.items[1].revision");

        UUID photo1 = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(600, 600));
        UUID photo2 = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(520, 780));

        String afterLink1 = postBulkImportCommand(tokens.accessToken(),
                BULK_IMPORTS + "/" + batchId + "/items/" + item1Id + "/photo",
                Map.of("expectedRevision", item1Rev, "photoUploadId", photo1.toString()))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        String rev1AfterPhoto = JsonPath.read(afterLink1, "$.items[0].revision");

        String afterLink2 = postBulkImportCommand(tokens.accessToken(),
                BULK_IMPORTS + "/" + batchId + "/items/" + item2Id + "/photo",
                Map.of("expectedRevision", item2Rev, "photoUploadId", photo2.toString()))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        String rev2AfterPhoto = JsonPath.read(afterLink2, "$.items[1].revision");

        // Queue before analysis
        mockMvc.perform(get(BULK_IMPORTS + "/" + batchId + "/queue")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(2))
                .andExpect(jsonPath("$.queuedCount").value(2))
                .andExpect(jsonPath("$.taggedCount").value(0));

        // Review auto-analyzes both REVIEWABLE READY photos
        mockMvc.perform(get(BULK_IMPORTS + "/" + batchId + "/review")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.items[0].draft.id").isString())
                .andExpect(jsonPath("$.items[1].draft.id").isString());

        // Queue after analysis shows both tagged
        mockMvc.perform(get(BULK_IMPORTS + "/" + batchId + "/queue")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taggedCount").value(2))
                .andExpect(jsonPath("$.queuedCount").value(0))
                .andExpect(jsonPath("$.estimatedSecondsLeft").value(0));

        // Re-analyze one item explicitly
        mockMvc.perform(post(BULK_IMPORTS + "/" + batchId + "/items/" + item1Id + "/analyze")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itemId").value(item1Id))
                .andExpect(jsonPath("$.draft.id").isString());

        // Update review draft before acceptance
        mockMvc.perform(patch(BULK_IMPORTS + "/" + batchId + "/items/" + item1Id + "/review")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "selected", true,
                                "category", "TOPS",
                                "color", "WHITE",
                                "materials", List.of("COTTON")))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.selected").value(true))
                .andExpect(jsonPath("$.draft.proposedColor").value("WHITE"))
                .andExpect(jsonPath("$.draft.proposedMaterials[0]").value("COTTON"));

        // Batch acceptance validation before 404 lookup
        mockMvc.perform(post(BULK_IMPORTS + "/" + UUID.randomUUID() + "/acceptance")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors.length()").value(2));

        // Batch accept both atomically
        mockMvc.perform(post(BULK_IMPORTS + "/" + batchId + "/acceptance")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "items", List.of(
                                        Map.of("itemId", item1Id, "expectedRevision", rev1AfterPhoto,
                                                "category", "TOPS", "color", "WHITE"),
                                        Map.of("itemId", item2Id, "expectedRevision", rev2AfterPhoto,
                                                "category", "PANTS", "color", "NAVY"))))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.batch.acceptedCount").value(2))
                .andExpect(jsonPath("$.acceptedGarments.length()").value(2));

        assertThat(countGarmentsOf(tokens.accountId())).isEqualTo(2);
    }

    @Test
    void batchAcceptanceRollsBackAllItemsIfOneHasStaleRevision() throws Exception {
        IssuedTokens tokens = registerAndLogIn("bulk-rollback@example.com");

        String started = startBulkImport(tokens.accessToken(), UUID.randomUUID().toString(), Map.of("itemCount", 2))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        String batchId = JsonPath.read(started, "$.id");
        String item1Id = JsonPath.read(started, "$.items[0].id");
        String item1Rev = JsonPath.read(started, "$.items[0].revision");
        String item2Id = JsonPath.read(started, "$.items[1].id");
        String item2Rev = JsonPath.read(started, "$.items[1].revision");

        UUID photo1 = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(600, 600));
        UUID photo2 = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(600, 600));

        String afterLink1 = postBulkImportCommand(tokens.accessToken(),
                BULK_IMPORTS + "/" + batchId + "/items/" + item1Id + "/photo",
                Map.of("expectedRevision", item1Rev, "photoUploadId", photo1.toString()))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        String rev1AfterPhoto = JsonPath.read(afterLink1, "$.items[0].revision");

        postBulkImportCommand(tokens.accessToken(),
                BULK_IMPORTS + "/" + batchId + "/items/" + item2Id + "/photo",
                Map.of("expectedRevision", item2Rev, "photoUploadId", photo2.toString()))
                .andExpect(status().isOk());

        mockMvc.perform(post(BULK_IMPORTS + "/" + batchId + "/acceptance")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "items", List.of(
                                        Map.of("itemId", item1Id, "expectedRevision", rev1AfterPhoto,
                                                "category", "TOPS", "color", "WHITE"),
                                        Map.of("itemId", item2Id, "expectedRevision", "999",
                                                "category", "PANTS", "color", "NAVY"))))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("REVISION_CONFLICT"));

        assertThat(countGarmentsOf(tokens.accountId())).isZero();
    }
}
