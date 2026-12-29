package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.api.EvaluatedOutfit;
import com.capsuleai.outfitadviceanduse.api.EvaluationContext;
import com.capsuleai.outfitadviceanduse.api.EvaluationGarment;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationPolicy;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationReport;
import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import java.util.List;
import java.util.Objects;

/** Implements the published {@link OutfitEvaluationPolicy} using {@link OutfitEvaluator}. */
public final class OutfitEvaluationPolicyService implements OutfitEvaluationPolicy {

    private final OutfitEvaluator evaluator;

    public OutfitEvaluationPolicyService(OutfitEvaluator evaluator) {
        this.evaluator = Objects.requireNonNull(evaluator, "evaluator");
    }

    @Override
    public OutfitEvaluationReport evaluate(List<EvaluationGarment> garments, EvaluationContext context) {
        List<OutfitEvaluator.GarmentInput> inputs = (garments == null ? List.<EvaluationGarment>of() : garments)
                .stream()
                .map(g -> new OutfitEvaluator.GarmentInput(
                        g.id(),
                        g.displayName(),
                        g.category(),
                        g.subtype(),
                        g.color(),
                        g.materials(),
                        g.pattern(),
                        g.styles(),
                        g.fit(),
                        g.sleeveLength(),
                        g.brand(),
                        g.hasPhoto()))
                .toList();

        EvaluationContext ctx = context == null ? EvaluationContext.empty() : context;
        OutfitEvaluator.ScoringContext scoringContext = new OutfitEvaluator.ScoringContext(
                ctx.styleCodes(),
                ctx.needPriorities(),
                ctx.temperatureCelsius(),
                ctx.weatherCondition(),
                ctx.likedGarmentCounts(),
                ctx.dislikedGarmentCounts(),
                ctx.wearCountsByGarmentId());

        OutfitEvaluator.Result result = evaluator.evaluate(inputs, scoringContext);
        List<EvaluatedOutfit> top = result.topOutfits().stream()
                .map(c -> new EvaluatedOutfit(
                        c.outfitId(),
                        c.outfitKey(),
                        c.title(),
                        c.contextLabel(),
                        c.matchScore(),
                        c.summary(),
                        c.garmentIds()))
                .toList();
        return new OutfitEvaluationReport(result.totalValidOutfits(), top, result.garmentPairingCounts());
    }
}
