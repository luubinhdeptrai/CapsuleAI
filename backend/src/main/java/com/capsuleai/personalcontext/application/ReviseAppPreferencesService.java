package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.application.ports.AppPreferencesRepository;
import com.capsuleai.personalcontext.application.ports.PersonalContextTransactions;
import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import com.capsuleai.personalcontext.domain.FitPreference;
import com.capsuleai.personalcontext.domain.PreferenceValueProblem;
import com.capsuleai.personalcontext.domain.TemperatureUnit;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

/**
 * Presence-aware, optimistically locked update for an account's app preferences (V16).
 */
public final class ReviseAppPreferencesService {

    static final String EXPECTED_REVISION_FIELD = "expectedRevision";
    static final String TEMPERATURE_UNIT_FIELD = "temperatureUnit";
    static final String WEATHER_AWARE_SUGGESTIONS_FIELD = "weatherAwareSuggestions";
    static final String MORNING_REMINDER_FIELD = "morningReminder";
    static final String MORNING_REMINDER_TIME_FIELD = "morningReminderTime";
    static final String CLOTHING_SIZE_FIELD = "clothingSize";
    static final String FIT_PREFERENCE_FIELD = "fitPreference";

    private final AppPreferencesRepository repository;
    private final PersonalContextTransactions transactions;
    private final Clock clock;

    public ReviseAppPreferencesService(AppPreferencesRepository repository,
                                       PersonalContextTransactions transactions,
                                       Clock clock) {
        this.repository = Objects.requireNonNull(repository, "repository");
        this.transactions = Objects.requireNonNull(transactions, "transactions");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public AppPreferencesRevision revise(ReviseAppPreferencesCommand command) {
        UUID ownerAccountId = Objects.requireNonNull(command.ownerAccountId(), "ownerAccountId");
        AppPreferencesChanges changes = Objects.requireNonNull(command.changes(), "changes");
        checkShape(command.expectedRevision(), changes);

        Optional<AppPreferencesProfile> current = repository.find(ownerAccountId);
        if (!preconditionHolds(command.expectedRevision(), current)) {
            throw new AppPreferencesRevisionConflictException();
        }
        AppPreferences base = current.map(AppPreferencesProfile::values).orElseGet(AppPreferences::defaults);
        AppPreferences resulting = apply(base, changes);
        if (current.isPresent() && resulting.equals(base)) {
            return new AppPreferencesRevision(current, false);
        }
        if (current.isEmpty() && resulting.equals(base)) {
            return new AppPreferencesRevision(Optional.empty(), false);
        }

        Instant now = clock.instant().truncatedTo(ChronoUnit.MICROS);
        if (current.isEmpty()) {
            AppPreferencesProfile created = AppPreferencesProfile.firstDeclaration(ownerAccountId, resulting, now);
            if (!transactions.inTransaction(() -> repository.createIfAbsent(created))) {
                throw new AppPreferencesRevisionConflictException();
            }
            return new AppPreferencesRevision(Optional.of(created), true);
        }
        AppPreferencesProfile existing = current.get();
        AppPreferencesProfile revised = existing.revisedTo(resulting, now);
        if (!transactions.inTransaction(() -> repository.reviseIfCurrentAt(
                ownerAccountId, existing.revision(), resulting, revised.updatedAt()))) {
            throw new AppPreferencesRevisionConflictException();
        }
        return new AppPreferencesRevision(Optional.of(revised), true);
    }

    private static void checkShape(ExpectedRevision expectedRevision, AppPreferencesChanges changes) {
        List<PreferenceFieldViolation> violations = new ArrayList<>();
        if (expectedRevision == null || expectedRevision instanceof ExpectedRevision.Missing) {
            violations.add(new PreferenceFieldViolation(EXPECTED_REVISION_FIELD, PreferenceValueProblem.REQUIRED));
        } else if (expectedRevision instanceof ExpectedRevision.Malformed) {
            violations.add(new PreferenceFieldViolation(EXPECTED_REVISION_FIELD, PreferenceValueProblem.INVALID_FORMAT));
        }
        checkNonNullChange(changes.temperatureUnit(), TEMPERATURE_UNIT_FIELD, violations);
        checkNonNullChange(changes.weatherAwareSuggestions(), WEATHER_AWARE_SUGGESTIONS_FIELD, violations);
        checkNonNullChange(changes.morningReminder(), MORNING_REMINDER_FIELD, violations);
        checkNonNullChange(changes.morningReminderTime(), MORNING_REMINDER_TIME_FIELD, violations);
        if (changes.clothingSize() instanceof ValueChange.Malformed<?>) {
            violations.add(new PreferenceFieldViolation(CLOTHING_SIZE_FIELD, PreferenceValueProblem.UNSUPPORTED_VALUE));
        }
        if (changes.fitPreference() instanceof ValueChange.Malformed<?>) {
            violations.add(new PreferenceFieldViolation(FIT_PREFERENCE_FIELD, PreferenceValueProblem.UNSUPPORTED_VALUE));
        }
        if (!violations.isEmpty()) {
            throw new AppPreferencesValidationException(violations);
        }
    }

    private static void checkNonNullChange(ValueChange<?> change, String field,
                                           List<PreferenceFieldViolation> violations) {
        if (change instanceof ValueChange.Malformed<?> || change instanceof ValueChange.Clear<?>) {
            violations.add(new PreferenceFieldViolation(field, PreferenceValueProblem.UNSUPPORTED_VALUE));
        }
    }

    private static boolean preconditionHolds(ExpectedRevision expected, Optional<AppPreferencesProfile> current) {
        if (expected instanceof ExpectedRevision.Unset) {
            return current.isEmpty();
        }
        if (expected instanceof ExpectedRevision.At at) {
            return current.isPresent() && current.get().revision() == at.revision();
        }
        throw new IllegalStateException("A missing or malformed precondition was already rejected");
    }

    private static AppPreferences apply(AppPreferences base, AppPreferencesChanges changes) {
        List<PreferenceFieldViolation> violations = new ArrayList<>();
        TemperatureUnit temperatureUnit = resolveRequiredEnum(base.temperatureUnit(), changes.temperatureUnit(),
                TemperatureUnit::fromCode, TEMPERATURE_UNIT_FIELD, violations);
        boolean weatherAwareSuggestions = changes.weatherAwareSuggestions() instanceof ValueChange.Replace<Boolean> r
                ? r.value()
                : base.weatherAwareSuggestions();
        boolean morningReminder = changes.morningReminder() instanceof ValueChange.Replace<Boolean> r
                ? r.value()
                : base.morningReminder();
        String morningReminderTime = resolveReminderTime(base.morningReminderTime(), changes.morningReminderTime(),
                violations);
        Optional<String> clothingSize = resolveClothingSize(base.clothingSize(), changes.clothingSize(), violations);
        Optional<FitPreference> fitPreference = resolveOptionalEnum(base.fitPreference(), changes.fitPreference(),
                FitPreference::fromCode, FIT_PREFERENCE_FIELD, violations);
        if (!violations.isEmpty()) {
            throw new AppPreferencesValidationException(violations);
        }
        return new AppPreferences(
                temperatureUnit,
                weatherAwareSuggestions,
                morningReminder,
                morningReminderTime,
                clothingSize,
                fitPreference);
    }

    private static <V> V resolveRequiredEnum(V current, ValueChange<String> change,
                                             Function<String, Optional<V>> fromCode, String field,
                                             List<PreferenceFieldViolation> violations) {
        if (change instanceof ValueChange.Replace<String> replace) {
            Optional<V> parsed = fromCode.apply(replace.value());
            if (parsed.isPresent()) {
                return parsed.get();
            }
            violations.add(new PreferenceFieldViolation(field, PreferenceValueProblem.UNSUPPORTED_VALUE));
        }
        return current;
    }

    private static <V> Optional<V> resolveOptionalEnum(Optional<V> current, ValueChange<String> change,
                                                       Function<String, Optional<V>> fromCode, String field,
                                                       List<PreferenceFieldViolation> violations) {
        if (change instanceof ValueChange.Clear<?>) {
            return Optional.empty();
        }
        if (change instanceof ValueChange.Replace<String> replace) {
            Optional<V> parsed = fromCode.apply(replace.value());
            if (parsed.isPresent()) {
                return parsed;
            }
            violations.add(new PreferenceFieldViolation(field, PreferenceValueProblem.UNSUPPORTED_VALUE));
            return Optional.empty();
        }
        return current;
    }

    private static String resolveReminderTime(String current, ValueChange<String> change,
                                              List<PreferenceFieldViolation> violations) {
        if (change instanceof ValueChange.Replace<String> replace) {
            String value = replace.value();
            if (AppPreferences.isValidReminderTime(value)) {
                return value;
            }
            violations.add(new PreferenceFieldViolation(MORNING_REMINDER_TIME_FIELD,
                    PreferenceValueProblem.UNSUPPORTED_VALUE));
        }
        return current;
    }

    private static Optional<String> resolveClothingSize(Optional<String> current, ValueChange<String> change,
                                                        List<PreferenceFieldViolation> violations) {
        if (change instanceof ValueChange.Clear<?>) {
            return Optional.empty();
        }
        if (change instanceof ValueChange.Replace<String> replace) {
            String value = replace.value();
            if (AppPreferences.isValidClothingSize(value)) {
                return Optional.of(value.trim());
            }
            violations.add(new PreferenceFieldViolation(CLOTHING_SIZE_FIELD,
                    PreferenceValueProblem.UNSUPPORTED_VALUE));
            return Optional.empty();
        }
        return current;
    }
}
