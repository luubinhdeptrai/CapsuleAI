package com.capsuleai.wardrobe.domain;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Read-only reference entry from the internal curated garment catalog. */
public record CatalogItem(
        UUID id,
        String slug,
        String name,
        String fullTitle,
        GarmentCategory category,
        GarmentSubtype subtype,
        GarmentColor color,
        List<GarmentMaterial> materials,
        GarmentPattern pattern,
        List<GarmentStyle> styles,
        Optional<GarmentFit> fit,
        Optional<GarmentNeckline> neckline,
        Optional<GarmentSleeveLength> sleeveLength,
        Optional<GarmentLength> length,
        Optional<GarmentSilhouette> silhouette,
        Optional<String> brand,
        String placeholderLabel,
        int popularity) {

    public CatalogItem {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(slug, "slug");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(fullTitle, "fullTitle");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(subtype, "subtype");
        Objects.requireNonNull(color, "color");
        materials = List.copyOf(Objects.requireNonNull(materials, "materials"));
        Objects.requireNonNull(pattern, "pattern");
        styles = List.copyOf(Objects.requireNonNull(styles, "styles"));
        Objects.requireNonNull(fit, "fit");
        Objects.requireNonNull(neckline, "neckline");
        Objects.requireNonNull(sleeveLength, "sleeveLength");
        Objects.requireNonNull(length, "length");
        Objects.requireNonNull(silhouette, "silhouette");
        Objects.requireNonNull(brand, "brand");
        Objects.requireNonNull(placeholderLabel, "placeholderLabel");
    }
}
