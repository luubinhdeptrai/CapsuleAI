package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.api.CurrentWardrobeModelInputs;
import com.capsuleai.wardrobe.api.GarmentModelInput;
import com.capsuleai.wardrobe.application.ports.GarmentRepository;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Implements the published {@link CurrentWardrobeModelInputs}. Read-only.
 *
 * <p>The approved labels equal the model's labels except for the cases in {@link #slot} and {@link #subtype}.
 * The model was trained with a single dress subtype, so all ten approved ones become that one here; the
 * garment itself keeps the subtype the user chose. Style, Brand and Price are not garment inputs of the model.
 */
public final class CurrentWardrobeModelInputsService implements CurrentWardrobeModelInputs {

    private static final String MODEL_DRESSES_JUMPSUITS = "Dresses / Jumpsuits";
    private static final String MODEL_TANKS_AND_CAMIS = "Tanks & Camils";

    private final GarmentRepository garments;

    public CurrentWardrobeModelInputsService(GarmentRepository garments) {
        this.garments = Objects.requireNonNull(garments, "garments");
    }

    @Override
    public List<GarmentModelInput> findAll(UUID accountId) {
        Objects.requireNonNull(accountId, "accountId");
        // One statement, so the whole wardrobe is one consistent snapshot.
        return garments.findCurrentByOwner(accountId, Optional.empty(), Integer.MAX_VALUE).stream()
                .map(CurrentWardrobeModelInputsService::translate)
                .toList();
    }

    static GarmentModelInput translate(Garment garment) {
        GarmentProfile profile = garment.profile();
        Map<String, List<String>> properties = new LinkedHashMap<>();
        properties.put("color", List.of(profile.color().label()));
        putIfPresent(properties, "material", profile.materials());
        putIfPresent(properties, "pattern", profile.pattern().stream().toList());
        putIfPresent(properties, "top_fit", profile.fit().stream().toList());
        putIfPresent(properties, "top_neckline", profile.neckline().stream().toList());
        putIfPresent(properties, "top_sleeve_length", profile.sleeveLength().stream().toList());
        // Length applies only to Tops and Pants; the model keeps the two lists in separate groups.
        putIfPresent(properties, profile.category() == GarmentCategory.PANTS ? "pant_length" : "top_length",
                profile.length().stream().toList());
        putIfPresent(properties, "pant_silhouette", profile.silhouette().stream().toList());
        return new GarmentModelInput(garment.id(), slot(profile.category()),
                profile.subtype().map(CurrentWardrobeModelInputsService::subtype).orElse(null), properties);
    }

    private static String slot(GarmentCategory category) {
        return category == GarmentCategory.DRESSES_JUMPSUITS ? MODEL_DRESSES_JUMPSUITS : category.label();
    }

    private static String subtype(GarmentSubtype subtype) {
        if (subtype.category() == GarmentCategory.DRESSES_JUMPSUITS) {
            return MODEL_DRESSES_JUMPSUITS;
        }
        return subtype == GarmentSubtype.TANKS_AND_CAMIS ? MODEL_TANKS_AND_CAMIS : subtype.label();
    }

    private static void putIfPresent(Map<String, List<String>> properties, String group,
                                     Collection<? extends ControlledValue> values) {
        if (!values.isEmpty()) {
            properties.put(group, values.stream().map(ControlledValue::label).toList());
        }
    }
}
