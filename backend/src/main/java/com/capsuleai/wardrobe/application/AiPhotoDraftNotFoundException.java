package com.capsuleai.wardrobe.application;

/** The requested AI photo draft does not exist or is not owned by the authenticated account. */
public final class AiPhotoDraftNotFoundException extends RuntimeException {

    public AiPhotoDraftNotFoundException() {
        super("AI photo draft not found");
    }
}
