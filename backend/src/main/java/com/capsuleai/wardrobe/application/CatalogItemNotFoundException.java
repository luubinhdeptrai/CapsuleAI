package com.capsuleai.wardrobe.application;

/** The requested internal catalog item does not exist. */
public final class CatalogItemNotFoundException extends RuntimeException {

    public CatalogItemNotFoundException() {
        super("Catalog item not found");
    }
}
