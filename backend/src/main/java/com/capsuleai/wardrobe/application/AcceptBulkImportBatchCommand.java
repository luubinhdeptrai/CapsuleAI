package com.capsuleai.wardrobe.application;

import java.util.List;
import java.util.UUID;

/** Command to accept multiple reviewed bulk import items atomically in one transaction. */
public record AcceptBulkImportBatchCommand(
        UUID ownerAccountId,
        String batchId,
        Boolean confirmed,
        List<BatchItemEntry> items) {

    public record BatchItemEntry(
            String itemId,
            String expectedRevision,
            GarmentValues values) {
    }
}
