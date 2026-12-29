package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.OutfitFieldViolation;
import com.capsuleai.outfitadviceanduse.application.OutfitValidationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Shared validation helpers ensuring required/format errors fail with 400 BEFORE any DB or 404 lookup. */
final class WebValidation {

    private WebValidation() {
    }

    static String requireNonBlank(List<OutfitFieldViolation> errors, String field, String value) {
        if (value == null || value.isBlank()) {
            errors.add(new OutfitFieldViolation(field, "REQUIRED"));
            return null;
        }
        return value.trim();
    }

    static List<UUID> requireUuidList(List<OutfitFieldViolation> errors, String field, List<String> rawIds) {
        if (rawIds == null || rawIds.isEmpty()) {
            errors.add(new OutfitFieldViolation(field, "REQUIRED"));
            return List.of();
        }
        List<UUID> parsed = new ArrayList<>();
        for (String raw : rawIds) {
            if (raw == null || raw.isBlank()) {
                errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
                return List.of();
            }
            try {
                parsed.add(UUID.fromString(raw.trim()));
            } catch (IllegalArgumentException e) {
                errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
                return List.of();
            }
        }
        return parsed.stream().distinct().toList();
    }

    static UUID parseOptionalUuid(List<OutfitFieldViolation> errors, String field, String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            return UUID.fromString(raw.trim());
        } catch (IllegalArgumentException e) {
            errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
            return null;
        }
    }

    static UUID requirePathUuid(String field, String raw) {
        if (raw == null || raw.isBlank()) {
            throw OutfitValidationException.single(field, "REQUIRED");
        }
        try {
            return UUID.fromString(raw.trim());
        } catch (IllegalArgumentException e) {
            throw OutfitValidationException.single(field, "INVALID_FORMAT");
        }
    }

    static LocalDate requireIsoDate(List<OutfitFieldViolation> errors, String field, String raw) {
        if (raw == null || raw.isBlank()) {
            errors.add(new OutfitFieldViolation(field, "REQUIRED"));
            return null;
        }
        try {
            return LocalDate.parse(raw.trim());
        } catch (DateTimeParseException e) {
            errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
            return null;
        }
    }

    static LocalDate parseOptionalIsoDate(List<OutfitFieldViolation> errors, String field, String raw) {
        if (raw == null) {
            return null;
        }
        if (raw.isBlank()) {
            errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
            return null;
        }
        try {
            return LocalDate.parse(raw.trim());
        } catch (DateTimeParseException e) {
            errors.add(new OutfitFieldViolation(field, "INVALID_FORMAT"));
            return null;
        }
    }

    static void throwIfAny(List<OutfitFieldViolation> errors) {
        if (!errors.isEmpty()) {
            throw new OutfitValidationException(errors);
        }
    }
}
