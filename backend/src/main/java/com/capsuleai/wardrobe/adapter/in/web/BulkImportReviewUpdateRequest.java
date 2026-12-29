package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.UpdateBulkImportReviewCommand;
import java.util.List;
import java.util.UUID;

/**
 * JSON body of PATCH /api/v1/wardrobe/bulk-imports/{batchId}/items/{itemId}/review. Only non-null fields
 * are updated on the item's draft.
 */
public record BulkImportReviewUpdateRequest(
        Boolean selected,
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
        String silhouette) {

    UpdateBulkImportReviewCommand toCommand(UUID ownerAccountId, String batchId, String itemId) {
        return new UpdateBulkImportReviewCommand(
                ownerAccountId,
                batchId,
                itemId,
                selected,
                category,
                subtype != null,
                subtype,
                color,
                materials != null,
                materials,
                pattern != null,
                pattern,
                styles != null,
                styles,
                fit != null,
                fit,
                neckline != null,
                neckline,
                sleeveLength != null,
                sleeveLength,
                length != null,
                length,
                silhouette != null,
                silhouette);
    }
}
