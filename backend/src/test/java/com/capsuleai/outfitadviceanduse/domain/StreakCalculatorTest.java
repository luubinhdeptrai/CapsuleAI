package com.capsuleai.outfitadviceanduse.domain;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StreakCalculatorTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 29);

    @Test
    void returnsZeroWhenEmptyOrStale() {
        assertThat(StreakCalculator.calculate(List.of(), TODAY)).isZero();
        assertThat(StreakCalculator.calculate(List.of(TODAY.minusDays(2), TODAY.minusDays(3)), TODAY)).isZero();
    }

    @Test
    void countsConsecutiveDaysEndingTodayOrYesterday() {
        assertThat(StreakCalculator.calculate(
                List.of(TODAY, TODAY, TODAY.minusDays(1), TODAY.minusDays(2), TODAY.minusDays(4)), TODAY))
                .isEqualTo(3);

        assertThat(StreakCalculator.calculate(
                List.of(TODAY.minusDays(1), TODAY.minusDays(2)), TODAY))
                .isEqualTo(2);
    }

    @Test
    void ignoresFutureDates() {
        assertThat(StreakCalculator.calculate(List.of(TODAY.plusDays(1), TODAY.plusDays(2)), TODAY)).isZero();
    }
}
