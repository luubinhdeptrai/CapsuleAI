package com.capsuleai.wardrobeintelligence.application;

/** One field-level validation violation surfaced in RFC 9457 {@code fieldErrors}. */
public record InsightFieldViolation(String field, String code) {
}
