package com.capsuleai.outfitadviceanduse.application;

import java.util.UUID;

public record OutfitPieceView(
        UUID id,
        UUID itemId,
        String name,
        String role,
        String category,
        String subtype,
        String color,
        String brand,
        boolean hasPhoto) {
}
