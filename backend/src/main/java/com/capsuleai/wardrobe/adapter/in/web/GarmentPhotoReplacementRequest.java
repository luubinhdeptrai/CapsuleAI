package com.capsuleai.wardrobe.adapter.in.web;

import com.capsuleai.wardrobe.application.ReplaceGarmentPhotoCommand;
import java.util.UUID;

/** JSON body of POST /api/v1/wardrobe/garments/{garmentId}/photo-replacement. */
public record GarmentPhotoReplacementRequest(String photoUploadId, String expectedRevision, Boolean confirmed) {

    ReplaceGarmentPhotoCommand toCommand(UUID ownerAccountId, String garmentId) {
        return new ReplaceGarmentPhotoCommand(ownerAccountId, garmentId, photoUploadId, expectedRevision, confirmed);
    }
}
