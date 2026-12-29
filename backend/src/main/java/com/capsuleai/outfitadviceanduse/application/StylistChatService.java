package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.application.ports.ChatMessageRepository;
import com.capsuleai.outfitadviceanduse.application.ports.StylistReplyGenerator;
import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import com.capsuleai.outfitadviceanduse.domain.ChatRole;
import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import com.capsuleai.outfitadviceanduse.domain.StreakCalculator;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/** Stylist chat session management backed by {@link StylistReplyGenerator}. */
public final class StylistChatService {

    private static final List<String> DEFAULT_SUGGESTIONS = List.of(
            "What should I wear today?",
            "Smart casual outfit for work",
            "What fits rainy weather?",
            "Style something I haven't worn recently");

    private final OutfitAssemblySupport assembly;
    private final ChatMessageRepository messages;
    private final StylistReplyGenerator replyGenerator;
    private final Clock clock;

    public StylistChatService(
            OutfitAssemblySupport assembly,
            ChatMessageRepository messages,
            StylistReplyGenerator replyGenerator,
            Clock clock) {
        this.assembly = Objects.requireNonNull(assembly, "assembly");
        this.messages = Objects.requireNonNull(messages, "messages");
        this.replyGenerator = Objects.requireNonNull(replyGenerator, "replyGenerator");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public ChatSessionView getSession(UUID accountId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        List<ChatMessage> history = messages.findAllByOwner(accountId);
        return new ChatSessionView(buildGreeting(snapshot), DEFAULT_SUGGESTIONS, history);
    }

    public SendChatMessageResult sendMessage(UUID accountId, String text) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        String trimmed = text.trim();

        Instant userTime = clock.instant();
        ChatMessage userMessage = new ChatMessage(UUID.randomUUID(), accountId, ChatRole.USER, trimmed, userTime);
        messages.insert(userMessage);

        OutfitEvaluator.Result evaluated = assembly.evaluate(snapshot, 6);
        List<OutfitView> candidates = evaluated.topOutfits().stream()
                .map(c -> assembly.toView(c, snapshot))
                .toList();
        List<OutfitView> matched = rankForQuery(candidates, trimmed);

        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        int streak = StreakCalculator.calculate(
                snapshot.wearEvents().stream().map(WearEvent::wornOn).toList(), today);

        List<StylistReplyGenerator.SuggestedOutfitDigest> digests = matched.stream()
                .map(o -> new StylistReplyGenerator.SuggestedOutfitDigest(
                        o.title(),
                        o.contextLabel(),
                        o.matchScore(),
                        o.pieces().stream().map(OutfitPieceView::name).toList()))
                .toList();

        boolean weatherActive = snapshot.context().weatherAwareSuggestions()
                && "CURRENT".equals(snapshot.context().weatherStatus());
        String replyText = replyGenerator.generateReply(new StylistReplyGenerator.ReplyContext(
                trimmed,
                snapshot.greetingName(),
                snapshot.currentGarments().size(),
                snapshot.wearEvents().size(),
                streak,
                weatherActive ? snapshot.context().temperatureCelsius() : null,
                weatherActive ? snapshot.context().weatherCondition() : null,
                snapshot.context().locationLabel(),
                digests));

        // Ensure assistant message strictly sorts after user message even on a fixed test clock.
        Instant assistantTime = userTime.plusMillis(1);
        ChatMessage assistantMessage = new ChatMessage(
                UUID.randomUUID(), accountId, ChatRole.ASSISTANT, replyText, assistantTime);
        messages.insert(assistantMessage);

        return new SendChatMessageResult(userMessage, assistantMessage, matched);
    }

    public ChatSessionView resetSession(UUID accountId) {
        messages.deleteAllByOwner(accountId);
        return getSession(accountId);
    }

    private static String buildGreeting(OutfitAssemblySupport.AccountSnapshot snapshot) {
        if (snapshot.currentGarments().isEmpty()) {
            return "Hi " + snapshot.greetingName()
                    + "! Add a few pieces to your closet and I'll build outfits tailored to your day.";
        }
        return "Hi " + snapshot.greetingName()
                + "! I'm ready to style your " + snapshot.currentGarments().size()
                + "-piece wardrobe. What are you dressing for?";
    }

    private static List<OutfitView> rankForQuery(List<OutfitView> candidates, String query) {
        String lower = query.toLowerCase(Locale.ROOT);
        List<OutfitView> filtered = candidates.stream()
                .filter(o -> {
                    String ctx = o.contextLabel().toLowerCase(Locale.ROOT);
                    if (lower.contains("work") || lower.contains("office") || lower.contains("meeting")) {
                        return ctx.contains("work") || ctx.contains("smart") || ctx.contains("formal");
                    }
                    if (lower.contains("formal") || lower.contains("wedding") || lower.contains("dinner") || lower.contains("date")) {
                        return ctx.contains("formal") || ctx.contains("smart");
                    }
                    if (lower.contains("gym") || lower.contains("sport") || lower.contains("workout") || lower.contains("active")) {
                        return ctx.contains("active") || ctx.contains("everyday");
                    }
                    if (lower.contains("rain") || lower.contains("storm")) {
                        return ctx.contains("rain") || o.pieces().stream().anyMatch(p -> "OUTERWEAR".equalsIgnoreCase(p.category()));
                    }
                    return true;
                })
                .toList();
        List<OutfitView> source = filtered.isEmpty() ? candidates : filtered;
        return source.stream().limit(3).toList();
    }
}
