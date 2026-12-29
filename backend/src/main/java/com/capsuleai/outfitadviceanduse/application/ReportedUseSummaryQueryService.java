package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.api.ReportedUseSummary;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummaryQuery;
import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.StreakCalculator;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Implements the published {@link ReportedUseSummaryQuery} from immutable wear events. */
public final class ReportedUseSummaryQueryService implements ReportedUseSummaryQuery {

    private final WearEventRepository wearEvents;
    private final Clock clock;

    public ReportedUseSummaryQueryService(WearEventRepository wearEvents, Clock clock) {
        this.wearEvents = Objects.requireNonNull(wearEvents, "wearEvents");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public ReportedUseSummary findSummary(UUID accountId) {
        Objects.requireNonNull(accountId, "accountId");
        List<WearEvent> events = wearEvents.findAllByOwner(accountId);
        Map<UUID, Integer> wearCounts = new LinkedHashMap<>();
        Map<UUID, LocalDate> lastWorn = new LinkedHashMap<>();
        for (WearEvent event : events) {
            for (WearEventGarment garment : event.garments()) {
                wearCounts.merge(garment.garmentId(), 1, Integer::sum);
                lastWorn.merge(garment.garmentId(), event.wornOn(),
                        (existing, candidate) -> candidate.isAfter(existing) ? candidate : existing);
            }
        }
        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        int streak = StreakCalculator.calculate(events.stream().map(WearEvent::wornOn).toList(), today);
        return new ReportedUseSummary(events.size(), streak, wearCounts, lastWorn);
    }
}
