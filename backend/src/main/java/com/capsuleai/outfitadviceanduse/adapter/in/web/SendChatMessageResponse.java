package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;

public record SendChatMessageResponse(
        ChatMessageResponse userMessage,
        ChatMessageResponse assistantMessage,
        List<OutfitResponse> suggestedOutfits) {
}
