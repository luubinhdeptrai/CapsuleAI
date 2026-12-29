package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;

public record WearTodayRequest(
        String outfitId,
        String outfitTitle,
        List<String> garmentIds) {
}
