package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.AcceptBulkImportItemService.BatchAcceptanceResult;
import java.util.List;

/** Response of POST /api/v1/wardrobe/bulk-imports/{batchId}/acceptance. */
public record BulkImportBatchAcceptanceResponse(BulkImportResponse batch, List<GarmentResponse> acceptedGarments) {

    static BulkImportBatchAcceptanceResponse from(BatchAcceptanceResult result) {
        return new BulkImportBatchAcceptanceResponse(
                BulkImportResponse.from(result.batch()),
                result.acceptedGarments().stream().map(GarmentResponse::from).toList());
    }
}
