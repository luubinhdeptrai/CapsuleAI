package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.OutfitFieldViolation;
import com.capsuleai.outfitadviceanduse.application.ProfileSummaryService;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller for the profile summary and quick "wear today" shortcut. */
@RestController
@RequestMapping("/api/v1/profile")
public class ProfileSummaryController {

    private final ProfileSummaryService profileSummaryService;

    public ProfileSummaryController(ProfileSummaryService profileSummaryService) {
        this.profileSummaryService = profileSummaryService;
    }

    @GetMapping
    public ProfileSummaryResponse summary(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return ProfileSummaryResponse.from(profileSummaryService.getSummary(owner.accountId()));
    }

    @PostMapping("/wear-today")
    @ResponseStatus(HttpStatus.CREATED)
    public OutfitHistoryEntryResponse wearToday(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestBody WearTodayRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        UUID outfitId = WebValidation.parseOptionalUuid(errors, "outfitId", request.outfitId());
        String outfitTitle = WebValidation.requireNonBlank(errors, "outfitTitle", request.outfitTitle());
        List<UUID> garmentIds = WebValidation.requireUuidList(errors, "garmentIds", request.garmentIds());
        WebValidation.throwIfAny(errors);

        return OutfitHistoryEntryResponse.from(
                profileSummaryService.wearToday(owner.accountId(), outfitId, outfitTitle, garmentIds));
    }
}
