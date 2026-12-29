package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.FeedbackSentiment;
import com.capsuleai.outfitadviceanduse.domain.OutfitFeedback;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OutfitFeedbackRepository {

    OutfitFeedback upsert(UUID ownerAccountId, String outfitKey, FeedbackSentiment sentiment, Instant now);

    Optional<OutfitFeedback> find(UUID ownerAccountId, String outfitKey);

    List<OutfitFeedback> findAllByOwner(UUID ownerAccountId);

    void delete(UUID ownerAccountId, String outfitKey);
}
