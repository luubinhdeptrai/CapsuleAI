package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import java.util.List;

public record SendChatMessageResult(
        ChatMessage userMessage,
        ChatMessage assistantMessage,
        List<OutfitView> suggestedOutfits) {
}
