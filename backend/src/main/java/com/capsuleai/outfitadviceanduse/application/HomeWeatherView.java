package com.capsuleai.outfitadviceanduse.application;

public record HomeWeatherView(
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
}
