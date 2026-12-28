package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.api.CurrentWardrobeModelInputs;
import com.capsuleai.wardrobe.api.GarmentModelInput;
import com.capsuleai.wardrobe.support.WardrobeIntegrationTestSupport;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

/** The published model-input query, as the future outfit advice module would use it. */
class CurrentWardrobeModelInputsIT extends WardrobeIntegrationTestSupport {

    @Autowired
    private CurrentWardrobeModelInputs modelInputs;

    @Test
    void savedGarmentsAreReadBackInTheModelsVocabulary() throws Exception {
        IssuedTokens tokens = registerAndLogIn("model-inputs@example.com");
        UUID dress = addGarmentAndReturnId(tokens.accessToken(), garment("DRESSES_JUMPSUITS", "LIGHT_GRAY",
                "subtype", "PARTY_DRESS", "materials", List.of("SILK", "CASHMERE")));
        UUID pants = addGarmentAndReturnId(tokens.accessToken(), garment("PANTS", "NAVY", "length", "LONG"));

        assertThat(modelInputs.findAll(tokens.accountId())).containsExactlyInAnyOrder(
                new GarmentModelInput(dress, "Dresses / Jumpsuits", "Dresses / Jumpsuits",
                        Map.of("color", List.of("Light-Gray"), "material", List.of("Silk", "Cashmere"))),
                new GarmentModelInput(pants, "Pants", null,
                        Map.of("color", List.of("Navy"), "pant_length", List.of("Long"))));
    }
}
