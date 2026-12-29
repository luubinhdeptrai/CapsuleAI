package com.capsuleai.outfitadviceanduse.adapter.out.stylist;

import com.capsuleai.outfitadviceanduse.application.ports.StylistReplyGenerator;
import java.util.Locale;

/**
 * Deterministic, wardrobe/weather/wear-history-aware stylist reply generator.
 * Runs locally with zero external LLM calls so responses are fast, grounded, and always honest.
 */
public final class WardrobeAwareStylistReplyGenerator implements StylistReplyGenerator {

    @Override
    public String generateReply(ReplyContext context) {
        if (context.totalGarments() == 0) {
            return "Your closet is empty right now, " + context.greetingName()
                    + ". Add at least a top, bottom, and shoes and I'll tailor combinations to your day.";
        }

        StringBuilder reply = new StringBuilder();
        String lower = context.userText().toLowerCase(Locale.ROOT);

        if (lower.contains("streak") || lower.contains("worn") || lower.contains("wear history")) {
            reply.append("You've logged ").append(context.totalOutfitsWorn())
                    .append(context.totalOutfitsWorn() == 1 ? " outfit" : " outfits")
                    .append(" with a ").append(context.dayStreak()).append("-day streak. ");
        }

        if (context.temperatureCelsius() != null) {
            String locationPart = (context.locationLabel() != null && !context.locationLabel().isBlank())
                    ? " in " + context.locationLabel()
                    : "";
            String conditionPart = (context.weatherCondition() != null && !context.weatherCondition().isBlank())
                    ? " (" + context.weatherCondition().toLowerCase(Locale.ROOT).replace('_', ' ') + ")"
                    : "";
            reply.append(String.format(Locale.ROOT, "With %.0f°C%s%s, ", context.temperatureCelsius(), conditionPart,
                    locationPart));
        } else {
            reply.append("Based on your ").append(context.totalGarments()).append("-piece closet, ");
        }

        if (context.suggestedOutfits().isEmpty()) {
            reply.append("I don't have a complete outfit pairing yet. Adding a complementary bottom or shoes will "
                    + "unlock instant recommendations.");
            return reply.toString();
        }

        SuggestedOutfitDigest top = context.suggestedOutfits().getFirst();
        String pieces = String.join(", ", top.pieceNames());
        reply.append("my top pick is \"").append(top.title()).append("\" (")
                .append(top.contextLabel()).append(", ").append(top.matchScore()).append("% match)");
        if (!pieces.isBlank()) {
            reply.append(": ").append(pieces).append(".");
        } else {
            reply.append(".");
        }

        if (context.suggestedOutfits().size() > 1) {
            reply.append(" I also queued ").append(context.suggestedOutfits().size() - 1)
                    .append(context.suggestedOutfits().size() - 1 == 1 ? " backup option" : " backup options")
                    .append(" below.");
        }
        return reply.toString();
    }
}
