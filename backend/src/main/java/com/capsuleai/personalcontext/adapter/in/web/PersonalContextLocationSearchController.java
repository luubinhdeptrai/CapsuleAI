package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.identity.api.AuthenticatedAccount;
import com.capsuleai.personalcontext.application.LocationValidationException;
import com.capsuleai.personalcontext.application.PreferenceFieldViolation;
import com.capsuleai.personalcontext.application.SearchLocationsService;
import com.capsuleai.personalcontext.domain.PreferenceValueProblem;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Offline geocoding search over curated global and Vietnamese cities. */
@RestController
@RequestMapping("/api/v1/personal-context/locations")
public class PersonalContextLocationSearchController {

    private final SearchLocationsService searchLocationsService;

    public PersonalContextLocationSearchController(SearchLocationsService searchLocationsService) {
        this.searchLocationsService = searchLocationsService;
    }

    @GetMapping("/search")
    public LocationSearchResponse search(@AuthenticationPrincipal AuthenticatedAccount owner,
                                         @RequestParam(name = "q", required = false) String query,
                                         @RequestParam(name = "limit", required = false, defaultValue = "5")
                                         String rawLimit) {
        int limit = parseLimit(rawLimit);
        List<LocationCandidateResponse> results = searchLocationsService.search(query, limit).stream()
                .map(LocationCandidateResponse::from)
                .toList();
        return new LocationSearchResponse(results);
    }

    private static int parseLimit(String rawLimit) {
        try {
            return Integer.parseInt(rawLimit.trim());
        } catch (RuntimeException exception) {
            throw new LocationValidationException(
                    List.of(new PreferenceFieldViolation("limit", PreferenceValueProblem.UNSUPPORTED_VALUE)));
        }
    }
}
