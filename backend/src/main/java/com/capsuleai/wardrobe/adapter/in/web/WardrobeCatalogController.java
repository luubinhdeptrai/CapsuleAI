package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.CatalogService;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Protected read-only internal garment catalog API. */
@RestController
@RequestMapping("/api/v1/wardrobe/catalog")
public class WardrobeCatalogController {

    private static final Pattern INTEGER = Pattern.compile("-?[0-9]{1,9}");

    private final CatalogService catalogService;

    public WardrobeCatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public CatalogSearchResponse search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "limit", required = false) String limit) {
        List<InvalidWardrobePageException.FieldError> errors = new ArrayList<>();
        Optional<String> normalizedQuery = query == null || query.isBlank()
                ? Optional.empty() : Optional.of(query.strip());
        Set<GarmentCategory> categories = parseCategory(category, errors);
        int parsedLimit = parseLimit(limit, errors);
        if (!errors.isEmpty()) {
            throw new InvalidWardrobePageException(errors);
        }
        return CatalogSearchResponse.from(catalogService.search(normalizedQuery, categories, parsedLimit));
    }

    @GetMapping("/{catalogItemId}")
    public CatalogItemResponse getById(@PathVariable String catalogItemId) {
        return CatalogItemResponse.from(catalogService.getById(catalogItemId));
    }

    private static Set<GarmentCategory> parseCategory(String raw, List<InvalidWardrobePageException.FieldError> errors) {
        if (raw == null || raw.isBlank()) {
            return Set.of();
        }
        String normalized = raw.strip().toUpperCase(Locale.ROOT);
        if (normalized.equals("ALL")) {
            return Set.of();
        }
        if (normalized.equals("BOTTOMS")) {
            return EnumSet.of(GarmentCategory.PANTS, GarmentCategory.SKIRTS);
        }
        Optional<GarmentCategory> matched = ControlledValue.fromCode(GarmentCategory.class, normalized);
        if (matched.isEmpty()) {
            errors.add(new InvalidWardrobePageException.FieldError("category", "UNSUPPORTED_VALUE"));
            return Set.of();
        }
        return EnumSet.of(matched.get());
    }

    private static int parseLimit(String raw, List<InvalidWardrobePageException.FieldError> errors) {
        if (raw == null || raw.isBlank()) {
            return CatalogService.DEFAULT_LIMIT;
        }
        if (!INTEGER.matcher(raw.strip()).matches()) {
            errors.add(new InvalidWardrobePageException.FieldError("limit", "INVALID_FORMAT"));
            return CatalogService.DEFAULT_LIMIT;
        }
        int value = Integer.parseInt(raw.strip());
        if (value < 1 || value > CatalogService.MAX_LIMIT) {
            errors.add(new InvalidWardrobePageException.FieldError("limit", "OUT_OF_RANGE"));
            return CatalogService.DEFAULT_LIMIT;
        }
        return value;
    }
}
