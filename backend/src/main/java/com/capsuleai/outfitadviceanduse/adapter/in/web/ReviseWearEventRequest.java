package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;

public record ReviseWearEventRequest(
        String outfitTitle,
        List<String> garmentIds,
        String wornOn) {
}
