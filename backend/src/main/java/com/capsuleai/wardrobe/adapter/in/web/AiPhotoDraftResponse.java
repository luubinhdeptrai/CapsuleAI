package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.domain.AiPhotoDraft;
import com.capsuleai.wardrobe.domain.ControlledValue;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * An unconfirmed AI garment photo draft. The proposed attributes use the same field names as a garment
 * and as {@link BulkImportReviewUpdateRequest}.
 */
public record AiPhotoDraftResponse(
        UUID id,
        UUID photoUploadId,
        UUID bulkImportItemId,
        String status,
        String flagLabel,
        BigDecimal matchConfidence,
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
        List<String> detectedTags,
        String materialSummary,
        boolean selected,
        String createdAt,
        String updatedAt) {

    static AiPhotoDraftResponse from(AiPhotoDraft draft) {
        return new AiPhotoDraftResponse(
                draft.id(),
                draft.photoUploadId(),
                draft.bulkImportItemId().orElse(null),
                draft.status().name(),
                draft.flagLabel().orElse(null),
                draft.matchConfidence(),
                draft.proposedCategory().name(),
                code(draft.proposedSubtype()),
                draft.proposedColor().name(),
                draft.proposedMaterials().stream().map(Enum::name).toList(),
                code(draft.proposedPattern()),
                draft.proposedStyles().stream().map(Enum::name).toList(),
                code(draft.proposedFit()),
                code(draft.proposedNeckline()),
                code(draft.proposedSleeveLength()),
                code(draft.proposedLength()),
                code(draft.proposedSilhouette()),
                draft.detectedTags(),
                draft.materialSummary(),
                draft.selected(),
                draft.createdAt().toString(),
                draft.updatedAt().toString());
    }

    private static String code(Optional<? extends ControlledValue> value) {
        return value.map(ControlledValue::name).orElse(null);
    }
}
