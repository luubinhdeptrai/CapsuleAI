package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;

public record CreateOutfitRequest(
        String title,
        String contextLabel,
        List<String> garmentIds,
        Boolean wearToday) {
}
