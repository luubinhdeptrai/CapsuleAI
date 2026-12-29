package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.application.ports.AppPreferencesRepository;
import com.capsuleai.personalcontext.domain.AppPreferences;
import com.capsuleai.personalcontext.domain.AppPreferencesProfile;
import com.capsuleai.personalcontext.domain.FitPreference;
import com.capsuleai.personalcontext.domain.PreferenceValueProblem;
import com.capsuleai.personalcontext.domain.TemperatureUnit;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviseAppPreferencesServiceTest {

    private static final Instant NOW = Instant.parse("2026-12-01T10:00:00Z");

    @Test
    void requiresExpectedRevisionBeforeLookup() {
        InMemoryAppPreferencesRepository repo = new InMemoryAppPreferencesRepository();
        ReviseAppPreferencesService service = new ReviseAppPreferencesService(
                repo, new ImmediatePersonalContextTransactions(), Clock.fixed(NOW, ZoneOffset.UTC));

        AppPreferencesChanges changes = new AppPreferencesChanges(
                ValueChange.replace("FAHRENHEIT"),
                ValueChange.keep(),
                ValueChange.keep(),
                ValueChange.keep(),
                ValueChange.keep(),
                ValueChange.keep());

        assertThatThrownBy(() -> service.revise(new ReviseAppPreferencesCommand(
                UUID.randomUUID(), new ExpectedRevision.Missing(), changes)))
                .isInstanceOf(AppPreferencesValidationException.class)
                .satisfies(ex -> assertThat(((AppPreferencesValidationException) ex).violations())
                        .containsExactly(new PreferenceFieldViolation("expectedRevision", PreferenceValueProblem.REQUIRED)));
        assertThat(repo.findCalls).isZero();
    }

    @Test
    void createsRevisesClearsNullableFieldsAndRejectsStaleRevision() {
        InMemoryAppPreferencesRepository repo = new InMemoryAppPreferencesRepository();
        ReviseAppPreferencesService service = new ReviseAppPreferencesService(
                repo, new ImmediatePersonalContextTransactions(), Clock.fixed(NOW, ZoneOffset.UTC));
        UUID owner = UUID.randomUUID();

        AppPreferencesRevision created = service.revise(new ReviseAppPreferencesCommand(
                owner,
                new ExpectedRevision.Unset(),
                new AppPreferencesChanges(
                        ValueChange.replace("FAHRENHEIT"),
                        ValueChange.replace(false),
                        ValueChange.replace(true),
                        ValueChange.replace("07:30"),
                        ValueChange.replace("M"),
                        ValueChange.replace("SLIM"))));
        assertThat(created.changed()).isTrue();
        assertThat(created.profile()).isPresent();
        assertThat(created.profile().get().revision()).isEqualTo(1L);
        assertThat(created.profile().get().values().temperatureUnit()).isEqualTo(TemperatureUnit.FAHRENHEIT);
        assertThat(created.profile().get().values().fitPreference()).contains(FitPreference.SLIM);

        AppPreferencesRevision cleared = service.revise(new ReviseAppPreferencesCommand(
                owner,
                ExpectedRevision.ofToken("1"),
                new AppPreferencesChanges(
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.clear(),
                        ValueChange.clear())));
        assertThat(cleared.profile().get().revision()).isEqualTo(2L);
        assertThat(cleared.profile().get().values().clothingSize()).isEmpty();
        assertThat(cleared.profile().get().values().fitPreference()).isEmpty();
        assertThat(cleared.profile().get().values().temperatureUnit()).isEqualTo(TemperatureUnit.FAHRENHEIT);

        assertThatThrownBy(() -> service.revise(new ReviseAppPreferencesCommand(
                owner,
                ExpectedRevision.ofToken("1"),
                new AppPreferencesChanges(
                        ValueChange.replace("CELSIUS"),
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.keep(),
                        ValueChange.keep()))))
                .isInstanceOf(AppPreferencesRevisionConflictException.class);
    }

    private static final class InMemoryAppPreferencesRepository implements AppPreferencesRepository {
        private final Map<UUID, AppPreferencesProfile> store = new HashMap<>();
        int findCalls = 0;

        @Override
        public Optional<AppPreferencesProfile> find(UUID ownerAccountId) {
            findCalls++;
            return Optional.ofNullable(store.get(ownerAccountId));
        }

        @Override
        public boolean createIfAbsent(AppPreferencesProfile profile) {
            return store.putIfAbsent(profile.ownerAccountId(), profile) == null;
        }

        @Override
        public boolean reviseIfCurrentAt(UUID ownerAccountId, long expectedRevision, AppPreferences values,
                                         Instant updatedAt) {
            AppPreferencesProfile existing = store.get(ownerAccountId);
            if (existing == null || existing.revision() != expectedRevision) {
                return false;
            }
            store.put(ownerAccountId, existing.revisedTo(values, updatedAt));
            return true;
        }
    }
}
