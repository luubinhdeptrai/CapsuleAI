package com.capsuleai.outfitadviceanduse.adapter.in.web;

import com.capsuleai.outfitadviceanduse.application.HomeWeatherView;

public record HomeWeatherResponse(
        Double tempCelsius,
        Double feelsLikeCelsius,
        String condition,
        String summary,
        String recommendation,
        String locationLabel,
        String weatherStatus,
        String attribution,
        String dateLabel,
        String greetingName) {

    static HomeWeatherResponse from(HomeWeatherView view) {
        return new HomeWeatherResponse(
                view.tempCelsius(),
                view.feelsLikeCelsius(),
                view.condition(),
                view.summary(),
                view.recommendation(),
                view.locationLabel(),
                view.weatherStatus(),
                view.attribution(),
                view.dateLabel(),
                view.greetingName());
    }
}
