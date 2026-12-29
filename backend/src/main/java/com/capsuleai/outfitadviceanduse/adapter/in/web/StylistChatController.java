package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.outfitadviceanduse.application.OutfitFieldViolation;
import com.capsuleai.outfitadviceanduse.application.SendChatMessageResult;
import com.capsuleai.outfitadviceanduse.application.StylistChatService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Thin controller for the wardrobe-aware AI stylist chat session. */
@RestController
@RequestMapping("/api/v1/chat")
public class StylistChatController {

    private final StylistChatService stylistChatService;

    public StylistChatController(StylistChatService stylistChatService) {
        this.stylistChatService = stylistChatService;
    }

    @GetMapping
    public ChatSessionResponse session(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return ChatSessionResponse.from(stylistChatService.getSession(owner.accountId()));
    }

    @PostMapping("/messages")
    @ResponseStatus(HttpStatus.CREATED)
    public SendChatMessageResponse sendMessage(
            @AuthenticationPrincipal AuthenticatedAccount owner,
            @RequestBody SendChatMessageRequest request) {
        List<OutfitFieldViolation> errors = new ArrayList<>();
        String text = WebValidation.requireNonBlank(errors, "text", request.text());
        WebValidation.throwIfAny(errors);

        SendChatMessageResult result = stylistChatService.sendMessage(owner.accountId(), text);
        return new SendChatMessageResponse(
                ChatMessageResponse.from(result.userMessage()),
                ChatMessageResponse.from(result.assistantMessage()),
                result.suggestedOutfits().stream().map(OutfitResponse::from).toList());
    }

    @PostMapping("/reset")
    public ChatSessionResponse reset(@AuthenticationPrincipal AuthenticatedAccount owner) {
        return ChatSessionResponse.from(stylistChatService.resetSession(owner.accountId()));
    }
}
