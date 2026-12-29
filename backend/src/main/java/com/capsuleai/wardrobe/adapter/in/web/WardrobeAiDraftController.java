package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.wardrobe.application.AiPhotoDraftService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Protected AI photo analysis draft endpoints. Never creates garment ownership. */
@RestController
@RequestMapping("/api/v1/wardrobe/ai-drafts")
public class WardrobeAiDraftController {

    private final AiPhotoDraftService aiPhotoDraftService;

    public WardrobeAiDraftController(AiPhotoDraftService aiPhotoDraftService) {
        this.aiPhotoDraftService = aiPhotoDraftService;
    }

    @PostMapping
    public ResponseEntity<AiPhotoDraftResponse> createDraft(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestBody CreateAiDraftRequest request) {
        AiPhotoDraftResponse response = AiPhotoDraftResponse.from(
                aiPhotoDraftService.createDraft(owner.accountId(), request.photoUploadId()));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/latest")
    public AiPhotoDraftResponse getLatest(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return AiPhotoDraftResponse.from(aiPhotoDraftService.getLatest(owner.accountId()));
    }

    @GetMapping("/{draftId}")
    public AiPhotoDraftResponse getById(@AuthenticationPrincipal AuthenticatedAccount owner,
                                        @PathVariable String draftId) {
        return AiPhotoDraftResponse.from(aiPhotoDraftService.getById(owner.accountId(), draftId));
    }
}
