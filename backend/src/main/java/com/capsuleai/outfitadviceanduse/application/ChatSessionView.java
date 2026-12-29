package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import java.util.List;

public record ChatSessionView(
        String greeting,
        List<String> suggestions,
        List<ChatMessage> messages) {
}
