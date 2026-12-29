package com.capsuleai.wardrobe.adapter.in.web;

/** JSON body of POST /api/v1/wardrobe/ai-drafts. */
public record CreateAiDraftRequest(String photoUploadId) {
}
