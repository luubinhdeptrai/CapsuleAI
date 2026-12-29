package com.capsuleai.outfitadviceanduse.application;

import java.util.List;

public record HomeFeedView(
        HomeWeatherView weather,
        List<OutfitView> suggestedOutfits,
        List<OutfitView> moreOutfits,
        boolean isClosetEmpty) {
}
