package com.capsuleai.wardrobeintelligence.application;

/** Thrown when a requested capsule gap identifier is not in the curated catalog. */
public final class GapNotFoundException extends RuntimeException {

    private final String code;

    public GapNotFoundException(String gapId) {
        super("No capsule gap found with id '" + gapId + "'.");
        this.code = "GAP_NOT_FOUND";
    }

    public String code() {
        return code;
    }
}
