package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.GarmentDisplayNames;
import com.capsuleai.wardrobe.domain.Brand;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * One garment in the wardrobe overview: enough to recognize, filter and select it
 * (US-WAR-001 AC-01/AC-02). Category and Color are always present, so a
 * minimum-only, imageless garment is still identifiable; the client can draw a
 * category/color placeholder. No field named {@code image} is exposed here.
 */
public record GarmentSummaryResponse(
        UUID id,
        String category,
        String subtype,
        String color,
        String brand,
        String recommendationEligibility,
        String createdAt,
        boolean hasPhoto,
        String displayName,
        List<String> materials,
        String pattern,
        List<String> styles,
        String fit,
        String neckline,
        String sleeveLength,
        String length,
        String silhouette,
        String revision) {

    static GarmentSummaryResponse from(Garment garment) {
        GarmentProfile profile = garment.profile();
        return new GarmentSummaryResponse(
                garment.id(),
                profile.category().name(),
                profile.subtype().map(GarmentSubtype::name).orElse(null),
                profile.color().name(),
                profile.brand().map(Brand::value).orElse(null),
                GarmentResponse.ELIGIBILITY_NOT_EVALUATED,
                garment.createdAt().toString(),
                garment.photo().isPresent(),
                GarmentDisplayNames.from(profile),
                profile.materials().stream().map(Enum::name).toList(),
                code(profile.pattern()),
                profile.styles().stream().map(Enum::name).toList(),
                code(profile.fit()),
                code(profile.neckline()),
                code(profile.sleeveLength()),
                code(profile.length()),
                code(profile.silhouette()),
                Long.toString(garment.revision()));
    }

    private static String code(Optional<? extends ControlledValue> value) {
        return value.map(ControlledValue::name).orElse(null);
    }
}
