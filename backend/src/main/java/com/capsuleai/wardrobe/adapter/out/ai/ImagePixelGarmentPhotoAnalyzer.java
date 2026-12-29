package com.capsuleai.wardrobe.adapter.out.ai;

import com.capsuleai.wardrobe.application.ports.GarmentPhotoAnalyzer;
import com.capsuleai.wardrobe.application.ports.PhotoAnalysisResult;
import com.capsuleai.wardrobe.application.ports.PhotoStorage;
import com.capsuleai.wardrobe.application.ports.StoredPhoto;
import com.capsuleai.wardrobe.domain.AiDraftStatus;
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
import com.capsuleai.wardrobe.domain.PhotoUpload;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.imageio.ImageIO;

/**
 * Pixel-based garment photo analyzer reading staged image bytes from {@link PhotoStorage}.
 * Maps dominant foreground RGB to the nearest of the 34 approved {@link GarmentColor} values, estimates
 * pattern from spatial pixel variance, and proposes category/subtype from aspect ratio while strictly
 * honoring category-specific property applicability.
 */
public final class ImagePixelGarmentPhotoAnalyzer implements GarmentPhotoAnalyzer {

    private record ColorAnchor(GarmentColor color, int r, int g, int b) {
    }

    /** Reference sRGB anchors for the 33 chromatic/neutral colors (COLORFUL is detected from color spread). */
    private static final List<ColorAnchor> COLOR_ANCHORS = List.of(
            new ColorAnchor(GarmentColor.WHITE, 245, 245, 245),
            new ColorAnchor(GarmentColor.IVORY, 245, 240, 220),
            new ColorAnchor(GarmentColor.BEIGE, 220, 200, 170),
            new ColorAnchor(GarmentColor.LIGHT_GRAY, 195, 195, 198),
            new ColorAnchor(GarmentColor.DARK_GRAY, 90, 92, 96),
            new ColorAnchor(GarmentColor.BLACK, 25, 25, 28),
            new ColorAnchor(GarmentColor.LIGHT_YELLOW, 250, 240, 165),
            new ColorAnchor(GarmentColor.YELLOW, 240, 210, 45),
            new ColorAnchor(GarmentColor.TURMERIC, 215, 160, 30),
            new ColorAnchor(GarmentColor.ORANGE, 235, 125, 35),
            new ColorAnchor(GarmentColor.CORAL, 240, 125, 110),
            new ColorAnchor(GarmentColor.RED, 200, 35, 40),
            new ColorAnchor(GarmentColor.PINK, 240, 170, 190),
            new ColorAnchor(GarmentColor.HOT_PINK, 230, 50, 140),
            new ColorAnchor(GarmentColor.LIGHT_GREEN, 160, 220, 150),
            new ColorAnchor(GarmentColor.GREEN, 50, 145, 70),
            new ColorAnchor(GarmentColor.OLIVE, 120, 125, 65),
            new ColorAnchor(GarmentColor.DARK_OLIVE, 70, 80, 45),
            new ColorAnchor(GarmentColor.TEAL, 35, 130, 135),
            new ColorAnchor(GarmentColor.KHAKI, 190, 175, 125),
            new ColorAnchor(GarmentColor.CYAN, 40, 195, 215),
            new ColorAnchor(GarmentColor.SKY_BLUE, 135, 195, 235),
            new ColorAnchor(GarmentColor.BLUE, 45, 95, 200),
            new ColorAnchor(GarmentColor.NAVY, 25, 40, 85),
            new ColorAnchor(GarmentColor.LAVENDER, 190, 165, 220),
            new ColorAnchor(GarmentColor.PURPLE, 115, 55, 150),
            new ColorAnchor(GarmentColor.BURGUNDY, 120, 28, 48),
            new ColorAnchor(GarmentColor.CAMEL, 195, 150, 95),
            new ColorAnchor(GarmentColor.BROWN, 130, 82, 48),
            new ColorAnchor(GarmentColor.DARK_BROWN, 72, 45, 28),
            new ColorAnchor(GarmentColor.MAGENTA, 195, 35, 135),
            new ColorAnchor(GarmentColor.GOLD, 212, 175, 55),
            new ColorAnchor(GarmentColor.SILVER, 175, 180, 188)
    );

    private final PhotoStorage photoStorage;

    public ImagePixelGarmentPhotoAnalyzer(PhotoStorage photoStorage) {
        this.photoStorage = Objects.requireNonNull(photoStorage, "photoStorage");
    }

    @Override
    public PhotoAnalysisResult analyze(PhotoUpload photoUpload) {
        Optional<StoredPhoto> stored = photoStorage.open(photoUpload.objectKey());
        if (stored.isEmpty()) {
            return failed("Photo bytes unavailable");
        }
        BufferedImage image;
        try (StoredPhoto photo = stored.get()) {
            image = ImageIO.read(photo.content());
        } catch (IOException unreadable) {
            return failed("Photo could not be decoded");
        }
        if (image == null || image.getWidth() < 1 || image.getHeight() < 1) {
            return failed("Photo could not be decoded");
        }
        return analyzePixels(image);
    }

    PhotoAnalysisResult analyzePixels(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        // Focus on the central 60% crop to minimize uniform background bias.
        int startX = width > 10 ? width / 5 : 0;
        int endX = width > 10 ? width - width / 5 : width;
        int startY = height > 10 ? height / 5 : 0;
        int endY = height > 10 ? height - height / 5 : height;

        int stepX = Math.max(1, (endX - startX) / 48);
        int stepY = Math.max(1, (endY - startY) / 48);

        long sumR = 0;
        long sumG = 0;
        long sumB = 0;
        long sumLuma = 0;
        long sumLumaSq = 0;
        long sumRSq = 0;
        long sumGSq = 0;
        long sumBSq = 0;
        long rowDiff = 0;
        long colDiff = 0;
        int diffSamples = 0;
        int samples = 0;

        for (int y = startY; y < endY; y += stepY) {
            for (int x = startX; x < endX; x += stepX) {
                int rgb = image.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                int luma = (299 * r + 587 * g + 114 * b) / 1000;
                sumR += r;
                sumG += g;
                sumB += b;
                sumRSq += (long) r * r;
                sumGSq += (long) g * g;
                sumBSq += (long) b * b;
                sumLuma += luma;
                sumLumaSq += (long) luma * luma;
                samples++;

                if (x + stepX < endX && y + stepY < endY) {
                    int rightRgb = image.getRGB(x + stepX, y);
                    int downRgb = image.getRGB(x, y + stepY);
                    int rightLuma = (299 * ((rightRgb >> 16) & 0xFF) + 587 * ((rightRgb >> 8) & 0xFF)
                            + 114 * (rightRgb & 0xFF)) / 1000;
                    int downLuma = (299 * ((downRgb >> 16) & 0xFF) + 587 * ((downRgb >> 8) & 0xFF)
                            + 114 * (downRgb & 0xFF)) / 1000;
                    colDiff += Math.abs(rightLuma - luma);
                    rowDiff += Math.abs(downLuma - luma);
                    diffSamples++;
                }
            }
        }

        if (samples == 0) {
            return failed("Photo contains no readable pixels");
        }

        double meanR = (double) sumR / samples;
        double meanG = (double) sumG / samples;
        double meanB = (double) sumB / samples;
        double meanLuma = (double) sumLuma / samples;

        double varR = Math.max(0, (double) sumRSq / samples - meanR * meanR);
        double varG = Math.max(0, (double) sumGSq / samples - meanG * meanG);
        double varB = Math.max(0, (double) sumBSq / samples - meanB * meanB);
        double colorStd = Math.sqrt((varR + varG + varB) / 3.0);
        double lumaStd = Math.sqrt(Math.max(0, (double) sumLumaSq / samples - meanLuma * meanLuma));

        double avgColDiff = diffSamples == 0 ? 0 : (double) colDiff / diffSamples;
        double avgRowDiff = diffSamples == 0 ? 0 : (double) rowDiff / diffSamples;

        GarmentColor color = classifyColor(meanR, meanG, meanB, colorStd, varR, varG, varB);
        GarmentPattern pattern = classifyPattern(lumaStd, avgColDiff, avgRowDiff);

        double ratio = (double) height / width;
        GarmentCategory category;
        GarmentSubtype subtype;
        Optional<GarmentFit> fit = Optional.empty();
        Optional<GarmentNeckline> neckline = Optional.empty();
        Optional<GarmentSleeveLength> sleeveLength = Optional.empty();
        Optional<GarmentLength> length = Optional.empty();
        Optional<GarmentSilhouette> silhouette = Optional.empty();
        List<GarmentMaterial> materials;
        List<GarmentStyle> styles;

        if (ratio < 0.72) {
            category = GarmentCategory.SHOES;
            subtype = GarmentSubtype.SNEAKERS;
            materials = List.of(GarmentMaterial.LEATHER);
            styles = List.of(GarmentStyle.CASUAL);
        } else if (ratio <= 1.25) {
            category = GarmentCategory.TOPS;
            subtype = GarmentSubtype.T_SHIRTS;
            fit = Optional.of(GarmentFit.REGULAR);
            neckline = Optional.of(GarmentNeckline.ROUND);
            sleeveLength = Optional.of(GarmentSleeveLength.SHORT_SLEEVE);
            length = Optional.of(GarmentLength.HIP);
            materials = List.of(GarmentMaterial.COTTON);
            styles = List.of(GarmentStyle.CASUAL, GarmentStyle.MINIMALIST);
        } else if (ratio <= 1.65) {
            category = GarmentCategory.PANTS;
            subtype = GarmentSubtype.TROUSERS;
            length = Optional.of(GarmentLength.LONG);
            silhouette = Optional.of(GarmentSilhouette.TAPERED);
            materials = color == GarmentColor.BLUE || color == GarmentColor.NAVY
                    ? List.of(GarmentMaterial.DENIM) : List.of(GarmentMaterial.COTTON);
            styles = List.of(GarmentStyle.CLASSIC, GarmentStyle.CASUAL);
        } else {
            category = GarmentCategory.DRESSES_JUMPSUITS;
            subtype = GarmentSubtype.DAY_DRESS;
            materials = List.of(GarmentMaterial.VISCOSE);
            styles = List.of(GarmentStyle.CLASSIC, GarmentStyle.FEMININE);
        }

        double rawConfidence = 0.86;
        if (Math.min(width, height) < 512) {
            rawConfidence -= 0.14;
        }
        if (color == GarmentColor.COLORFUL) {
            rawConfidence -= 0.18;
        } else if (colorStd > 65) {
            rawConfidence -= 0.12;
        }
        if (pattern != GarmentPattern.SOLID) {
            rawConfidence -= 0.06;
        }
        double clamped = Math.max(0.45, Math.min(0.95, rawConfidence));
        BigDecimal confidence = BigDecimal.valueOf(clamped).setScale(3, RoundingMode.HALF_UP);

        AiDraftStatus status = clamped < 0.70 ? AiDraftStatus.FLAGGED : AiDraftStatus.READY;
        Optional<String> flagLabel = Optional.empty();
        if (status == AiDraftStatus.FLAGGED) {
            flagLabel = Optional.of(color == GarmentColor.COLORFUL ? "Multiple colors detected" : "Low confidence");
        }

        List<String> tags = new ArrayList<>();
        tags.add(color.label());
        tags.add(subtype.label());
        tags.add(pattern.label());
        styles.stream().findFirst().ifPresent(style -> tags.add(style.label()));

        String materialSummary = "Likely " + materials.getFirst().label() + " · " + pattern.label();

        return new PhotoAnalysisResult(
                status,
                flagLabel,
                confidence,
                category,
                Optional.of(subtype),
                color,
                materials,
                Optional.of(pattern),
                styles,
                fit,
                neckline,
                sleeveLength,
                length,
                silhouette,
                tags,
                materialSummary);
    }

    static GarmentColor classifyColor(double meanR, double meanG, double meanB, double colorStd,
                                      double varR, double varG, double varB) {
        double maxChannelSpread = Math.max(Math.sqrt(varR), Math.max(Math.sqrt(varG), Math.sqrt(varB)));
        double channelBalance = Math.abs(Math.sqrt(varR) - Math.sqrt(varG))
                + Math.abs(Math.sqrt(varG) - Math.sqrt(varB));
        if (colorStd > 68 && maxChannelSpread > 60 && channelBalance > 10) {
            return GarmentColor.COLORFUL;
        }
        GarmentColor best = GarmentColor.BLACK;
        double bestDist = Double.MAX_VALUE;
        for (ColorAnchor anchor : COLOR_ANCHORS) {
            double dr = meanR - anchor.r();
            double dg = meanG - anchor.g();
            double db = meanB - anchor.b();
            double dist = dr * dr + dg * dg + db * db;
            if (dist < bestDist) {
                bestDist = dist;
                best = anchor.color();
            }
        }
        return best;
    }

    static GarmentPattern classifyPattern(double lumaStd, double avgColDiff, double avgRowDiff) {
        if (lumaStd < 18 && avgColDiff < 12 && avgRowDiff < 12) {
            return GarmentPattern.SOLID;
        }
        double directionalRatio = (avgColDiff + 1.0) / (avgRowDiff + 1.0);
        if (directionalRatio > 1.8 || directionalRatio < 0.55) {
            return GarmentPattern.STRIPED;
        }
        if (avgColDiff > 24 && avgRowDiff > 24) {
            return GarmentPattern.PLAID;
        }
        return GarmentPattern.ABSTRACT;
    }

    private static PhotoAnalysisResult failed(String reason) {
        return new PhotoAnalysisResult(
                AiDraftStatus.FAILED,
                Optional.of(reason),
                new BigDecimal("0.000"),
                GarmentCategory.TOPS,
                Optional.empty(),
                GarmentColor.BLACK,
                List.of(),
                Optional.empty(),
                List.of(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                List.of(),
                "Analysis unavailable");
    }
}
