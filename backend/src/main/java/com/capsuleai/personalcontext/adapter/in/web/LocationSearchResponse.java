package com.capsuleai.personalcontext.adapter.in.web;

import java.util.List;

/** JSON response for {@code GET /api/v1/personal-context/locations/search}. */
public record LocationSearchResponse(List<LocationCandidateResponse> results) {
}
