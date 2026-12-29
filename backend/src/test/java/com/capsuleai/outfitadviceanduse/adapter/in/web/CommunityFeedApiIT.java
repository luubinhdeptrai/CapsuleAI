package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.support.OutfitAdviceIntegrationTestSupport;
import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.ResultActions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** US-COM-001: browsing outfits other users shared, sharing one's own, and the demo seed script. */
class CommunityFeedApiIT extends OutfitAdviceIntegrationTestSupport {

    private static final String COMMUNITY = "/api/v1/community/outfits";
    private static final Path SEED_SCRIPT = Path.of("..", "ops", "teammate", "seed-community.sql");

    @Test
    void anOutfitIsPrivateUntilItsOwnerSharesItAndAgainAfterwards() throws Exception {
        IssuedTokens alice = registerAndLogIn("com-alice@example.com");
        IssuedTokens bob = registerAndLogIn("com-bob@example.com");
        String outfitId = createOutfit(alice, "Client lunch");

        assertThat(feedIds(bob, "")).isEmpty();
        getAuthed(OUTFITS + "/" + outfitId, bob.accessToken()).andExpect(status().isNotFound());

        postAuthed(share(outfitId), Map.of(), alice.accessToken()).andExpect(status().isNoContent());
        assertThat(feedIds(bob, "")).containsExactly(outfitId);
        assertThat(feedIds(alice, "")).as("own outfits are not in one's own feed").isEmpty();
        getAuthed(OUTFITS + "/" + outfitId, alice.accessToken())
                .andExpect(jsonPath("$.isShared").value(true))
                .andExpect(jsonPath("$.postType").value("USER_OUTFIT"));

        deleteAuthed(share(outfitId), alice.accessToken()).andExpect(status().isNoContent());
        deleteAuthed(share(outfitId), alice.accessToken()).andExpect(status().isNoContent());
        assertThat(feedIds(bob, "")).isEmpty();
        getAuthed(OUTFITS + "/" + outfitId, bob.accessToken()).andExpect(status().isNotFound());
        getAuthed(OUTFITS + "/" + outfitId, alice.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isShared").value(false));
    }

    @Test
    void onlyTheOwnerCanShareOrWithdrawAnOutfit() throws Exception {
        IssuedTokens alice = registerAndLogIn("own-alice@example.com");
        IssuedTokens bob = registerAndLogIn("own-bob@example.com");
        String outfitId = createOutfit(alice, "Mine");

        postAuthed(share(outfitId), Map.of(), bob.accessToken()).andExpect(status().isNotFound());
        assertThat(feedIds(bob, "")).isEmpty();

        postAuthed(share(outfitId), Map.of(), alice.accessToken()).andExpect(status().isNoContent());
        deleteAuthed(share(outfitId), bob.accessToken()).andExpect(status().isNotFound());
        deleteAuthed(OUTFITS + "/" + outfitId, bob.accessToken()).andExpect(status().isNotFound());
        assertThat(feedIds(bob, "")).containsExactly(outfitId);

        postAuthed(share("not-a-uuid"), Map.of(), alice.accessToken()).andExpect(status().isBadRequest());
        postAuthed(share(UUID.randomUUID().toString()), Map.of(), alice.accessToken())
                .andExpect(status().isNotFound());
    }

    @Test
    void aSharedOutfitShowsItsSnapshotAndNothingPrivateAboutItsCreator() throws Exception {
        IssuedTokens alice = registerAndLogIn("private.person@example.com");
        IssuedTokens bob = registerAndLogIn("viewer@example.com");
        String outfitId = createAndShare(alice, "Client lunch");
        jdbc.sql("UPDATE identity.identity_account SET display_name = NULL WHERE email = 'private.person@example.com'")
                .update();

        String body = bodyOf(getAuthed(COMMUNITY, bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nextCursor").isEmpty())
                .andExpect(jsonPath("$.outfits[0].id").value(outfitId))
                .andExpect(jsonPath("$.outfits[0].title").value("Client lunch"))
                .andExpect(jsonPath("$.outfits[0].postType").value("COMMUNITY"))
                .andExpect(jsonPath("$.outfits[0].creatorName").value("CapsuleAI member"))
                .andExpect(jsonPath("$.outfits[0].creatorLocation").isEmpty())
                .andExpect(jsonPath("$.outfits[0].pieces.length()").value(3))
                .andExpect(jsonPath("$.outfits[0].pieces[0].category").value("TOPS"))
                .andExpect(jsonPath("$.outfits[0].pieces[0].hasPhoto").value(false)));
        assertThat(body).doesNotContain("private.person").doesNotContain("private-person").doesNotContain("°C");

        jdbc.sql("UPDATE identity.identity_account SET display_name = 'Alice Tran' WHERE email = 'private.person@example.com'")
                .update();
        getAuthed(COMMUNITY, bob.accessToken())
                .andExpect(jsonPath("$.outfits[0].creatorName").value("Alice Tran"));
        getAuthed(OUTFITS + "/" + outfitId, bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.creatorName").value("Alice Tran"))
                .andExpect(jsonPath("$.postType").value("COMMUNITY"));
    }

    @Test
    void pagesThroughTheFeedNewestFirstWithoutGapsOrRepeats() throws Exception {
        IssuedTokens alice = registerAndLogIn("page-alice@example.com");
        IssuedTokens bob = registerAndLogIn("page-bob@example.com");
        List<UUID> garments = garments(alice);
        List<String> newestFirst = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            String id = createOutfit(alice, "Look " + i, garments);
            postAuthed(share(id), Map.of(), alice.accessToken()).andExpect(status().isNoContent());
            newestFirst.addFirst(id);
            clock.advance(Duration.ofSeconds(1));
        }

        List<String> seen = new ArrayList<>();
        String cursor = null;
        int pages = 0;
        do {
            String body = bodyOf(getAuthed(COMMUNITY + "?limit=2" + (cursor == null ? "" : "&cursor=" + cursor),
                    bob.accessToken()).andExpect(status().isOk()));
            seen.addAll(JsonPath.read(body, "$.outfits[*].id"));
            cursor = JsonPath.read(body, "$.nextCursor");
            pages++;
        } while (cursor != null && pages < 10);

        assertThat(seen).containsExactlyElementsOf(newestFirst);
        assertThat(pages).isEqualTo(3);
    }

    @Test
    void rejectsACursorOrLimitItCannotRead() throws Exception {
        IssuedTokens bob = registerAndLogIn("cursor-bob@example.com");
        List<String> badCursors = List.of(
                "", "garbage", "a".repeat(500), encode("v2|2026-12-01T00:00:00Z|" + UUID.randomUUID()),
                encode("v1|yesterday|" + UUID.randomUUID()), encode("v1|2026-12-01T00:00:00Z|x"),
                encode("v1|+999999999-01-01T00:00:00Z|" + UUID.randomUUID()));
        for (String cursor : badCursors) {
            getAuthed(COMMUNITY + "?cursor=" + cursor, bob.accessToken())
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                    .andExpect(jsonPath("$.fieldErrors[0].field").value("cursor"))
                    .andExpect(jsonPath("$.fieldErrors[0].code").value("INVALID_FORMAT"));
        }
        getAuthed(COMMUNITY + "?limit=ten", bob.accessToken())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[0].field").value("limit"));
        getAuthed(COMMUNITY + "?limit=0", bob.accessToken()).andExpect(status().isOk());
        mockMvc.perform(get(COMMUNITY)).andExpect(status().isUnauthorized());
    }

    @Test
    void likesAreCountedAcrossUsersAndADislikeIsRefusedWithoutChangingAnything() throws Exception {
        IssuedTokens alice = registerAndLogIn("like-alice@example.com");
        IssuedTokens bob = registerAndLogIn("like-bob@example.com");
        IssuedTokens carol = registerAndLogIn("like-carol@example.com");
        String outfitId = createAndShare(alice, "Liked");

        like(outfitId, "LIKE", bob).andExpect(status().isOk());
        like(outfitId, "LIKE", carol).andExpect(status().isOk());
        like(outfitId, "DISLIKE", bob)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors[0].field").value("sentiment"))
                .andExpect(jsonPath("$.fieldErrors[0].code").value("UNSUPPORTED_VALUE"));
        getAuthed(COMMUNITY, bob.accessToken())
                .andExpect(jsonPath("$.outfits[0].likeCount").value(2))
                .andExpect(jsonPath("$.outfits[0].userFeedback").value("LIKE"));

        deleteAuthed(OUTFITS + "/" + outfitId + "/feedback", bob.accessToken()).andExpect(status().isNoContent());
        getAuthed(COMMUNITY, bob.accessToken())
                .andExpect(jsonPath("$.outfits[0].likeCount").value(1))
                .andExpect(jsonPath("$.outfits[0].userFeedback").isEmpty());
    }

    @Test
    void savedCommunityOutfitsCanBeListedAndDisappearWhenWithdrawn() throws Exception {
        IssuedTokens alice = registerAndLogIn("save-alice@example.com");
        IssuedTokens bob = registerAndLogIn("save-bob@example.com");
        List<UUID> garments = garments(alice);
        String kept = createOutfit(alice, "Kept", garments);
        String other = createOutfit(alice, "Other", garments);
        postAuthed(share(kept), Map.of(), alice.accessToken()).andExpect(status().isNoContent());
        postAuthed(share(other), Map.of(), alice.accessToken()).andExpect(status().isNoContent());

        postAuthed(OUTFITS + "/" + kept + "/save", Map.of(), bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfitId").value(kept));
        assertThat(feedIds(bob, "?saved=true")).as("same garments, different post").containsExactly(kept);
        getAuthed(OUTFITS + "/" + kept, bob.accessToken()).andExpect(jsonPath("$.isSaved").value(true));

        deleteAuthed(share(kept), alice.accessToken()).andExpect(status().isNoContent());
        assertThat(feedIds(bob, "?saved=true")).isEmpty();
        getAuthed(OUTFITS + "/" + kept, bob.accessToken()).andExpect(status().isNotFound());
        deleteAuthed(OUTFITS + "/" + kept + "/save", bob.accessToken()).andExpect(status().isNoContent());
    }

    @Test
    void aSharedOutfitCanBeTriedOnButNotWorn() throws Exception {
        IssuedTokens alice = registerAndLogIn("try-alice@example.com");
        IssuedTokens bob = registerAndLogIn("try-bob@example.com");
        List<UUID> garments = garments(alice);
        String outfitId = createOutfit(alice, "Try me", garments);
        postAuthed(share(outfitId), Map.of(), alice.accessToken()).andExpect(status().isNoContent());

        postAuthed(OUTFITS + "/" + outfitId + "/try-on", Map.of(), bob.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("READY"))
                .andExpect(jsonPath("$.garmentIds.length()").value(3));
        postAuthed(WEAR_EVENTS, json("outfitId", outfitId, "outfitTitle", "Try me",
                "wornOn", "2026-01-04", "garmentIds", garments), bob.accessToken())
                .andExpect(status().isNotFound());
        assertThat(jdbc.sql("SELECT count(*) FROM outfit_advice_and_use.outfit_advice_and_use_wear_event")
                .query(Long.class).single()).isZero();
    }

    @Test
    void theSeedScriptFillsTheFeedOfAUserWithAnEmptyClosetAndCanRunTwice() throws Exception {
        String script = Files.readString(SEED_SCRIPT, StandardCharsets.UTF_8);
        jdbc.sql(script).update();
        List<Long> firstRun = seededRows();
        jdbc.sql(script).update();
        assertThat(seededRows()).isEqualTo(firstRun).doesNotContain(0L);

        IssuedTokens bob = registerAndLogIn("seed-viewer@example.com");
        getAuthed(HOME, bob.accessToken()).andExpect(jsonPath("$.isClosetEmpty").value(true));
        String firstPage = bodyOf(getAuthed(COMMUNITY, bob.accessToken())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outfits.length()").value(10))
                .andExpect(jsonPath("$.nextCursor").isNotEmpty())
                .andExpect(jsonPath("$.outfits[0].title").value("Sunday market run"))
                .andExpect(jsonPath("$.outfits[0].creatorName").value("Linh Trần"))
                .andExpect(jsonPath("$.outfits[0].pieces.length()").value(5))
                .andExpect(jsonPath("$.outfits[0].pieces[0].subtype").value("LONG_SLEEVE_T_SHIRTS")));
        List<String> creators = JsonPath.read(firstPage, "$.outfits[*].creatorName");
        assertThat(new HashSet<>(creators)).hasSizeGreaterThanOrEqualTo(6);
        List<Integer> likes = JsonPath.read(firstPage, "$.outfits[*].likeCount");
        assertThat(likes).allMatch(count -> count >= 1 && count <= 7);

        // The mock accounts exist, but nobody can sign in to them.
        postJson(LOGIN, Map.of("email", "linh.tran@seed.capsuleai.local", "password", "any-password-at-all"))
                .andExpect(status().isUnauthorized());
    }

    private List<Long> seededRows() {
        return List.of(
                jdbc.sql("SELECT count(*) FROM identity.identity_account").query(Long.class).single(),
                jdbc.sql("SELECT count(*) FROM outfit_advice_and_use.outfit_advice_and_use_outfit")
                        .query(Long.class).single(),
                jdbc.sql("SELECT count(*) FROM outfit_advice_and_use.outfit_advice_and_use_outfit_garment")
                        .query(Long.class).single(),
                jdbc.sql("SELECT count(*) FROM outfit_advice_and_use.outfit_advice_and_use_feedback")
                        .query(Long.class).single());
    }

    private List<UUID> garments(IssuedTokens owner) throws Exception {
        return List.of(
                addGarment(owner.accessToken(), "TOPS", "WHITE", null).id(),
                addGarment(owner.accessToken(), "PANTS", "BLUE", null).id(),
                addGarment(owner.accessToken(), "SHOES", "BLACK", null).id());
    }

    private String createOutfit(IssuedTokens owner, String title) throws Exception {
        return createOutfit(owner, title, garments(owner));
    }

    private String createOutfit(IssuedTokens owner, String title, List<UUID> garmentIds) throws Exception {
        return JsonPath.read(bodyOf(postAuthed(OUTFITS, json(
                "title", title, "contextLabel", "Office", "garmentIds", garmentIds), owner.accessToken())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.isShared").value(false))), "$.id");
    }

    private String createAndShare(IssuedTokens owner, String title) throws Exception {
        String outfitId = createOutfit(owner, title);
        postAuthed(share(outfitId), Map.of(), owner.accessToken()).andExpect(status().isNoContent());
        return outfitId;
    }

    private ResultActions like(String outfitId, String sentiment, IssuedTokens viewer) throws Exception {
        return postAuthed(OUTFITS + "/" + outfitId + "/feedback", Map.of("sentiment", sentiment), viewer.accessToken());
    }

    private List<String> feedIds(IssuedTokens viewer, String query) throws Exception {
        return JsonPath.read(bodyOf(getAuthed(COMMUNITY + query, viewer.accessToken())
                .andExpect(status().isOk())), "$.outfits[*].id");
    }

    private static String share(String outfitId) {
        return OUTFITS + "/" + outfitId + "/share";
    }

    private static String encode(String text) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }
}
