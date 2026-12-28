package com.capsuleai.wardrobe.api;

import java.util.List;
import java.util.UUID;

/**
 * Published Wardrobe query: the account's current garments, already translated into the vocabulary of the
 * layered OCPHN outfit model (ADA-018). Outfit advice uses this instead of Wardrobe's tables or enums (AR-03).
 */
public interface CurrentWardrobeModelInputs {

    /** @return one input per current garment, newest first; empty if the account has no current garment */
    List<GarmentModelInput> findAll(UUID accountId);
}
