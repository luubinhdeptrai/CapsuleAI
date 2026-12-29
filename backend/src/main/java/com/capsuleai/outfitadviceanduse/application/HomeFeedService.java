package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import com.capsuleai.personalcontext.api.PersonalContextSnapshot;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/** Builds the personalized Home feed combining live weather, user outfits, and evaluated looks. */
public final class HomeFeedService {

    private static final DateTimeFormatter DATE_LABEL_FORMAT =
            DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.ENGLISH);

    private final OutfitAssemblySupport assembly;
    private final Clock clock;

    public HomeFeedService(OutfitAssemblySupport assembly, Clock clock) {
        this.assembly = Objects.requireNonNull(assembly, "assembly");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public HomeFeedView getHomeFeed(UUID accountId) {
        OutfitAssemblySupport.AccountSnapshot snapshot = assembly.loadSnapshot(accountId);
        boolean closetEmpty = snapshot.currentGarments().isEmpty();

        OutfitEvaluator.Result evaluated = assembly.evaluate(snapshot, 12);
        List<OutfitView> generatedViews = evaluated.topOutfits().stream()
                .map(c -> assembly.toView(c, snapshot))
                .toList();

        List<OutfitView> userViews = snapshot.userOutfits().stream()
                .map(o -> assembly.toView(o, snapshot))
                .toList();

        List<OutfitView> allOutfits = new java.util.ArrayList<>();
        allOutfits.addAll(generatedViews);
        allOutfits.addAll(userViews);

        int split = Math.min(4, allOutfits.size());
        List<OutfitView> suggested = List.copyOf(allOutfits.subList(0, split));
        List<OutfitView> more = split < allOutfits.size()
                ? List.copyOf(allOutfits.subList(split, Math.min(12, allOutfits.size())))
                : List.of();

        HomeWeatherView weather = buildWeatherView(snapshot, closetEmpty);
        return new HomeFeedView(weather, suggested, more, closetEmpty);
    }

    private HomeWeatherView buildWeatherView(OutfitAssemblySupport.AccountSnapshot snapshot, boolean closetEmpty) {
        PersonalContextSnapshot ctx = snapshot.context();
        LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        String dateLabel = today.format(DATE_LABEL_FORMAT);
        String greetingName = snapshot.greetingName();

        if (!ctx.weatherAwareSuggestions()) {
            return new HomeWeatherView(
                    null,
                    null,
                    null,
                    "Weather-aware suggestions are paused.",
                    closetEmpty
                            ? "Add a few pieces to unlock personalized outfit combinations."
                            : "Turn weather-aware styling back on in Settings anytime.",
                    ctx.locationLabel(),
                    ctx.weatherStatus(),
                    ctx.weatherAttribution(),
                    dateLabel,
                    greetingName);
        }

        if ("CURRENT".equals(ctx.weatherStatus()) && ctx.temperatureCelsius() != null) {
            double temp = ctx.temperatureCelsius();
            String condition = ctx.weatherCondition();
            String summary = formatWeatherSummary(temp, condition);
            String recommendation = buildRecommendation(temp, condition, closetEmpty);
            return new HomeWeatherView(
                    temp,
                    ctx.apparentTemperatureCelsius(),
                    condition,
                    summary,
                    recommendation,
                    ctx.locationLabel(),
                    ctx.weatherStatus(),
                    ctx.weatherAttribution(),
                    dateLabel,
                    greetingName);
        }

        String summary = "UNAVAILABLE".equals(ctx.weatherStatus())
                ? "Live weather is temporarily unavailable."
                : "Set your city to tailor outfits to today's weather.";
        String recommendation = closetEmpty
                ? "Start by adding a top, bottom, and shoes to generate your first capsule outfits."
                : "Showing versatile looks balanced for comfort and your style preferences.";
        return new HomeWeatherView(
                null,
                null,
                null,
                summary,
                recommendation,
                ctx.locationLabel(),
                ctx.weatherStatus(),
                ctx.weatherAttribution(),
                dateLabel,
                greetingName);
    }

    private static String formatWeatherSummary(double temp, String condition) {
        String conditionLabel = condition == null || condition.isBlank()
                ? "mild skies"
                : condition.toLowerCase(Locale.ROOT).replace('_', ' ');
        return String.format(Locale.ROOT, "%.0f°C with %s", temp, conditionLabel);
    }

    private static String buildRecommendation(double temp, String condition, boolean closetEmpty) {
        if (closetEmpty) {
            return "Add a few pieces to your closet so we can match today's weather.";
        }
        String upper = condition == null ? "" : condition.toUpperCase(Locale.ROOT);
        if (upper.contains("RAIN") || upper.contains("STORM") || upper.contains("DRIZZLE")) {
            return "Bring a water-friendly layer and closed-toe shoes today.";
        }
        if (temp >= 28.0) {
            return "Reach for breathable cotton or linen pieces and skip heavy layers.";
        }
        if (temp <= 18.0) {
            return "Layer up with outerwear and warmer knits for cooler air.";
        }
        return "Balanced weather for effortless layering and versatile neutrals.";
    }
}
