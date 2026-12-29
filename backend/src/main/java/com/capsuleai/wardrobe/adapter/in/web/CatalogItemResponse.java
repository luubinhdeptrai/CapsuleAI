package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.domain.CatalogItem;
import com.capsuleai.wardrobe.domain.ControlledValue;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** One curated essential from the internal garment catalog. */
public record CatalogItemResponse(
        UUID id,
        String slug,
        String name,
        String fullTitle,
        String category,
        String subtype,
        String color,
        List<String> materials,
        String pattern,
        List<String> styles,
        String fit,
        String neckline,
        String sleeveLength,
        String length,
        String silhouette,
        String brand,
        String placeholderLabel,
        int popularity) {

    static CatalogItemResponse from(CatalogItem item) {
        return new CatalogItemResponse(
                item.id(),
                item.slug(),
                item.name(),
                item.fullTitle(),
                item.category().name(),
                item.subtype().name(),
                item.color().name(),
                item.materials().stream().map(Enum::name).toList(),
                item.pattern().name(),
                item.styles().stream().map(Enum::name).toList(),
                code(item.fit()),
                code(item.neckline()),
                code(item.sleeveLength()),
                code(item.length()),
                code(item.silhouette()),
                item.brand().orElse(null),
                item.placeholderLabel(),
                item.popularity());
    }

    private static String code(Optional<? extends ControlledValue> value) {
        return value.map(ControlledValue::name).orElse(null);
    }
}
