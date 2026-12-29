package com.capsuleai.personalcontext.support;

import com.capsuleai.identity.support.IdentityIntegrationTestSupport;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;
import tools.jackson.databind.json.JsonMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;

/**
 * Base class for Personal Context integration tests: the shared real application, filter chain and
 * PostgreSQL, with the personal_context tables emptied before every test (no FK into Identity, so
 * Identity's cleanup does not reach them).
 */
public abstract class PersonalContextIntegrationTestSupport extends IdentityIntegrationTestSupport {

    protected static final String PREFERENCES = "/api/v1/personal-context/preferences";
    protected static final String OPTIONAL_CONTEXT = "/api/v1/personal-context/optional-context";
    protected static final String LOCATION = "/api/v1/personal-context/location";
    protected static final String LOCATION_SEARCH = "/api/v1/personal-context/locations/search";
    protected static final String APP_PREFERENCES = "/api/v1/personal-context/app-preferences";

    private static final JsonMapper JSON = JsonMapper.builder().build();

    /** US-CTX-001: the @Primary weather double of every integration context. */
    @Autowired
    protected ControllableWeatherProvider weatherProvider;

    @BeforeEach
    protected void resetPersonalContextState() {
        jdbc.sql("TRUNCATE TABLE personal_context.personal_context_common_need, "
                + "personal_context.personal_context_preferred_style, personal_context.personal_context_preferences, "
                + "personal_context.personal_context_optional_context, "
                + "personal_context.personal_context_weather_evidence, personal_context.personal_context_location, "
                + "personal_context.personal_context_app_preferences")
                .update();
        weatherProvider.reset();
    }

    protected ResultActions viewPreferences(String accessToken) throws Exception {
        return mockMvc.perform(get(PREFERENCES).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    protected ResultActions revisePreferences(String accessToken, Map<String, ?> body) throws Exception {
        return mockMvc.perform(patch(PREFERENCES)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    /** US-PROF-002. */
    protected ResultActions viewOptionalContext(String accessToken) throws Exception {
        return mockMvc.perform(get(OPTIONAL_CONTEXT).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    /** US-PROF-002. The body may contain JSON nulls; build it with {@link #json(Object...)}. */
    protected ResultActions reviseOptionalContext(String accessToken, Map<String, ?> body) throws Exception {
        return mockMvc.perform(patch(OPTIONAL_CONTEXT)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    /** A JSON object from alternating names and values; unlike Map.of it keeps null values. */
    protected static Map<String, Object> json(Object... namesAndValues) {
        Map<String, Object> body = new java.util.LinkedHashMap<>();
        for (int index = 0; index < namesAndValues.length; index += 2) {
            body.put((String) namesAndValues[index], namesAndValues[index + 1]);
        }
        return body;
    }

    /** US-CTX-001. */
    protected ResultActions viewLocation(String accessToken) throws Exception {
        return mockMvc.perform(get(LOCATION).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    /** US-CTX-001. Build bodies with {@link #json(Object...)} to keep JSON nulls. */
    protected ResultActions reviseLocation(String accessToken, Map<String, ?> body) throws Exception {
        return mockMvc.perform(patch(LOCATION)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }

    protected ResultActions viewAppPreferences(String accessToken) throws Exception {
        return mockMvc.perform(get(APP_PREFERENCES).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken));
    }

    protected ResultActions reviseAppPreferences(String accessToken, Map<String, ?> body) throws Exception {
        return mockMvc.perform(patch(APP_PREFERENCES)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON.writeValueAsString(body)));
    }
}
