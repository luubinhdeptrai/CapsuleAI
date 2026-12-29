package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import java.util.List;
import java.util.UUID;

public interface ChatMessageRepository {

    void insert(ChatMessage message);

    List<ChatMessage> findAllByOwner(UUID ownerAccountId);

    void deleteAllByOwner(UUID ownerAccountId);
}
