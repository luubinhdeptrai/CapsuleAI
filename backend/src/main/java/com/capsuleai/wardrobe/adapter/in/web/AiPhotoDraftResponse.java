package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.domain.AiPhotoDraft;
import com.capsuleai.wardrobe.domain.ControlledValue;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Response representation of an unconfirmed AI garment photo draft. */
public record AiPhotoDraftResponse(
        UUID id,
        UUID photoUploadId,
        UUID bulkImportItemId,
        String status,
        String flagLabel,
        BigDecimal matchConfidence,
        String proposedCategory,
        String proposedSubtype,
        String proposedColor,
        List<String> proposedMaterials,
        String proposedPattern,
        List<String> proposedStyles,
        String proposedFit,
        String proposedNeckline,
        String proposedSleeveLength,
        String proposedLength,
        String proposedSilhouette,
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
