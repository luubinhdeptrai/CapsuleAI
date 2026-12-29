package com.capsuleai.wardrobe.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Unconfirmed AI analysis draft derived from a staged photo upload. Never represents garment ownership;
 * a garment exists only after explicit user confirmation.
 */
public record AiPhotoDraft(
        UUID id,
        UUID ownerAccountId,
        UUID photoUploadId,
        Optional<UUID> bulkImportItemId,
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
        String materialSummary,
        boolean selected,
        Instant createdAt,
        Instant updatedAt) {

    public AiPhotoDraft {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(photoUploadId, "photoUploadId");
        Objects.requireNonNull(bulkImportItemId, "bulkImportItemId");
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
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(updatedAt, "updatedAt");
    }
}
