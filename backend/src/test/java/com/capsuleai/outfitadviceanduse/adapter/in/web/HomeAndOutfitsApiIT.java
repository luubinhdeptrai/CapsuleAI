package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.support.OutfitAdviceIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class HomeAndOutfitsApiIT extends OutfitAdviceIntegrationTestSupport {

    @Test
    void emptyClosetReturnsEmptySuggestionsAndFlag() throws Exception {
        IssuedTokens alice = registerAndLogIn("home-empty@example.com");

        getAuthed(HOME, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isClosetEmpty").value(true))
                .andExpect(jsonPath("$.suggestedOutfits").isEmpty())
                .andExpect(jsonPath("$.moreOutfits").isEmpty())
                .andExpect(jsonPath("$.weather.weatherStatus").value("NO_SELECTION"))
                .andExpect(jsonPath("$.weather.greetingName").isNotEmpty());

        getAuthed(OUTFITS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfits").isEmpty());
    }

    @Test
    void fullLifecycleWithDeterministicIdsShuffleFeedbackSaveAndTryOn() throws Exception {
        IssuedTokens alice = registerAndLogIn("outfits-alice@example.com");
        CreatedGarment top1 = addGarment(alice.accessToken(), "TOPS", "WHITE", "Uniqlo", "MINIMALIST");
        CreatedGarment top2 = addGarment(alice.accessToken(), "TOPS", "BLACK", "COS", "MINIMALIST");
        CreatedGarment pants = addGarment(alice.accessToken(), "PANTS", "BEIGE", "Zara", "BUSINESS_CASUAL");
        CreatedGarment shoes = addGarment(alice.accessToken(), "SHOES", "BROWN", "Bass", "CLASSIC");

        String homeBody = bodyOf(getAuthed(HOME, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isClosetEmpty").value(false))
                .andExpect(jsonPath("$.suggestedOutfits.length()").value(2)));

        String generatedId = JsonPath.read(homeBody, "$.suggestedOutfits[0].id");

        // Deterministic ID across /home and /outfits/{id}
        String detailBody = bodyOf(getAuthed(OUTFITS + "/" + generatedId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(generatedId))
                .andExpect(jsonPath("$.origin").value("GENERATED_SNAPSHOT"))
                .andExpect(jsonPath("$.isSaved").value(false)));

        List<String> originalPieces = JsonPath.read(detailBody, "$.pieces[*].itemId");
        assertThat(originalPieces).contains(pants.id().toString(), shoes.id().toString());

        // Shuffle TOP slot swaps to the other top
        String shuffledBody = bodyOf(postAuthed(OUTFITS + "/" + generatedId + "/shuffle",
                Map.of("role", "TOP"), alice.accessToken())
                .andExpect(status().isOk()));
        List<String> shuffledPieces = JsonPath.read(shuffledBody, "$.pieces[*].itemId");
        assertThat(shuffledPieces).contains(pants.id().toString(), shoes.id().toString());
        assertThat(shuffledPieces).isNotEqualTo(originalPieces);

        // Feedback like -> dislike -> clear
        postAuthed(OUTFITS + "/" + generatedId + "/feedback", Map.of("sentiment", "LIKE"), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfitId").value(generatedId))
                .andExpect(jsonPath("$.sentiment").value("LIKE"));

        getAuthed(OUTFITS + "/" + generatedId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userFeedback").value("LIKE"))
                .andExpect(jsonPath("$.likeCount").value(1));

        postAuthed(OUTFITS + "/" + generatedId + "/feedback", Map.of("sentiment", "DISLIKE"), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sentiment").value("DISLIKE"));

        deleteAuthed(OUTFITS + "/" + generatedId + "/feedback", alice.accessToken())
                .andExpect(status().isNoContent());

        getAuthed(OUTFITS + "/" + generatedId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userFeedback").doesNotExist());

        // Save -> verify isSaved -> unsave
        postAuthed(OUTFITS + "/" + generatedId + "/save", Map.of(), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfitId").value(generatedId));

        getAuthed(OUTFITS + "/" + generatedId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSaved").value(true));

        deleteAuthed(OUTFITS + "/" + generatedId + "/save", alice.accessToken())
                .andExpect(status().isNoContent());

        getAuthed(OUTFITS + "/" + generatedId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isSaved").value(false));

        // Try-on preview with default preset
        postAuthed(OUTFITS + "/" + generatedId + "/try-on", Map.of(), alice.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.outfitId").value(generatedId))
                .andExpect(jsonPath("$.modelPreset").value("GENERIC_NEUTRAL"))
                .andExpect(jsonPath("$.status").value("READY"));

        // By garment returns outfits containing top1 and top2
        getAuthed(OUTFITS + "/by-garment/" + top1.id(), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfits.length()").value(1));
        getAuthed(OUTFITS + "/by-garment/" + top2.id(), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfits.length()").value(1));
    }

    @Test
    void createsUserOutfitWithWearTodayValidatesBefore404AndIsolatesAccounts() throws Exception {
        IssuedTokens alice = registerAndLogIn("outfits-owner@example.com");
        IssuedTokens bob = registerAndLogIn("outfits-other@example.com");
        CreatedGarment aliceTop = addGarment(alice.accessToken(), "TOPS", "WHITE", "COS");
        CreatedGarment alicePants = addGarment(alice.accessToken(), "PANTS", "BLACK", "Zara");

        // Auth required
        mockMvc.perform(get(HOME)).andExpect(status().isUnauthorized());
        mockMvc.perform(get(OUTFITS)).andExpect(status().isUnauthorized());

        // Validation returns 400 BEFORE any 404/DB lookup
        postAuthed(OUTFITS, json("title", " ", "contextLabel", "", "garmentIds", List.of()), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'title')].code").value("REQUIRED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'contextLabel')].code").value("REQUIRED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'garmentIds')].code").value("REQUIRED"));

        postAuthed(OUTFITS + "/" + UUID.randomUUID() + "/feedback", Map.of(), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("sentiment"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("REQUIRED"));

        postAuthed(OUTFITS + "/" + UUID.randomUUID() + "/shuffle", Map.of(), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("role"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("REQUIRED"));

        // Alice creates outfit with wearToday = true
        String createdBody = bodyOf(postAuthed(OUTFITS, json(
                "title", "Client Lunch",
                "contextLabel", "Work",
                "garmentIds", List.of(aliceTop.id().toString(), alicePants.id().toString()),
                "wearToday", true), alice.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Client Lunch"))
                .andExpect(jsonPath("$.origin").value("USER_CREATED")));
        String outfitId = JsonPath.read(createdBody, "$.id");

        // Wear event was also created in the same transaction
        getAuthed(WEAR_EVENTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalOutfitsWorn").value(1));

        // Bob cannot read, delete, or create with Alice's garments/outfit
        getAuthed(OUTFITS + "/" + outfitId, bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("OUTFIT_NOT_FOUND"));
        deleteAuthed(OUTFITS + "/" + outfitId, bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("OUTFIT_NOT_FOUND"));
        postAuthed(OUTFITS, json(
                "title", "Stolen Look",
                "contextLabel", "Casual",
                "garmentIds", List.of(aliceTop.id().toString())), bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("GARMENT_NOT_FOUND"));

        // Alice deletes her user-created outfit
        deleteAuthed(OUTFITS + "/" + outfitId, alice.accessToken()).andExpect(status().isNoContent());
        getAuthed(OUTFITS + "/" + outfitId, alice.accessToken()).andExpect(status().isNotFound());

        // Malformed JSON -> 400
        mockMvc.perform(post(OUTFITS)
                        .header("Authorization", "Bearer " + alice.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("MALFORMED_REQUEST"));
    }
}
