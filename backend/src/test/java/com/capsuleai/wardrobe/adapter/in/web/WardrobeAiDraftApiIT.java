package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.support.TestImages;
import com.capsuleai.wardrobe.support.WardrobeIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class WardrobeAiDraftApiIT extends WardrobeIntegrationTestSupport {

    private static final String AI_DRAFTS = "/api/v1/wardrobe/ai-drafts";
    private static final JsonMapper JSON = JsonMapper.builder().build();

    @Test
    void validatesRequiredPhotoUploadIdBeforeAnyLookup() throws Exception {
        IssuedTokens tokens = registerAndLogIn("draft-val@example.com");

        mockMvc.perform(post(AI_DRAFTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("photoUploadId"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("REQUIRED"));
    }

    @Test
    void createsDraftFromStagedPhotoWithoutCreatingGarmentAndSupportsLatestAndById() throws Exception {
        IssuedTokens alice = registerAndLogIn("draft-alice@example.com");
        IssuedTokens bob = registerAndLogIn("draft-bob@example.com");

        // No draft yet
        mockMvc.perform(get(AI_DRAFTS + "/latest")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + alice.accessToken()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("AI_DRAFT_NOT_FOUND"));

        UUID photoId = stagePhotoAndReturnId(alice.accessToken(), solidJpeg(600, 600, new Color(25, 40, 85)));

        String created = mockMvc.perform(post(AI_DRAFTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + alice.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of("photoUploadId", photoId.toString()))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.photoUploadId").value(photoId.toString()))
                .andExpect(jsonPath("$.proposedCategory").value("TOPS"))
                .andExpect(jsonPath("$.proposedColor").value("NAVY"))
                .andExpect(jsonPath("$.proposedPattern").value("SOLID"))
                .andExpect(jsonPath("$.status").value("READY"))
                .andExpect(jsonPath("$.selected").value(true))
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        String draftId = JsonPath.read(created, "$.id");
        assertThat(countGarmentsOf(alice.accountId())).isZero();

        mockMvc.perform(get(AI_DRAFTS + "/latest")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + alice.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(draftId));

        mockMvc.perform(get(AI_DRAFTS + "/" + draftId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + alice.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(draftId));

        // Isolation: Bob cannot view Alice's draft or analyze Alice's photo
        mockMvc.perform(get(AI_DRAFTS + "/" + draftId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + bob.accessToken()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("AI_DRAFT_NOT_FOUND"));

        mockMvc.perform(post(AI_DRAFTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + bob.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of("photoUploadId", photoId.toString()))))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("PHOTO_UPLOAD_NOT_FOUND"));
    }

    @Test
    void aspectRatioDeterminesCategoryWithValidApplicability() throws Exception {
        IssuedTokens tokens = registerAndLogIn("draft-pants@example.com");
        UUID pantsPhoto = stagePhotoAndReturnId(tokens.accessToken(), solidJpeg(520, 780, new Color(130, 82, 48)));

        mockMvc.perform(post(AI_DRAFTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of("photoUploadId", pantsPhoto.toString()))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.proposedCategory").value("PANTS"))
                .andExpect(jsonPath("$.proposedColor").value("BROWN"))
                .andExpect(jsonPath("$.proposedLength").value("LONG"))
                .andExpect(jsonPath("$.proposedSilhouette").value("TAPERED"))
                .andExpect(jsonPath("$.proposedFit").isEmpty())
                .andExpect(jsonPath("$.proposedNeckline").isEmpty())
                .andExpect(jsonPath("$.proposedSleeveLength").isEmpty());
    }

    @Test
    void multiColorPatternedPhotoProducesFlaggedOrDetectedDraft() throws Exception {
        IssuedTokens tokens = registerAndLogIn("draft-quad@example.com");
        UUID quadPhoto = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(600, 600));

        mockMvc.perform(post(AI_DRAFTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of("photoUploadId", quadPhoto.toString()))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isString())
                .andExpect(jsonPath("$.matchConfidence").isNumber());
    }

    private static byte[] solidJpeg(int width, int height, Color color) throws Exception {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        try {
            graphics.setColor(color);
            graphics.fillRect(0, 0, width, height);
        } finally {
            graphics.dispose();
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "jpeg", out);
        return out.toByteArray();
    }
}
