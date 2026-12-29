package com.capsuleai.wardrobe.application;

import java.util.UUID;

/** Command to replace (or attach when absent) a garment's photo after explicit user confirmation. */
public record ReplaceGarmentPhotoCommand(
        UUID ownerAccountId,
        String garmentId,
        String photoUploadId,
        String expectedRevision,
        Boolean confirmed) {
}
