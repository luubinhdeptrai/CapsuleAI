package com.capsuleai.wardrobe.application;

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
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Extended wardrobe browse/filter criteria keeping {@link WardrobeSearchCriteria} and its {@code m2} cursor
 * fingerprint untouched when no extended filter or non-default sort is used.
 */
public record WardrobeExtendedSearchCriteria(
        WardrobeSearchCriteria base,
        Set<GarmentSubtype> subtypes,
        Set<GarmentMaterial> materials,
        Set<GarmentPattern> patterns,
        Set<GarmentStyle> styles,
        Set<GarmentFit> fits,
        Set<GarmentNeckline> necklines,
        Set<GarmentSleeveLength> sleeveLengths,
        Set<GarmentLength> lengths,
        Set<GarmentSilhouette> silhouettes,
        WardrobeSortOrder sortOrder) {

    public WardrobeExtendedSearchCriteria {
        Objects.requireNonNull(base, "base");
        Objects.requireNonNull(sortOrder, "sortOrder");
        subtypes = copy(GarmentSubtype.class, subtypes);
        materials = copy(GarmentMaterial.class, materials);
        patterns = copy(GarmentPattern.class, patterns);
        styles = copy(GarmentStyle.class, styles);
        fits = copy(GarmentFit.class, fits);
        necklines = copy(GarmentNeckline.class, necklines);
        sleeveLengths = copy(GarmentSleeveLength.class, sleeveLengths);
        lengths = copy(GarmentLength.class, lengths);
        silhouettes = copy(GarmentSilhouette.class, silhouettes);
    }

    public boolean usesExtendedPath() {
        return sortOrder != WardrobeSortOrder.NEWEST
                || !subtypes.isEmpty()
                || !materials.isEmpty()
                || !patterns.isEmpty()
                || !styles.isEmpty()
                || !fits.isEmpty()
                || !necklines.isEmpty()
                || !sleeveLengths.isEmpty()
                || !lengths.isEmpty()
                || !silhouettes.isEmpty();
    }

    public String fingerprint() {
        String canonical = "m3|" + base.fingerprint()
                + "|sub=" + sorted(subtypes)
                + "|mat=" + sorted(materials)
                + "|pat=" + sorted(patterns)
                + "|sty=" + sorted(styles)
                + "|fit=" + sorted(fits)
                + "|nck=" + sorted(necklines)
                + "|slv=" + sorted(sleeveLengths)
                + "|len=" + sorted(lengths)
                + "|sil=" + sorted(silhouettes)
                + "|srt=" + sortOrder.name();
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(canonical.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest).substring(0, 16);
        } catch (NoSuchAlgorithmException unavailable) {
            throw new IllegalStateException("SHA-256 is required on every Java platform", unavailable);
        }
    }

    private static <E extends Enum<E>> Set<E> copy(Class<E> type, Set<E> values) {
        if (values == null || values.isEmpty()) {
            return Collections.unmodifiableSet(EnumSet.noneOf(type));
        }
        return Collections.unmodifiableSet(EnumSet.copyOf(values));
    }

    private static String sorted(Set<? extends Enum<?>> values) {
        return values.stream().map(Enum::name).sorted().collect(Collectors.joining(","));
    }
}
