package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.CommunityFeedService;
import com.capsuleai.outfitadviceanduse.application.OutfitValidationException;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitPosition;
import java.util.Optional;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller for the feed of outfits shared by other users. */
@RestController
@RequestMapping("/api/v1/community/outfits")
public class CommunityOutfitController {

    private final CommunityFeedService communityFeedService;

    public CommunityOutfitController(CommunityFeedService communityFeedService) {
        this.communityFeedService = communityFeedService;
    }

    @GetMapping
    public CommunityOutfitPageResponse browse(
            @AuthenticationPrincipal AuthenticatedAccount viewer,
            @RequestParam(defaultValue = "false") boolean saved,
            @RequestParam(required = false) String cursor,
            @RequestParam(required = false) Integer limit) {
        Optional<SharedOutfitPosition> after = Optional.ofNullable(cursor)
                .map(value -> CommunityCursor.decode(value)
                        .orElseThrow(() -> OutfitValidationException.single("cursor", "INVALID_FORMAT")));
        return CommunityOutfitPageResponse.from(
                communityFeedService.browse(viewer.accountId(), saved, after, limit));
    }
}
