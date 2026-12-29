package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import java.util.UUID;

public record ChatMessageResponse(
        UUID id,
        String role,
        String text,
        String createdAt) {

    static ChatMessageResponse from(ChatMessage message) {
        return new ChatMessageResponse(
                message.id(),
                message.role().name(),
                message.text(),
                message.createdAt().toString());
    }
}
