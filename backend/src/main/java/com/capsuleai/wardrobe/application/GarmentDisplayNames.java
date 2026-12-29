package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.domain.Brand;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.GarmentSubtype;

/** Derives a human-readable, never-blank display name for a garment from its confirmed profile. */
public final class GarmentDisplayNames {

    private GarmentDisplayNames() {
    }

    public static String from(GarmentProfile profile) {
        String noun = profile.subtype().map(GarmentSubtype::label).orElse(profile.category().label());
        String base = profile.color().label() + " " + noun;
        String brand = profile.brand().map(Brand::value).map(String::strip).orElse("");
        return brand.isEmpty() ? base : base + " · " + brand;
    }
}
