package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.support.OutfitAdviceIntegrationTestSupport;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class StylistChatApiIT extends OutfitAdviceIntegrationTestSupport {

    @Test
    void supportsSessionMessagesResetValidationAuthAndIsolation() throws Exception {
        IssuedTokens alice = registerAndLogIn("chat-alice@example.com");
        IssuedTokens bob = registerAndLogIn("chat-bob@example.com");

        mockMvc.perform(get(CHAT)).andExpect(status().isUnauthorized());

        // Empty closet greeting
        getAuthed(CHAT, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.greeting").isNotEmpty())
                .andExpect(jsonPath("$.suggestions").isNotEmpty())
                .andExpect(jsonPath("$.messages").isEmpty());

        // Validation error for blank text
        postAuthed(CHAT + "/messages", Map.of("text", "   "), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("text"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("REQUIRED"));

        // Add garments so stylist recommends an outfit
        addGarment(alice.accessToken(), "TOPS", "WHITE", "Uniqlo", "BUSINESS_CASUAL");
        addGarment(alice.accessToken(), "PANTS", "NAVY", "COS", "BUSINESS_CASUAL");
        addGarment(alice.accessToken(), "SHOES", "BLACK", "Bass", "CLASSIC");

        postAuthed(CHAT + "/messages", Map.of("text", "Smart casual outfit for work"), alice.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userMessage.role").value("USER"))
                .andExpect(jsonPath("$.userMessage.text").value("Smart casual outfit for work"))
                .andExpect(jsonPath("$.assistantMessage.role").value("ASSISTANT"))
                .andExpect(jsonPath("$.assistantMessage.text").isNotEmpty())
                .andExpect(jsonPath("$.suggestedOutfits.length()").value(1));

        // Persisted history visible to Alice, isolated from Bob
        getAuthed(CHAT, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.messages.length()").value(2));

        getAuthed(CHAT, bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.messages").isEmpty());

        // Reset clears Alice's history
        postAuthed(CHAT + "/reset", Map.of(), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.messages").isEmpty());
    }
}
