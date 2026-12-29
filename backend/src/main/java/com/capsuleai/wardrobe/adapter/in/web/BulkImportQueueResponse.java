package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.BulkImportReviewService.QueueRow;
import com.capsuleai.wardrobe.application.BulkImportReviewService.QueueView;
import java.util.List;
import java.util.UUID;

/** Queue progress response for GET /api/v1/wardrobe/bulk-imports/{batchId}/queue. */
public record BulkImportQueueResponse(
        UUID batchId,
        int totalCount,
        int processedCount,
        int taggedCount,
        int queuedCount,
        int estimatedSecondsLeft,
        List<BulkImportQueueRowResponse> rows) {

    public record BulkImportQueueRowResponse(
            UUID itemId,
            int position,
            UUID photoUploadId,
            String itemStatus,
            String photoState,
            String processingState,
            String detailLabel,
            UUID draftId) {
    }

    static BulkImportQueueResponse from(QueueView view) {
        return new BulkImportQueueResponse(
                view.batchId(),
                view.totalCount(),
                view.processedCount(),
                view.taggedCount(),
                view.queuedCount(),
                view.estimatedSecondsLeft(),
                view.rows().stream().map(BulkImportQueueResponse::row).toList());
    }

    private static BulkImportQueueRowResponse row(QueueRow row) {
        return new BulkImportQueueRowResponse(
                row.itemId(),
                row.position(),
                row.photoUploadId().orElse(null),
                row.itemStatus().name(),
                row.photoState().name(),
                row.processingState(),
                row.detailLabel(),
                row.draftId().orElse(null));
    }
}
