package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.application.AppPreferencesChanges;
import com.capsuleai.personalcontext.application.ReviseAppPreferencesCommand;
import com.capsuleai.personalcontext.application.ValueChange;
import java.util.UUID;
import tools.jackson.databind.JsonNode;

/**
 * Presence-aware JSON body of {@code PATCH /api/v1/personal-context/app-preferences}.
 * Each component is a raw {@link JsonNode} so omitted, JSON {@code null}, and explicit values are distinguished.
 */
public record AppPreferencesRevisionRequest(
        JsonNode expectedRevision,
        JsonNode temperatureUnit,
        JsonNode weatherAwareSuggestions,
        JsonNode morningReminder,
        JsonNode morningReminderTime,
        JsonNode clothingSize,
        JsonNode fitPreference) {

    ReviseAppPreferencesCommand toCommand(UUID ownerAccountId) {
        return new ReviseAppPreferencesCommand(
                ownerAccountId,
                PreferencesRevisionRequest.expectedRevision(expectedRevision),
                new AppPreferencesChanges(
                        requiredString(temperatureUnit),
                        requiredBoolean(weatherAwareSuggestions),
                        requiredBoolean(morningReminder),
                        requiredString(morningReminderTime),
                        nullableString(clothingSize),
                        nullableString(fitPreference)));
    }

    private static ValueChange<String> requiredString(JsonNode node) {
        if (node == null) {
            return ValueChange.keep();
        }
        return node.isString() ? ValueChange.replace(node.stringValue()) : ValueChange.malformed();
    }

    private static ValueChange<Boolean> requiredBoolean(JsonNode node) {
        if (node == null) {
            return ValueChange.keep();
        }
        return node.isBoolean() ? ValueChange.replace(node.booleanValue()) : ValueChange.malformed();
    }

    private static ValueChange<String> nullableString(JsonNode node) {
        if (node == null) {
            return ValueChange.keep();
        }
        if (node.isNull()) {
            return ValueChange.clear();
        }
        return node.isString() ? ValueChange.replace(node.stringValue()) : ValueChange.malformed();
    }
}
