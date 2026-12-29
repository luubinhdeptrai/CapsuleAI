package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.wardrobeintelligence.application.WardrobeInsightsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Thin REST controller exposing live wardrobe intelligence, capsule DNA, and gap actions. */
@RestController
@RequestMapping("/api/v1/insights")
public class WardrobeInsightsController {

    private final WardrobeInsightsService insightsService;

    public WardrobeInsightsController(WardrobeInsightsService insightsService) {
        this.insightsService = insightsService;
    }

    @GetMapping
    public InsightsOverviewResponse overview(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return InsightsOverviewResponse.from(insightsService.getOverview(owner.accountId()));
    }

    @GetMapping("/capsule")
    public CapsuleRotationResponse capsule(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return CapsuleRotationResponse.from(insightsService.getCapsule(owner.accountId()));
    }

    @GetMapping("/most-paired")
    public MostPairedResponse mostPaired(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestParam(name = "category", required = false) String category) {
        return MostPairedResponse.from(insightsService.getMostPaired(owner.accountId(), category));
    }

    @GetMapping("/wardrobe-dna")
    public WardrobeDnaResponse wardrobeDna(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return WardrobeDnaResponse.from(insightsService.getWardrobeDna(owner.accountId()));
    }

    @GetMapping("/gaps/{gapId}")
    public WardrobeGapResponse gap(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String gapId) {
        return WardrobeGapResponse.from(insightsService.getGap(owner.accountId(), gapId));
    }

    @PostMapping("/gaps/{gapId}/own")
    public MarkGapOwnedResponse markGapOwned(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String gapId) {
        return MarkGapOwnedResponse.from(insightsService.markGapOwned(owner.accountId(), gapId));
    }

    @PostMapping("/wishlist/{gapId}")
    public WardrobeGapResponse toggleWishlist(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String gapId) {
        return WardrobeGapResponse.from(insightsService.toggleWishlist(owner.accountId(), gapId));
    }
}
