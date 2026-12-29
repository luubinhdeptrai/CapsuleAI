package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import com.capsuleai.personalcontext.support.PersonalContextIntegrationTestSupport;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PersonalContextAppPreferencesApiIT extends PersonalContextIntegrationTestSupport {

    @Autowired
    private CurrentPersonalContextSnapshot currentPersonalContextSnapshot;

    @Test
    void returnsDefaultsWhenNeverSaved() throws Exception {
        IssuedTokens tokens = registerAndLogIn("app-prefs-default@example.com");

        viewAppPreferences(tokens.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.temperatureUnit").value("CELSIUS"))
                .andExpect(jsonPath("$.weatherAwareSuggestions").value(true))
                .andExpect(jsonPath("$.morningReminder").value(false))
                .andExpect(jsonPath("$.morningReminderTime").value("08:00"))
                .andExpect(jsonPath("$.clothingSize").value(nullValue()))
                .andExpect(jsonPath("$.fitPreference").value(nullValue()))
                .andExpect(jsonPath("$.revision").value(nullValue()));
    }

    @Test
    void createsRevisesClearsAndPublishesSnapshot() throws Exception {
        IssuedTokens tokens = registerAndLogIn("app-prefs-lifecycle@example.com");

        reviseAppPreferences(tokens.accessToken(), json(
                "expectedRevision", null,
                "temperatureUnit", "FAHRENHEIT",
                "weatherAwareSuggestions", false,
                "morningReminder", true,
                "morningReminderTime", "07:15",
                "clothingSize", "L",
                "fitPreference", "LOOSE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("1"))
                .andExpect(jsonPath("$.temperatureUnit").value("FAHRENHEIT"))
                .andExpect(jsonPath("$.weatherAwareSuggestions").value(false))
                .andExpect(jsonPath("$.morningReminder").value(true))
                .andExpect(jsonPath("$.morningReminderTime").value("07:15"))
                .andExpect(jsonPath("$.clothingSize").value("L"))
                .andExpect(jsonPath("$.fitPreference").value("LOOSE"));

        revisePreferences(tokens.accessToken(), json("expectedRevision", null, "styles", List.of("MINIMAL")))
                .andExpect(status().isOk());
        reviseOptionalContext(tokens.accessToken(), json("expectedRevision", null, "genderContext", "WOMAN"))
                .andExpect(status().isOk());

        PersonalContextSnapshot snapshot = currentPersonalContextSnapshot.findSnapshot(tokens.accountId());
        assertThat(snapshot.styleCodes()).containsExactly("MINIMAL");
        assertThat(snapshot.genderContext()).isEqualTo("WOMAN");
        assertThat(snapshot.weatherStatus()).isEqualTo("NO_SELECTION");
        assertThat(snapshot.temperatureUnit()).isEqualTo("FAHRENHEIT");
        assertThat(snapshot.weatherAwareSuggestions()).isFalse();
        assertThat(snapshot.morningReminder()).isTrue();
        assertThat(snapshot.morningReminderTime()).isEqualTo("07:15");
        assertThat(snapshot.clothingSize()).isEqualTo("L");
        assertThat(snapshot.fitPreference()).isEqualTo("LOOSE");

        reviseAppPreferences(tokens.accessToken(), json(
                "expectedRevision", "1",
                "clothingSize", null,
                "fitPreference", null))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("2"))
                .andExpect(jsonPath("$.temperatureUnit").value("FAHRENHEIT"))
                .andExpect(jsonPath("$.clothingSize").value(nullValue()))
                .andExpect(jsonPath("$.fitPreference").value(nullValue()));
    }

    @Test
    void enforcesValidationAndOptimisticLocking() throws Exception {
        IssuedTokens tokens = registerAndLogIn("app-prefs-validation@example.com");

        reviseAppPreferences(tokens.accessToken(), Map.of("temperatureUnit", "FAHRENHEIT"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[0].field").value("expectedRevision"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("REQUIRED"));

        reviseAppPreferences(tokens.accessToken(), json(
                "expectedRevision", null,
                "temperatureUnit", "KELVIN",
                "morningReminderTime", "25:00",
                "fitPreference", "BAGGY"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'temperatureUnit')].code").value("UNSUPPORTED_VALUE"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'morningReminderTime')].code").value("UNSUPPORTED_VALUE"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'fitPreference')].code").value("UNSUPPORTED_VALUE"));

        reviseAppPreferences(tokens.accessToken(), json("expectedRevision", null, "temperatureUnit", "FAHRENHEIT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value("1"));

        reviseAppPreferences(tokens.accessToken(), json("expectedRevision", null, "temperatureUnit", "CELSIUS"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("REVISION_CONFLICT"));

        mockMvc.perform(patch(APP_PREFERENCES)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{bad"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("MALFORMED_REQUEST"));
    }

    @Test
    void requiresAuthenticationAndIsolatesAccounts() throws Exception {
        IssuedTokens owner = registerAndLogIn("app-prefs-owner@example.com");
        IssuedTokens other = registerAndLogIn("app-prefs-other@example.com");

        reviseAppPreferences(owner.accessToken(), json(
                "expectedRevision", null,
                "temperatureUnit", "FAHRENHEIT",
                "clothingSize", "XL"))
                .andExpect(status().isOk());

        mockMvc.perform(get(APP_PREFERENCES)).andExpect(status().isUnauthorized());

        viewAppPreferences(other.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.revision").value(nullValue()))
                .andExpect(jsonPath("$.temperatureUnit").value("CELSIUS"))
                .andExpect(jsonPath("$.clothingSize").value(nullValue()));

        postJson("/api/v1/auth/logout", Map.of(), owner.accessToken()).andExpect(status().is2xxSuccessful());
        viewAppPreferences(owner.accessToken()).andExpect(status().isUnauthorized());
    }
}
