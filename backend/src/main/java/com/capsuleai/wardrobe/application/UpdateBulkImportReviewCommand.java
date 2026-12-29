package com.capsuleai.wardrobe.application;

import java.util.List;
import java.util.UUID;

/** Command to update draft selection or proposed attributes for a bulk import item before acceptance. */
public record UpdateBulkImportReviewCommand(
        UUID ownerAccountId,
        String batchId,
        String itemId,
        Boolean selected,
        String category,
        boolean subtypePresent,
        String subtype,
        String color,
        boolean materialsPresent,
        List<String> materials,
        boolean patternPresent,
        String pattern,
        boolean stylesPresent,
        List<String> styles,
        boolean fitPresent,
        String fit,
        boolean necklinePresent,
        String neckline,
        boolean sleeveLengthPresent,
        String sleeveLength,
        boolean lengthPresent,
        String length,
        boolean silhouettePresent,
        String silhouette) {
}
