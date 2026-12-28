package com.capsuleai.wardrobe.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Published language: the confirmed values of one garment, as the layered OCPHN model spells them. It is one
 * entry of the {@code overrides} argument of the model's {@code apply_user_overrides}, which rejects any label
 * it does not know.
 *
 * <p>Only values the user confirmed are present. The model estimates everything else from the garment image, so
 * a missing value must stay missing rather than be replaced by a default.
 *
 * @param slot       the model's body slot
 * @param subtype    the model's subtype, or null if the user did not choose one
 * @param properties the model's property groups (for example {@code top_fit}) with their chosen labels; a group
 *                   without a confirmed value is absent
 */
public record GarmentModelInput(UUID garmentId, String slot, String subtype, Map<String, List<String>> properties) {

    public GarmentModelInput {
        Objects.requireNonNull(garmentId, "garmentId");
        Objects.requireNonNull(slot, "slot");
        Map<String, List<String>> copy = new LinkedHashMap<>();
        Objects.requireNonNull(properties, "properties").forEach((group, labels) -> copy.put(group, List.copyOf(labels)));
        properties = Collections.unmodifiableMap(copy);
    }
}
