package com.capsuleai.personalcontext.application;

import com.capsuleai.personalcontext.domain.PreferenceValueProblem;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SearchLocationsServiceTest {

    private final SearchLocationsService service = new SearchLocationsService();

    @Test
    void matchesVietnameseCitiesIgnoringDiacriticsAndCase() {
        List<LocationCandidate> results = service.search("da nang", 5);
        assertThat(results).isNotEmpty();
        assertThat(results.getFirst().city()).isEqualTo("Da Nang");
        assertThat(results.getFirst().country()).isEqualTo("Vietnam");

        List<LocationCandidate> withDiacritics = service.search("Đà Nẵng", 5);
        assertThat(withDiacritics).isNotEmpty();
        assertThat(withDiacritics.getFirst().city()).isEqualTo("Da Nang");

        List<LocationCandidate> saigon = service.search("Sài Gòn", 5);
        assertThat(saigon).isNotEmpty();
        assertThat(saigon.getFirst().city()).isEqualTo("Ho Chi Minh City");
    }

    @Test
    void matchesGlobalCitiesAndRespectsLimit() {
        List<LocationCandidate> results = service.search("a", 3);
        assertThat(results).hasSize(3);

        List<LocationCandidate> lisbon = service.search("lisbon", 5);
        assertThat(lisbon).extracting(LocationCandidate::label).contains("Lisbon, Portugal");
    }

    @Test
    void returnsEmptyForNullOrBlankQuery() {
        assertThat(service.search(null, 5)).isEmpty();
        assertThat(service.search("   ", 5)).isEmpty();
    }

    @Test
    void rejectsOutOfRangeLimit() {
        assertThatThrownBy(() -> service.search("hanoi", 0))
                .isInstanceOf(LocationValidationException.class)
                .satisfies(ex -> assertThat(((LocationValidationException) ex).violations())
                        .containsExactly(new PreferenceFieldViolation("limit", PreferenceValueProblem.UNSUPPORTED_VALUE)));

        assertThatThrownBy(() -> service.search("hanoi", 11))
                .isInstanceOf(LocationValidationException.class);
    }
}
