package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.OutfitPieceView;
import java.util.UUID;

public record OutfitPieceResponse(
        UUID id,
        UUID itemId,
        String name,
        String role,
        String category,
        String subtype,
        String color,
        String brand,
        boolean hasPhoto) {

    static OutfitPieceResponse from(OutfitPieceView view) {
        return new OutfitPieceResponse(
                view.id(),
                view.itemId(),
                view.name(),
                view.role(),
                view.category(),
                view.subtype(),
                view.color(),
                view.brand(),
                view.hasPhoto());
    }
}
