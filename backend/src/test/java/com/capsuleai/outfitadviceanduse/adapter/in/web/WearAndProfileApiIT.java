package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.api.ReportedUseSummary;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummaryQuery;
import com.capsuleai.outfitadviceanduse.support.OutfitAdviceIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class WearAndProfileApiIT extends OutfitAdviceIntegrationTestSupport {

    @Autowired
    private ReportedUseSummaryQuery reportedUseSummaryQuery;

    @Test
    void logsEditsDeletesWearEventsSurvivesGarmentRemovalAndCalculatesStreak() throws Exception {
        IssuedTokens alice = registerAndLogIn("wear-alice@example.com");
        CreatedGarment top = addGarment(alice.accessToken(), "TOPS", "NAVY", "Uniqlo");
        CreatedGarment pants = addGarment(alice.accessToken(), "PANTS", "KHAKI", "Muji");

        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        LocalDate yesterday = today.minusDays(1);

        // Log yesterday
        String yesterdayBody = bodyOf(postAuthed(WEAR_EVENTS, json(
                "outfitTitle", "Office Classic",
                "garmentIds", List.of(top.id().toString(), pants.id().toString()),
                "wornOn", yesterday.toString()), alice.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.outfitTitle").value("Office Classic"))
                .andExpect(jsonPath("$.wornOn").value(yesterday.toString()))
                .andExpect(jsonPath("$.garments.length()").value(2)));
        String yesterdayId = JsonPath.read(yesterdayBody, "$.id");

        // Log today via profile/wear-today shortcut
        postAuthed(PROFILE + "/wear-today", json(
                "outfitTitle", "Coffee Run",
                "garmentIds", List.of(top.id().toString())), alice.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dateLabel").value("Today"))
                .andExpect(jsonPath("$.outfitTitle").value("Coffee Run"));

        // Verify streak = 2 and counts via GET /wear-events and published query
        getAuthed(WEAR_EVENTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalOutfitsWorn").value(2))
                .andExpect(jsonPath("$.dayStreak").value(2))
                .andExpect(jsonPath("$.garmentWearCounts['" + top.id() + "']").value(2))
                .andExpect(jsonPath("$.garmentWearCounts['" + pants.id() + "']").value(1));

        ReportedUseSummary summary = reportedUseSummaryQuery.findSummary(alice.accountId());
        assertThat(summary.totalOutfitsWorn()).isEqualTo(2);
        assertThat(summary.dayStreak()).isEqualTo(2);
        assertThat(summary.wearCountsByGarmentId().get(top.id())).isEqualTo(2);
        assertThat(summary.lastWornDateByGarmentId().get(top.id())).isEqualTo(today);

        // Revise title without sending garmentIds
        patchAuthed(WEAR_EVENTS + "/" + yesterdayId, json("outfitTitle", "Revised Office Look"), alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfitTitle").value("Revised Office Look"))
                .andExpect(jsonPath("$.garments.length()").value(2));

        // Remove the garment from Wardrobe -> wear event snapshot MUST survive!
        removeGarment(alice.accessToken(), pants);

        getAuthed(WEAR_EVENTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalOutfitsWorn").value(2))
                .andExpect(jsonPath("$.garmentWearCounts['" + pants.id() + "']").value(1));

        // Profile summary reflects live closet count (1 remaining) and intact wear history (2)
        getAuthed(PROFILE, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value(alice.accountId().toString()))
                .andExpect(jsonPath("$.itemsCount").value(1))
                .andExpect(jsonPath("$.outfitsWornCount").value(2))
                .andExpect(jsonPath("$.dayStreak").value(2))
                .andExpect(jsonPath("$.history.length()").value(2));

        // Delete yesterday event -> streak drops to 1
        deleteAuthed(WEAR_EVENTS + "/" + yesterdayId, alice.accessToken()).andExpect(status().isNoContent());
        getAuthed(WEAR_EVENTS, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalOutfitsWorn").value(1))
                .andExpect(jsonPath("$.dayStreak").value(1));
    }

    @Test
    void validatesBeforeLookupRequiresAuthAndIsolatesAccounts() throws Exception {
        IssuedTokens alice = registerAndLogIn("wear-owner@example.com");
        IssuedTokens bob = registerAndLogIn("wear-other@example.com");
        CreatedGarment aliceTop = addGarment(alice.accessToken(), "TOPS", "WHITE", "COS");

        mockMvc.perform(get(WEAR_EVENTS)).andExpect(status().isUnauthorized());
        mockMvc.perform(get(PROFILE)).andExpect(status().isUnauthorized());

        postAuthed(WEAR_EVENTS, Map.of(), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'outfitTitle')].code").value("REQUIRED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'garmentIds')].code").value("REQUIRED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'wornOn')].code").value("REQUIRED"));

        postAuthed(PROFILE + "/wear-today", Map.of(), alice.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'outfitTitle')].code").value("REQUIRED"))
                .andExpect(jsonPath("$.fieldErrors[?(@.field == 'garmentIds')].code").value("REQUIRED"));

        String eventBody = bodyOf(postAuthed(WEAR_EVENTS, json(
                "outfitTitle", "Alice Look",
                "garmentIds", List.of(aliceTop.id().toString()),
                "wornOn", "2026-12-28"), alice.accessToken())
                .andExpect(status().isCreated()));
        String eventId = JsonPath.read(eventBody, "$.id");

        // Bob cannot mutate/delete Alice's wear event or log Alice's garment
        patchAuthed(WEAR_EVENTS + "/" + eventId, json("outfitTitle", "Hijacked"), bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("WEAR_EVENT_NOT_FOUND"));
        deleteAuthed(WEAR_EVENTS + "/" + eventId, bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("WEAR_EVENT_NOT_FOUND"));
        postAuthed(WEAR_EVENTS, json(
                "outfitTitle", "Cross Account",
                "garmentIds", List.of(aliceTop.id().toString()),
                "wornOn", "2026-12-28"), bob.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("GARMENT_NOT_FOUND"));

        deleteAuthed(WEAR_EVENTS + "/" + UUID.randomUUID(), alice.accessToken())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("WEAR_EVENT_NOT_FOUND"));
    }
}
