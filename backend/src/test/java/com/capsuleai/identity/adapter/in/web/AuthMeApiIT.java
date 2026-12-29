package com.capsuleai.identity.adapter.in.web;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.identity.support.IdentityIntegrationTestSupport;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthMeApiIT extends IdentityIntegrationTestSupport {

    private static final String AUTH_ME = "/api/v1/auth/me";

    @Autowired
    private CurrentAccountIdentity currentAccountIdentity;

    @Test
    void returnsAuthenticatedAccountProfileAndPublishesIdentitySummary() throws Exception {
        postJson(REGISTRATIONS, registrationBody("minh.tran@example.com", PASSWORD, PASSWORD, "Trần Minh Anh"))
                .andExpect(status().isCreated());
        IssuedTokens tokens = logIn("minh.tran@example.com", PASSWORD);

        mockMvc.perform(get(AUTH_ME).header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value(tokens.accountId().toString()))
                .andExpect(jsonPath("$.email").value("minh.tran@example.com"))
                .andExpect(jsonPath("$.displayName").value("Trần Minh Anh"))
                .andExpect(jsonPath("$.handle").value("@tran-minh-anh"))
                .andExpect(jsonPath("$.createdAt").isString());

        Optional<AccountIdentitySummary> summary = currentAccountIdentity.findByAccountId(tokens.accountId());
        assertThat(summary).contains(new AccountIdentitySummary(
                tokens.accountId(), "minh.tran@example.com", "Trần Minh Anh", "@tran-minh-anh"));
    }

    @Test
    void derivesHandleFromEmailWhenDisplayNameIsOmitted() throws Exception {
        IssuedTokens tokens = registerAndLogIn("style.lover@example.com");

        mockMvc.perform(get(AUTH_ME).header(HttpHeaders.AUTHORIZATION, "Bearer " + tokens.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value(tokens.accountId().toString()))
                .andExpect(jsonPath("$.email").value("style.lover@example.com"))
                .andExpect(jsonPath("$.displayName").value(nullValue()))
                .andExpect(jsonPath("$.handle").value("@style-lover"));
    }

    @Test
    void isolatesAccountsAndRejectsUnauthenticatedOrLoggedOutRequests() throws Exception {
        IssuedTokens alice = registerAndLogIn("alice-me@example.com");
        IssuedTokens bob = registerAndLogIn("bob-me@example.com");

        mockMvc.perform(get(AUTH_ME)).andExpect(status().isUnauthorized());

        mockMvc.perform(get(AUTH_ME).header(HttpHeaders.AUTHORIZATION, "Bearer " + bob.accessToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value(bob.accountId().toString()))
                .andExpect(jsonPath("$.email").value("bob-me@example.com"));

        postJson("/api/v1/auth/logout", Map.of(), alice.accessToken()).andExpect(status().is2xxSuccessful());
        mockMvc.perform(get(AUTH_ME).header(HttpHeaders.AUTHORIZATION, "Bearer " + alice.accessToken()))
                .andExpect(status().isUnauthorized());
    }
}
