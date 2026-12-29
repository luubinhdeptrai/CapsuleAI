package com.capsuleai.outfitadviceanduse.domain;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Computes the active consecutive-day wear streak relative to {@code today}. */
public final class StreakCalculator {

    private StreakCalculator() {
    }

    /**
     * Counts consecutive days ending on {@code today}, or ending on {@code today.minusDays(1)}
     * if nothing has been logged today yet. Future dates are ignored.
     */
    public static int calculate(Collection<LocalDate> wornDates, LocalDate today) {
        Objects.requireNonNull(today, "today");
        if (wornDates == null || wornDates.isEmpty()) {
            return 0;
        }
        Set<LocalDate> dates = new HashSet<>();
        for (LocalDate date : wornDates) {
            if (date != null && !date.isAfter(today)) {
                dates.add(date);
            }
        }
        LocalDate cursor;
        if (dates.contains(today)) {
            cursor = today;
        } else if (dates.contains(today.minusDays(1))) {
            cursor = today.minusDays(1);
        } else {
            return 0;
        }
        int streak = 0;
        while (dates.contains(cursor)) {
            streak++;
            cursor = cursor.minusDays(1);
        }
        return streak;
    }
}
