package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.CreateOutfitCommand;
import com.capsuleai.outfitadviceanduse.application.OutfitFieldViolation;
import com.capsuleai.outfitadviceanduse.application.OutfitService;
import com.capsuleai.outfitadviceanduse.application.OutfitValidationException;
import com.capsuleai.outfitadviceanduse.domain.FeedbackSentiment;
import com.capsuleai.outfitadviceanduse.domain.OutfitFeedback;
import com.capsuleai.outfitadviceanduse.domain.OutfitSlot;
import com.capsuleai.outfitadviceanduse.domain.SavedLook;
import com.capsuleai.outfitadviceanduse.domain.TryOnPreview;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller for outfit generation, user-created outfits, sharing, shuffle, feedback, saves, and try-on preview. */
@RestController
@RequestMapping("/api/v1/outfits")
public class OutfitController {

    private final OutfitService outfitService;

    public OutfitController(OutfitService outfitService) {
        this.outfitService = outfitService;
    }

    @GetMapping
    public OutfitListResponse list(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestParam(required = false) String context,
            @RequestParam(required = false) Integer limit) {
        return new OutfitListResponse(outfitService.listOutfits(owner.accountId(), context, limit).stream()
                .map(OutfitResponse::from)
                .toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OutfitResponse create(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestBody CreateOutfitRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        String title = WebValidation.requireNonBlank(errors, "title", request.title());
        String contextLabel = WebValidation.requireNonBlank(errors, "contextLabel", request.contextLabel());
        List<UUID> garmentIds = WebValidation.requireUuidList(errors, "garmentIds", request.garmentIds());
        WebValidation.throwIfAny(errors);

        boolean wearToday = Boolean.TRUE.equals(request.wearToday());
        return OutfitResponse.from(outfitService.createOutfit(
                new CreateOutfitCommand(owner.accountId(), title, contextLabel, garmentIds, wearToday)));
    }

    @GetMapping("/by-garment/{garmentId}")
    public OutfitListResponse byGarment(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String garmentId) {
        UUID parsedId = WebValidation.requirePathUuid("garmentId", garmentId);
        return new OutfitListResponse(outfitService.findByGarment(owner.accountId(), parsedId).stream()
                .map(OutfitResponse::from)
                .toList());
    }

    @GetMapping("/{outfitId}")
    public OutfitResponse detail(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        return OutfitResponse.from(outfitService.getOutfit(owner.accountId(), outfitId));
    }

    @DeleteMapping("/{outfitId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        UUID parsedId = WebValidation.requirePathUuid("outfitId", outfitId);
        outfitService.deleteOutfit(owner.accountId(), parsedId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{outfitId}/share")
    public ResponseEntity<Void> share(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        outfitService.shareOutfit(owner.accountId(), WebValidation.requirePathUuid("outfitId", outfitId));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{outfitId}/share")
    public ResponseEntity<Void> unshare(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        outfitService.unshareOutfit(owner.accountId(), WebValidation.requirePathUuid("outfitId", outfitId));
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{outfitId}/shuffle")
    public OutfitResponse shuffle(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId,
            @RequestBody ShuffleOutfitRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        String rawRole = WebValidation.requireNonBlank(errors, "role", request.role());
        WebValidation.throwIfAny(errors);

        OutfitSlot slot = OutfitSlot.parseRequestedSlot(rawRole)
                .orElseThrow(() -> OutfitValidationException.single("role", "UNSUPPORTED_VALUE"));
        return OutfitResponse.from(outfitService.shuffleOutfit(owner.accountId(), outfitId, slot));
    }

    @PostMapping("/{outfitId}/feedback")
    public OutfitFeedbackResponse feedback(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId,
            @RequestBody OutfitFeedbackRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        String rawSentiment = WebValidation.requireNonBlank(errors, "sentiment", request.sentiment());
        WebValidation.throwIfAny(errors);

        FeedbackSentiment sentiment = FeedbackSentiment.fromCode(rawSentiment)
                .orElseThrow(() -> OutfitValidationException.single("sentiment", "UNSUPPORTED_VALUE"));
        OutfitFeedback saved = outfitService.recordFeedback(owner.accountId(), outfitId, sentiment);
        return new OutfitFeedbackResponse(outfitId, saved.sentiment().name(), saved.updatedAt().toString());
    }

    @DeleteMapping("/{outfitId}/feedback")
    public ResponseEntity<Void> clearFeedback(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        outfitService.clearFeedback(owner.accountId(), outfitId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{outfitId}/save")
    public SavedLookResponse save(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        SavedLook saved = outfitService.saveLook(owner.accountId(), outfitId);
        return new SavedLookResponse(
                outfitId,
                saved.title(),
                saved.contextLabel(),
                saved.garmentIds(),
                saved.savedAt().toString());
    }

    @DeleteMapping("/{outfitId}/save")
    public ResponseEntity<Void> unsave(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId) {
        outfitService.unsaveLook(owner.accountId(), outfitId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{outfitId}/try-on")
    @ResponseStatus(HttpStatus.CREATED)
    public TryOnPreviewResponse tryOn(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @PathVariable String outfitId,
            @RequestBody(required = false) TryOnPreviewRequest request) {
        String preset = request == null ? null : request.modelPreset();
        TryOnPreview preview = outfitService.createTryOnPreview(owner.accountId(), outfitId, preset);
        return new TryOnPreviewResponse(
                preview.id(),
                outfitId,
                preview.modelPreset(),
                preview.status(),
                preview.summary(),
                preview.garmentIds(),
                preview.createdAt().toString());
    }
}
