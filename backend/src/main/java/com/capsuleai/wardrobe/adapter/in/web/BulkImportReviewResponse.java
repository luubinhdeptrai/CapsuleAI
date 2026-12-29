package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.BulkImportReviewService.ReviewItemView;
import com.capsuleai.wardrobe.application.BulkImportReviewService.ReviewView;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/** AI review listing for GET /api/v1/wardrobe/bulk-imports/{batchId}/review. */
public record BulkImportReviewResponse(UUID batchId, List<BulkImportReviewItemResponse> items) {

    public record BulkImportReviewItemResponse(
            UUID itemId,
            int position,
            UUID photoUploadId,
            String itemStatus,
            String revision,
            boolean selected,
            String reviewStatus,
            String flagLabel,
            BigDecimal matchConfidence,
            AiPhotoDraftResponse draft) {

        static BulkImportReviewItemResponse from(ReviewItemView view) {
            return new BulkImportReviewItemResponse(
                    view.itemId(),
                    view.position(),
                    view.photoUploadId().orElse(null),
                    view.itemStatus().name(),
                    Long.toString(view.revision()),
                    view.selected(),
                    view.reviewStatus(),
                    view.flagLabel().orElse(null),
                    view.matchConfidence().orElse(null),
                    view.draft().map(AiPhotoDraftResponse::from).orElse(null));
        }
    }

    static BulkImportReviewResponse from(ReviewView view) {
        return new BulkImportReviewResponse(
                view.batchId(),
                view.items().stream().map(BulkImportReviewItemResponse::from).toList());
    }
}
