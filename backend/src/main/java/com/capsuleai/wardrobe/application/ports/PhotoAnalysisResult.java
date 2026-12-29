package com.capsuleai.wardrobe.application.ports;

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
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Structured, unconfirmed proposal produced by a {@link GarmentPhotoAnalyzer}. */
public record PhotoAnalysisResult(
        AiDraftStatus status,
        Optional<String> flagLabel,
        BigDecimal matchConfidence,
        GarmentCategory proposedCategory,
        Optional<GarmentSubtype> proposedSubtype,
        GarmentColor proposedColor,
        List<GarmentMaterial> proposedMaterials,
        Optional<GarmentPattern> proposedPattern,
        List<GarmentStyle> proposedStyles,
        Optional<GarmentFit> proposedFit,
        Optional<GarmentNeckline> proposedNeckline,
        Optional<GarmentSleeveLength> proposedSleeveLength,
        Optional<GarmentLength> proposedLength,
        Optional<GarmentSilhouette> proposedSilhouette,
        List<String> detectedTags,
        String materialSummary) {

    public PhotoAnalysisResult {
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(flagLabel, "flagLabel");
        Objects.requireNonNull(matchConfidence, "matchConfidence");
        Objects.requireNonNull(proposedCategory, "proposedCategory");
        Objects.requireNonNull(proposedSubtype, "proposedSubtype");
        Objects.requireNonNull(proposedColor, "proposedColor");
        proposedMaterials = List.copyOf(Objects.requireNonNull(proposedMaterials, "proposedMaterials"));
        Objects.requireNonNull(proposedPattern, "proposedPattern");
        proposedStyles = List.copyOf(Objects.requireNonNull(proposedStyles, "proposedStyles"));
        Objects.requireNonNull(proposedFit, "proposedFit");
        Objects.requireNonNull(proposedNeckline, "proposedNeckline");
        Objects.requireNonNull(proposedSleeveLength, "proposedSleeveLength");
        Objects.requireNonNull(proposedLength, "proposedLength");
        Objects.requireNonNull(proposedSilhouette, "proposedSilhouette");
        detectedTags = List.copyOf(Objects.requireNonNull(detectedTags, "detectedTags"));
        Objects.requireNonNull(materialSummary, "materialSummary");
    }
}
