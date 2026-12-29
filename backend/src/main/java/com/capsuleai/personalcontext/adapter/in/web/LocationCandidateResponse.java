package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.application.LocationCandidate;

/** One geocoding search candidate. */
public record LocationCandidateResponse(String label, String city, String country, double latitude, double longitude) {

    static LocationCandidateResponse from(LocationCandidate candidate) {
        return new LocationCandidateResponse(
                candidate.label(),
                candidate.city(),
                candidate.country(),
                candidate.latitude(),
                candidate.longitude());
    }
}
