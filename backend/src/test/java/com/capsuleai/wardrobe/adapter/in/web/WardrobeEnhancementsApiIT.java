package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.support.TestImages;
import com.capsuleai.wardrobe.support.WardrobeIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class WardrobeEnhancementsApiIT extends WardrobeIntegrationTestSupport {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    @Test
    void enrichesGarmentSummaryAndFiltersAndSortsWithExtendedPagination() throws Exception {
        IssuedTokens tokens = registerAndLogIn("enhancements@example.com");

        UUID first = addGarmentAndReturnId(tokens.accessToken(), garment("TOPS", "WHITE",
                "subtype", "T_SHIRTS",
                "materials", List.of("COTTON"),
                "pattern", "SOLID",
                "styles", List.of("MINIMALIST"),
                "fit", "REGULAR",
                "neckline", "ROUND",
                "sleeveLength", "SHORT_SLEEVE",
                "length", "HIP",
                "brand", "Zara"));
        clock.advance(Duration.ofSeconds(5));
        UUID second = addGarmentAndReturnId(tokens.accessToken(), garment("PANTS", "BLUE",
                "subtype", "JEANS",
                "materials", List.of("DENIM"),
                "pattern", "SOLID",
                "styles", List.of("CASUAL"),
                "length", "LONG",
                "silhouette", "WIDE_LEG",
                "brand", "COS"));
        clock.advance(Duration.ofSeconds(5));
        UUID third = addGarmentAndReturnId(tokens.accessToken(), garment("TOPS", "NAVY",
                "subtype", "SHIRTS",
                "materials", List.of("LINEN"),
                "pattern", "STRIPED",
                "styles", List.of("CLASSIC"),
                "fit", "LOOSE",
                "brand", "Acne"));

        // Verify enriched fields & absence of `image`
        mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments.length()").value(3))
                .andExpect(jsonPath("$.garments[0].hasPhoto").value(false))
                .andExpect(jsonPath("$.garments[0].displayName").value("Navy Shirts · Acne"))
                .andExpect(jsonPath("$.garments[0].materials[0]").value("LINEN"))
                .andExpect(jsonPath("$.garments[0].pattern").value("STRIPED"))
                .andExpect(jsonPath("$.garments[0].styles[0]").value("CLASSIC"))
                .andExpect(jsonPath("$.garments[0].fit").value("LOOSE"))
                .andExpect(jsonPath("$.garments[0].revision").value("1"))
                .andExpect(jsonPath("$.garments[0].image").doesNotExist());

        // Filter by material, pattern, fit, silhouette
        mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("material", "COTTON")
                        .queryParam("fit", "REGULAR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments.length()").value(1))
                .andExpect(jsonPath("$.garments[0].id").value(first.toString()));

        mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("silhouette", "WIDE_LEG"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments.length()").value(1))
                .andExpect(jsonPath("$.garments[0].id").value(second.toString()));

        // Sort OLDEST with pagination
        String page1 = mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("sort", "OLDEST")
                        .queryParam("limit", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments[0].id").value(first.toString()))
                .andExpect(jsonPath("$.garments[1].id").value(second.toString()))
                .andExpect(jsonPath("$.nextCursor").isString())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        String cursor = JsonPath.read(page1, "$.nextCursor");
        mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("sort", "OLDEST")
                        .queryParam("limit", "2")
                        .queryParam("cursor", cursor))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments.length()").value(1))
                .andExpect(jsonPath("$.garments[0].id").value(third.toString()));

        // Sort BRAND_ASC
        mockMvc.perform(get(GARMENTS)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("sort", "BRAND_ASC"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.garments[0].brand").value("Acne"))
                .andExpect(jsonPath("$.garments[1].brand").value("COS"))
                .andExpect(jsonPath("$.garments[2].brand").value("Zara"));
    }

    @Test
    void photoReplacementValidatesRequiredFieldsBeforeLookupAndReplacesExistingPhoto() throws Exception {
        IssuedTokens tokens = registerAndLogIn("replace-photo@example.com");

        // Missing fields -> 400 BEFORE 404 lookup
        mockMvc.perform(post(GARMENTS + "/" + UUID.randomUUID() + "/photo-replacement")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors.length()").value(3));

        UUID garmentId = addGarmentAndReturnId(tokens.accessToken(), minimumGarment("TOPS", "WHITE"));
        UUID firstPhotoId = stagePhotoAndReturnId(tokens.accessToken(), TestImages.jpeg(600, 600));
        UUID secondPhotoId = stagePhotoAndReturnId(tokens.accessToken(), TestImages.png(640, 640));

        // Attach first photo (revision 1 -> 2)
        mockMvc.perform(post(GARMENTS + "/" + garmentId + "/photo-attachment")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "expectedRevision", "1",
                                "photoUploadId", firstPhotoId.toString()))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("2"))
                .andExpect(jsonPath("$.photo.contentType").value("image/jpeg"))
                .andExpect(jsonPath("$.photo.width").value(600));

        // photo-attachment still refuses replacement with 409
        mockMvc.perform(post(GARMENTS + "/" + garmentId + "/photo-attachment")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "expectedRevision", "2",
                                "photoUploadId", secondPhotoId.toString()))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("GARMENT_ALREADY_HAS_PHOTO"));

        // photo-replacement replaces photo (revision 2 -> 3) and marks old upload DISCARDED
        mockMvc.perform(post(GARMENTS + "/" + garmentId + "/photo-replacement")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "expectedRevision", "2",
                                "photoUploadId", secondPhotoId.toString()))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("3"))
                .andExpect(jsonPath("$.photo.contentType").value("image/jpeg"))
                .andExpect(jsonPath("$.photo.width").value(640));

        assertThat(photoUploadStatus(firstPhotoId)).isEqualTo("DISCARDED");
        assertThat(photoUploadStatus(secondPhotoId)).isEqualTo("ATTACHED");

        // Idempotent replay with the same photo returns 200 without bumping revision
        mockMvc.perform(post(GARMENTS + "/" + garmentId + "/photo-replacement")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.writeValueAsString(Map.of(
                                "confirmed", true,
                                "expectedRevision", "2",
                                "photoUploadId", secondPhotoId.toString()))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("3"))
                .andExpect(jsonPath("$.photo.contentType").value("image/jpeg"))
                .andExpect(jsonPath("$.photo.width").value(640));
    }
}
