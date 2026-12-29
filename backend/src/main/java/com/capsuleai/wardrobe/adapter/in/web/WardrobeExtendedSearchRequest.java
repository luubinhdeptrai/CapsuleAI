package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.BrowseWardrobeService;
import com.capsuleai.wardrobe.application.WardrobeExtendedSearchCriteria;
import com.capsuleai.wardrobe.application.WardrobeSearchCriteria;
import com.capsuleai.wardrobe.application.WardrobeSortOrder;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentFit;
import com.capsuleai.wardrobe.domain.GarmentLength;
import com.capsuleai.wardrobe.domain.GarmentMaterial;
import com.capsuleai.wardrobe.domain.GarmentNeckline;
import com.capsuleai.wardrobe.domain.GarmentPattern;
import com.capsuleai.wardrobe.domain.GarmentSilhouette;
import com.capsuleai.wardrobe.domain.GarmentSleeveLength;
import com.capsuleai.wardrobe.domain.GarmentStyle;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Parses extended filter & sort query params for {@code GET /api/v1/wardrobe/garments} while keeping
 * {@link WardrobeSearchRequest} and its v1/v2 cursors untouched when no extended params are used.
 */
record WardrobeExtendedSearchRequest(
        WardrobeExtendedSearchCriteria criteria,
        int pageSize,
        int offset) {

    private static final Pattern INTEGER = Pattern.compile("-?[0-9]{1,9}");
    private static final Pattern NON_NEGATIVE_INT = Pattern.compile("[0-9]{1,9}");
    private static final Pattern FINGERPRINT = Pattern.compile("[0-9a-f]{16}");
    private static final String V3_PREFIX = "v3";

    static boolean hasExtendedParams(List<String> subtypes, List<String> materials, List<String> patterns,
                                     List<String> styles, List<String> fits, List<String> necklines,
                                     List<String> sleeveLengths, List<String> lengths, List<String> silhouettes,
                                     String sort, String cursor) {
        if (hasValues(subtypes) || hasValues(materials) || hasValues(patterns) || hasValues(styles)
                || hasValues(fits) || hasValues(necklines) || hasValues(sleeveLengths)
                || hasValues(lengths) || hasValues(silhouettes)) {
            return true;
        }
        if (sort != null && !sort.isBlank() && !sort.strip().equalsIgnoreCase(WardrobeSortOrder.NEWEST.name())) {
            return true;
        }
        return cursor != null && isV3Cursor(cursor);
    }

    static WardrobeExtendedSearchRequest parse(String query, List<String> categories, List<String> colors,
                                               List<String> subtypes, List<String> materials, List<String> patterns,
                                               List<String> styles, List<String> fits, List<String> necklines,
                                               List<String> sleeveLengths, List<String> lengths,
                                               List<String> silhouettes, String sort, String limit, String cursor) {
        List<InvalidWardrobePageException.FieldError> errors = new ArrayList<>();
        Optional<String> text = WardrobeSearchCriteria.normalizeText(query);
        if (text.isPresent()) {
            WardrobeSearchCriteria.problemOf(text.get()).ifPresent(problem -> errors.add(
                    new InvalidWardrobePageException.FieldError(WardrobeSearchRequest.QUERY,
                            problem == WardrobeSearchCriteria.TextProblem.TOO_LONG ? "OUT_OF_RANGE" : "INVALID_FORMAT")));
        }
        Set<GarmentCategory> categorySet = codes(GarmentCategory.class, "category", categories, errors);
        Set<GarmentColor> colorSet = codes(GarmentColor.class, "color", colors, errors);
        Set<GarmentSubtype> subtypeSet = codes(GarmentSubtype.class, "subtype", subtypes, errors);
        Set<GarmentMaterial> materialSet = codes(GarmentMaterial.class, "material", materials, errors);
        Set<GarmentPattern> patternSet = codes(GarmentPattern.class, "pattern", patterns, errors);
        Set<GarmentStyle> styleSet = codes(GarmentStyle.class, "style", styles, errors);
        Set<GarmentFit> fitSet = codes(GarmentFit.class, "fit", fits, errors);
        Set<GarmentNeckline> necklineSet = codes(GarmentNeckline.class, "neckline", necklines, errors);
        Set<GarmentSleeveLength> sleeveLengthSet = codes(GarmentSleeveLength.class, "sleeveLength", sleeveLengths, errors);
        Set<GarmentLength> lengthSet = codes(GarmentLength.class, "length", lengths, errors);
        Set<GarmentSilhouette> silhouetteSet = codes(GarmentSilhouette.class, "silhouette", silhouettes, errors);
        WardrobeSortOrder sortOrder = parseSort(sort, errors);
        int pageSize = pageSize(limit, errors);

        boolean conditionsValid = errors.isEmpty();
        WardrobeExtendedSearchCriteria criteria = null;
        int offset = 0;
        if (conditionsValid) {
            WardrobeSearchCriteria base = new WardrobeSearchCriteria(text, categorySet, colorSet);
            criteria = new WardrobeExtendedSearchCriteria(base, subtypeSet, materialSet, patternSet, styleSet,
                    fitSet, necklineSet, sleeveLengthSet, lengthSet, silhouetteSet, sortOrder);
            if (cursor != null) {
                Optional<Integer> decoded = decodeCursor(cursor, criteria.fingerprint(), errors);
                offset = decoded.orElse(0);
            }
        }
        if (!errors.isEmpty()) {
            throw new InvalidWardrobePageException(errors);
        }
        return new WardrobeExtendedSearchRequest(criteria, pageSize, offset);
    }

    static String encodeCursor(int offset, String fingerprint) {
        String text = V3_PREFIX + "|" + offset + "|" + fingerprint;
        return Base64.getUrlEncoder().withoutPadding().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }

    private static Optional<Integer> decodeCursor(String cursor, String expectedFingerprint,
                                                  List<InvalidWardrobePageException.FieldError> errors) {
        if (cursor.isEmpty() || cursor.length() > WardrobeCursor.MAXIMUM_LENGTH) {
            errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "INVALID_FORMAT"));
            return Optional.empty();
        }
        if (WardrobeCursor.decode(cursor).isPresent()) {
            errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "CONDITIONS_CHANGED"));
            return Optional.empty();
        }
        try {
            String decoded = new String(Base64.getUrlDecoder().decode(cursor), StandardCharsets.UTF_8);
            String[] parts = decoded.split("\\|", -1);
            if (parts.length == 4 && parts[0].equals("v2")) {
                errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "CONDITIONS_CHANGED"));
                return Optional.empty();
            }
            if (parts.length != 3 || !parts[0].equals(V3_PREFIX)
                    || !NON_NEGATIVE_INT.matcher(parts[1]).matches()
                    || !FINGERPRINT.matcher(parts[2]).matches()) {
                errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "INVALID_FORMAT"));
                return Optional.empty();
            }
            int offset = Integer.parseInt(parts[1]);
            if (!encodeCursor(offset, parts[2]).equals(cursor)) {
                errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "INVALID_FORMAT"));
                return Optional.empty();
            }
            if (!parts[2].equals(expectedFingerprint)) {
                errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "CONDITIONS_CHANGED"));
                return Optional.empty();
            }
            return Optional.of(offset);
        } catch (IllegalArgumentException invalid) {
            errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.CURSOR, "INVALID_FORMAT"));
            return Optional.empty();
        }
    }

    private static boolean isV3Cursor(String cursor) {
        try {
            String decoded = new String(Base64.getUrlDecoder().decode(cursor), StandardCharsets.UTF_8);
            return decoded.startsWith(V3_PREFIX + "|");
        } catch (IllegalArgumentException ignored) {
            return false;
        }
    }

    private static boolean hasValues(List<String> list) {
        return list != null && !list.isEmpty();
    }

    private static WardrobeSortOrder parseSort(String raw, List<InvalidWardrobePageException.FieldError> errors) {
        if (raw == null || raw.isBlank()) {
            return WardrobeSortOrder.NEWEST;
        }
        String normalized = raw.strip().toUpperCase(Locale.ROOT);
        for (WardrobeSortOrder candidate : WardrobeSortOrder.values()) {
            if (candidate.name().equals(normalized)) {
                return candidate;
            }
        }
        errors.add(new InvalidWardrobePageException.FieldError("sort", "UNSUPPORTED_VALUE"));
        return WardrobeSortOrder.NEWEST;
    }

    private static <E extends Enum<E> & ControlledValue> Set<E> codes(
            Class<E> vocabulary, String field, List<String> submitted,
            List<InvalidWardrobePageException.FieldError> errors) {
        Set<E> values = EnumSet.noneOf(vocabulary);
        if (submitted == null || submitted.isEmpty()) {
            return values;
        }
        if (submitted.size() > WardrobeSearchRequest.MAXIMUM_VALUES_PER_GROUP) {
            errors.add(new InvalidWardrobePageException.FieldError(field, "OUT_OF_RANGE"));
            return values;
        }
        boolean unsupported = false;
        for (String code : submitted) {
            Optional<E> value = ControlledValue.fromCode(vocabulary, code);
            if (value.isPresent()) {
                values.add(value.get());
            } else {
                unsupported = true;
            }
        }
        if (unsupported) {
            errors.add(new InvalidWardrobePageException.FieldError(field, "UNSUPPORTED_VALUE"));
        }
        return values;
    }

    private static int pageSize(String limit, List<InvalidWardrobePageException.FieldError> errors) {
        if (limit == null) {
            return BrowseWardrobeService.DEFAULT_PAGE_SIZE;
        }
        if (!INTEGER.matcher(limit).matches()) {
            errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.LIMIT, "INVALID_FORMAT"));
            return BrowseWardrobeService.DEFAULT_PAGE_SIZE;
        }
        int pageSize = Integer.parseInt(limit);
        if (pageSize < 1 || pageSize > BrowseWardrobeService.MAXIMUM_PAGE_SIZE) {
            errors.add(new InvalidWardrobePageException.FieldError(WardrobePageRequest.LIMIT, "OUT_OF_RANGE"));
        }
        return pageSize;
    }
}
