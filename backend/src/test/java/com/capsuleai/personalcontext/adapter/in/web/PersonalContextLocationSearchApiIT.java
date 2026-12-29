package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.support.PersonalContextIntegrationTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PersonalContextLocationSearchApiIT extends PersonalContextIntegrationTestSupport {

    @Test
    void requiresAuthentication() throws Exception {
        mockMvc.perform(get(LOCATION_SEARCH).param("q", "hanoi"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void searchesVietnameseAndGlobalCitiesCaseAndDiacriticInsensitively() throws Exception {
        IssuedTokens tokens = registerAndLogIn("location-search@example.com");

        mockMvc.perform(get(LOCATION_SEARCH)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .param("q", "Đà Nẵng"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results[0].city").value("Da Nang"))
                .andExpect(jsonPath("$.results[0].country").value("Vietnam"))
                .andExpect(jsonPath("$.results[0].label").value("Da Nang, Vietnam"))
                .andExpect(jsonPath("$.results[0].latitude").isNumber())
                .andExpect(jsonPath("$.results[0].longitude").isNumber());

        mockMvc.perform(get(LOCATION_SEARCH)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .param("q", "ho chi minh")
                        .param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results", hasSize(1)))
                .andExpect(jsonPath("$.results[0].city").value("Ho Chi Minh City"));

        mockMvc.perform(get(LOCATION_SEARCH)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .param("q", "   "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results", hasSize(0)));
    }

    @Test
    void rejectsInvalidLimitWithValidationFailed() throws Exception {
        IssuedTokens tokens = registerAndLogIn("location-search-limit@example.com");

        mockMvc.perform(get(LOCATION_SEARCH)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .param("q", "hanoi")
                        .param("limit", "15"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("limit"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("UNSUPPORTED_VALUE"));

        mockMvc.perform(get(LOCATION_SEARCH)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .param("q", "hanoi")
                        .param("limit", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("limit"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("UNSUPPORTED_VALUE"));
    }
}
