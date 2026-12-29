package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.HomeFeedService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller returning the personalized Home feed and weather styling summary. */
@RestController
@RequestMapping("/api/v1/home")
public class HomeFeedController {

    private final HomeFeedService homeFeedService;

    public HomeFeedController(HomeFeedService homeFeedService) {
        this.homeFeedService = homeFeedService;
    }

    @GetMapping
    public HomeFeedResponse home(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return HomeFeedResponse.from(homeFeedService.getHomeFeed(owner.accountId()));
    }
}
