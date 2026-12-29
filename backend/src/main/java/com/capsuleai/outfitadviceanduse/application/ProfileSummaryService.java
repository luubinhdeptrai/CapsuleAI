package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.StreakCalculator;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/** Composes Identity, Personal Context, Wardrobe, and Wear History into the Profile summary. */
public final class ProfileSummaryService {

    private static final DateTimeFormatter HISTORY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH);

    private final CurrentAccountIdentity accountIdentity;
    private final CurrentPersonalContextSnapshot personalContext;
    private final CurrentWardrobeSnapshot wardrobeSnapshot;
    private final WearEventRepository wearEvents;
    private final WearEventService wearEventService;
    private final Clock clock;

    public ProfileSummaryService(
            CurrentAccountIdentity accountIdentity,
            CurrentPersonalContextSnapshot personalContext,
            CurrentWardrobeSnapshot wardrobeSnapshot,
            WearEventRepository wearEvents,
            WearEventService wearEventService,
            Clock clock) {
        this.accountIdentity = Objects.requireNonNull(accountIdentity, "accountIdentity");
        this.personalContext = Objects.requireNonNull(personalContext, "personalContext");
        this.wardrobeSnapshot = Objects.requireNonNull(wardrobeSnapshot, "wardrobeSnapshot");
        this.wearEvents = Objects.requireNonNull(wearEvents, "wearEvents");
        this.wearEventService = Objects.requireNonNull(wearEventService, "wearEventService");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public ProfileSummaryView getSummary(UUID accountId) {
        AccountIdentitySummary identity = accountIdentity.findByAccountId(accountId)
                .orElseThrow(() -> new OutfitNotFoundException("ACCOUNT_NOT_FOUND", "Account not found."));
        PersonalContextSnapshot ctx = personalContext.findSnapshot(accountId);
        int itemsCount = wardrobeSnapshot.findCurrentGarments(accountId).size();
        List<WearEvent> events = wearEvents.findAllByOwner(accountId);
        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        int streak = StreakCalculator.calculate(events.stream().map(WearEvent::wornOn).toList(), today);

        String displayName = (identity.displayName() != null && !identity.displayName().isBlank())
                ? identity.displayName().trim()
                : identity.handle().replaceFirst("^@", "");

        List<String> styles = List.copyOf(ctx.styleCodes());
        List<OutfitHistoryEntryView> history = events.stream()
                .map(event -> toHistoryEntry(event, today))
                .toList();

        return new ProfileSummaryView(
                identity.accountId(),
                displayName,
                identity.handle(),
                ctx.locationLabel(),
                itemsCount,
                events.size(),
                streak,
                styles,
                history);
    }

    public OutfitHistoryEntryView wearToday(UUID accountId, UUID outfitId, String outfitTitle, List<UUID> garmentIds) {
        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        WearEvent created = wearEventService.record(
                new RecordWearEventCommand(accountId, outfitId, outfitTitle, garmentIds, today));
        return toHistoryEntry(created, today);
    }

    private static OutfitHistoryEntryView toHistoryEntry(WearEvent event, LocalDate today) {
        String dateLabel;
        if (event.wornOn().equals(today)) {
            dateLabel = "Today";
        } else if (event.wornOn().equals(today.minusDays(1))) {
            dateLabel = "Yesterday";
        } else {
            dateLabel = event.wornOn().format(HISTORY_DATE_FORMAT);
        }
        List<UUID> garmentIds = event.garments().stream()
                .map(WearEventGarment::garmentId)
                .toList();
        UUID primaryItemId = garmentIds.isEmpty() ? null : garmentIds.getFirst();
        return new OutfitHistoryEntryView(
                event.id(),
                dateLabel,
                event.wornOn().toString(),
                event.outfitTitle(),
                primaryItemId,
                garmentIds);
    }
}
