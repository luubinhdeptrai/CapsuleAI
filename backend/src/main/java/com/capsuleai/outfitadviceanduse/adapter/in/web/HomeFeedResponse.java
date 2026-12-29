package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.HomeFeedView;
import java.util.List;

public record HomeFeedResponse(
        HomeWeatherResponse weather,
        List<OutfitResponse> suggestedOutfits,
        List<OutfitResponse> moreOutfits,
        boolean isClosetEmpty) {

    static HomeFeedResponse from(HomeFeedView view) {
        return new HomeFeedResponse(
                HomeWeatherResponse.from(view.weather()),
                view.suggestedOutfits().stream().map(OutfitResponse::from).toList(),
                view.moreOutfits().stream().map(OutfitResponse::from).toList(),
                view.isClosetEmpty());
    }
}
