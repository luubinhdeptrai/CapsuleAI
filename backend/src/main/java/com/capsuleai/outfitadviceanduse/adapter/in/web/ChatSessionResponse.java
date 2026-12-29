package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.ChatSessionView;
import java.util.List;

public record ChatSessionResponse(
        String greeting,
        List<String> suggestions,
        List<ChatMessageResponse> messages) {

    static ChatSessionResponse from(ChatSessionView view) {
        return new ChatSessionResponse(
                view.greeting(),
                view.suggestions(),
                view.messages().stream().map(ChatMessageResponse::from).toList());
    }
}
