package com.capsuleai.outfitadviceanduse.application.ports;

import java.util.List;

/** Outbound port generating context-aware stylist chat replies. */
public interface StylistReplyGenerator {

    record ReplyContext(
            String userText,
            String greetingName,
            int totalGarments,
            int totalOutfitsWorn,
            int dayStreak,
            Double temperatureCelsius,
            String weatherCondition,
            String locationLabel,
            List<SuggestedOutfitDigest> suggestedOutfits) {
    }

    record SuggestedOutfitDigest(String title, String contextLabel, int matchScore, List<String> pieceNames) {
    }

    String generateReply(ReplyContext context);
}
