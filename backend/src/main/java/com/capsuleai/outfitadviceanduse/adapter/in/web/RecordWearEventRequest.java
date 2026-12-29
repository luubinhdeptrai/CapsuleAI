package com.capsuleai.outfitadviceanduse.adapter.in.web;

import java.util.List;

public record RecordWearEventRequest(
        String outfitId,
        String outfitTitle,
        List<String> garmentIds,
        String wornOn) {
}
