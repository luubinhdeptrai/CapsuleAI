package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitPosition;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

/**
 * The opaque {@code cursor} of the community feed: base64url, without padding, of
 * {@code v1|<sharedAt>|<outfit id>} for the last outfit of a page. It is not an authorization:
 * every page is still limited to shared outfits.
 */
final class CommunityCursor {

    private static final String VERSION = "v1";
    private static final int MAXIMUM_LENGTH = 200;

    /** PostgreSQL cannot compare instants far outside four-digit years. */
    private static final Instant EARLIEST = Instant.parse("0001-01-01T00:00:00Z");
    private static final Instant LATEST = Instant.parse("9999-12-31T23:59:59Z");

    private CommunityCursor() {
    }

    static String encode(SharedOutfitPosition position) {
        String text = VERSION + "|" + position.sharedAt() + "|" + position.outfitId();
        return Base64.getUrlEncoder().withoutPadding().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }

    /** @return the position, or empty when the value is not a cursor this API issued */
    static Optional<SharedOutfitPosition> decode(String cursor) {
        if (cursor.length() > MAXIMUM_LENGTH) {
            return Optional.empty();
        }
        try {
            String text = new String(Base64.getUrlDecoder().decode(cursor), StandardCharsets.UTF_8);
            String[] parts = text.split("\\|", -1);
            if (parts.length != 3 || !parts[0].equals(VERSION)) {
                return Optional.empty();
            }
            Instant sharedAt = Instant.parse(parts[1]);
            if (sharedAt.isBefore(EARLIEST) || sharedAt.isAfter(LATEST)) {
                return Optional.empty();
            }
            return Optional.of(new SharedOutfitPosition(sharedAt, UUID.fromString(parts[2])));
        } catch (IllegalArgumentException | DateTimeParseException notACursor) {
            return Optional.empty();
        }
    }
}
