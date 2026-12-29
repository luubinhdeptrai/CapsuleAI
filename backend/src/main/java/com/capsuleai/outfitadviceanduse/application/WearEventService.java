package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.StreakCalculator;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Use cases for recording, editing, listing, and deleting immutable wear-event snapshots. */
public final class WearEventService {

    private final OutfitAssemblySupport assembly;
    private final WearEventRepository wearEvents;
    private final Clock clock;

    public WearEventService(OutfitAssemblySupport assembly, WearEventRepository wearEvents, Clock clock) {
        this.assembly = Objects.requireNonNull(assembly, "assembly");
        this.wearEvents = Objects.requireNonNull(wearEvents, "wearEvents");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public WearEventListView list(UUID accountId) {
        List<WearEvent> events = wearEvents.findAllByOwner(accountId);
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (WearEvent event : events) {
            for (WearEventGarment g : event.garments()) {
                counts.merge(g.garmentId().toString(), 1, Integer::sum);
            }
        }
        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        int streak = StreakCalculator.calculate(events.stream().map(WearEvent::wornOn).toList(), today);
        return new WearEventListView(events, counts, events.size(), streak);
    }

    public WearEvent record(RecordWearEventCommand command) {
        List<OwnedGarmentSnapshot> owned = assembly.resolveOwnedGarmentsOrThrow(
                command.ownerAccountId(), command.garmentIds());
        List<WearEventGarment> snapshots = owned.stream()
                .map(g -> new WearEventGarment(g.id(), g.displayName(), g.category(), g.color()))
                .toList();
        Instant now = clock.instant();
        WearEvent event = new WearEvent(
                UUID.randomUUID(),
                command.ownerAccountId(),
                command.outfitId(),
                command.outfitTitle().trim(),
                command.wornOn(),
                snapshots,
                now,
                now);
        wearEvents.insert(event);
        return event;
    }

    public WearEvent revise(ReviseWearEventCommand command) {
        WearEvent existing = wearEvents.findById(command.ownerAccountId(), command.wearEventId())
                .orElseThrow(OutfitNotFoundException::wearEventNotFound);

        String newTitle = command.outfitTitle() != null ? command.outfitTitle().trim() : existing.outfitTitle();
        LocalDate newWornOn = command.wornOn() != null ? command.wornOn() : existing.wornOn();
        List<WearEventGarment> newGarments = existing.garments();
        if (command.garmentIds() != null) {
            List<OwnedGarmentSnapshot> owned = assembly.resolveOwnedGarmentsOrThrow(
                    command.ownerAccountId(), command.garmentIds());
            newGarments = owned.stream()
                    .map(g -> new WearEventGarment(g.id(), g.displayName(), g.category(), g.color()))
                    .toList();
        }

        WearEvent updated = new WearEvent(
                existing.id(),
                existing.ownerAccountId(),
                existing.outfitId(),
                newTitle,
                newWornOn,
                newGarments,
                existing.createdAt(),
                clock.instant());
        if (!wearEvents.update(updated)) {
            throw OutfitNotFoundException.wearEventNotFound();
        }
        return updated;
    }

    public void delete(UUID accountId, UUID wearEventId) {
        if (!wearEvents.deleteById(accountId, wearEventId)) {
            throw OutfitNotFoundException.wearEventNotFound();
        }
    }
}
