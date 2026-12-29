package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.AcceptBulkImportBatchCommand;
import com.capsuleai.wardrobe.application.AcceptBulkImportBatchCommand.BatchItemEntry;
import com.capsuleai.wardrobe.application.GarmentValues;
import java.util.List;
import java.util.UUID;

/** JSON body of POST /api/v1/wardrobe/bulk-imports/{batchId}/acceptance. */
public record BulkImportBatchAcceptanceRequest(
        Boolean confirmed,
        List<BulkImportBatchItemRequest> items) {

    public record BulkImportBatchItemRequest(
            String itemId,
            String expectedRevision,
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
            String brand,
            PriceRequest price) {

        BatchItemEntry toEntry() {
            GarmentValues values = new GarmentValues(category, subtype, color, materials, pattern, styles, fit,
                    neckline, sleeveLength, length, silhouette, brand,
                    price == null ? null : price.amount(),
                    price == null ? null : price.currency());
            return new BatchItemEntry(itemId, expectedRevision, values);
        }
    }

    AcceptBulkImportBatchCommand toCommand(UUID ownerAccountId, String batchId) {
        List<BatchItemEntry> entries = items == null ? null
                : items.stream().map(item -> item == null ? null : item.toEntry()).toList();
        return new AcceptBulkImportBatchCommand(ownerAccountId, batchId, confirmed, entries);
    }
}
