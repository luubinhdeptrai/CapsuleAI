package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.support.WardrobeIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class WardrobeCatalogApiIT extends WardrobeIntegrationTestSupport {

    private static final String CATALOG = "/api/v1/wardrobe/catalog";

    @Test
    void catalogRequiresAuthentication() throws Exception {
        mockMvc.perform(get(CATALOG))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTHENTICATION_REQUIRED"));
    }

    @Test
    void returnsAllThirtySeededEssentialsAndFiltersByCategoryGroupAndQuery() throws Exception {
        IssuedTokens tokens = registerAndLogIn("catalog@example.com");

        String allBody = mockMvc.perform(get(CATALOG)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(30))
                .andExpect(jsonPath("$.items.length()").value(30))
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        List<String> categories = JsonPath.read(allBody, "$.items[*].category");
        assertThat(categories).contains("TOPS", "DRESSES_JUMPSUITS", "PANTS", "SKIRTS",
                "OUTERWEAR", "SHOES", "BAGS", "HEADWEAR");

        mockMvc.perform(get(CATALOG)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("category", "BOTTOMS"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(8))
                .andExpect(jsonPath("$.items.length()").value(8));

        mockMvc.perform(get(CATALOG)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("category", "TOPS")
                        .queryParam("q", "Oxford")
                        .queryParam("limit", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(1))
                .andExpect(jsonPath("$.items[0].slug").value("sky-blue-oxford-shirt"));

        mockMvc.perform(get(CATALOG)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("category", "ALL")
                        .queryParam("limit", "4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCount").value(30))
                .andExpect(jsonPath("$.items.length()").value(4));
    }

    @Test
    void returnsSingleCatalogItemAndHandlesUnknownOrInvalidInputs() throws Exception {
        IssuedTokens tokens = registerAndLogIn("catalog-item@example.com");

        mockMvc.perform(get(CATALOG + "/10000000-0000-4000-8000-000000000001")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.slug").value("white-crew-cotton-tee"))
                .andExpect(jsonPath("$.category").value("TOPS"))
                .andExpect(jsonPath("$.fit").value("REGULAR"));

        mockMvc.perform(get(CATALOG + "/99999999-0000-4000-8000-000000000000")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("CATALOG_ITEM_NOT_FOUND"));

        mockMvc.perform(get(CATALOG + "/not-a-uuid")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("CATALOG_ITEM_NOT_FOUND"));

        mockMvc.perform(get(CATALOG)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .queryParam("category", "SOCKS")
                        .queryParam("limit", "101"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"));
    }
}
