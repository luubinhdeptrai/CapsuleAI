package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.OutfitFieldViolation;
import com.capsuleai.outfitadviceanduse.application.RecordWearEventCommand;
import com.capsuleai.outfitadviceanduse.application.ReviseWearEventCommand;
import com.capsuleai.outfitadviceanduse.application.WearEventListView;
import com.capsuleai.outfitadviceanduse.application.WearEventService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller for recording, revising, listing, and deleting wear events. */
@RestController
@RequestMapping("/api/v1/wear-events")
public class WearEventController {

    private final WearEventService wearEventService;

    public WearEventController(WearEventService wearEventService) {
        this.wearEventService = wearEventService;
    }

    @GetMapping
    public WearEventListResponse list(@AuthenticationPrincipal AuthenticatedAccount owner) {
        WearEventListView view = wearEventService.list(owner.accountId());
        return new WearEventListResponse(
                view.events().stream().map(WearEventResponse::from).toList(),
                view.garmentWearCounts(),
                view.totalOutfitsWorn(),
                view.dayStreak());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WearEventResponse record(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestBody RecordWearEventRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        UUID outfitId = WebValidation.parseOptionalUuid(errors, "outfitId", request.outfitId());
        String title = WebValidation.requireNonBlank(errors, "outfitTitle", request.outfitTitle());
        List<UUID> garmentIds = WebValidation.requireUuidList(errors, "garmentIds", request.garmentIds());
        LocalDate wornOn = WebValidation.requireIsoDate(errors, "wornOn", request.wornOn());
        WebValidation.throwIfAny(errors);

        return WearEventResponse.from(wearEventService.record(
                new RecordWearEventCommand(owner.accountId(), outfitId, title, garmentIds, wornOn)));
    }

    @PatchMapping("/{wearEventId}")
    public WearEventResponse revise(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String wearEventId,
            @RequestBody ReviseWearEventRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        UUID eventId = WebValidation.parseOptionalUuid(errors, "wearEventId", wearEventId);
        if (eventId == null) {
            errors.add(new OutfitFieldViolation("wearEventId", "REQUIRED"));
        }
        String title = null;
        if (request.outfitTitle() != null) {
            if (request.outfitTitle().isBlank()) {
                errors.add(new OutfitFieldViolation("outfitTitle", "REQUIRED"));
            } else {
                title = request.outfitTitle().trim();
            }
        }
        List<UUID> garmentIds = null;
        if (request.garmentIds() != null) {
            garmentIds = WebValidation.requireUuidList(errors, "garmentIds", request.garmentIds());
        }
        LocalDate wornOn = WebValidation.parseOptionalIsoDate(errors, "wornOn", request.wornOn());
        WebValidation.throwIfAny(errors);

        return WearEventResponse.from(wearEventService.revise(
                new ReviseWearEventCommand(owner.accountId(), eventId, title, garmentIds, wornOn)));
    }

    @DeleteMapping("/{wearEventId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String wearEventId) {
        UUID eventId = WebValidation.requirePathUuid("wearEventId", wearEventId);
        wearEventService.delete(owner.accountId(), eventId);
        return ResponseEntity.noContent().build();
    }
}
