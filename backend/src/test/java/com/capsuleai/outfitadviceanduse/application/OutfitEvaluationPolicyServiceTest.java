package com.capsuleai.outfitadviceanduse.application;

import com.capsuleai.outfitadviceanduse.api.EvaluationContext;
import com.capsuleai.outfitadviceanduse.api.EvaluationGarment;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationPolicy;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationReport;
import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OutfitEvaluationPolicyServiceTest {

    @Test
    void publishedPolicyProducesStableKeysAndDeterministicOutfitIds() {
        OutfitEvaluationPolicy policy = new OutfitEvaluationPolicyService(new OutfitEvaluator());
        UUID a = UUID.fromString("11111111-1111-1111-1111-111111111111");
        UUID b = UUID.fromString("22222222-2222-2222-2222-222222222222");
        UUID c = UUID.fromString("33333333-3333-3333-3333-333333333333");

        String key1 = OutfitEvaluationPolicy.canonicalOutfitKey(List.of(c, a, b, a));
        String key2 = OutfitEvaluationPolicy.canonicalOutfitKey(List.of(a, b, c));
        assertThat(key1).isEqualTo(key2);
        assertThat(OutfitEvaluationPolicy.deterministicOutfitId(List.of(c, a, b)))
                .isEqualTo(OutfitEvaluationPolicy.deterministicOutfitId(List.of(a, b, c)));

        OutfitEvaluationReport report = policy.evaluate(List.of(
                new EvaluationGarment(a, "Shirt", "TOPS", null, "WHITE", List.of("COTTON"), null,
                        List.of("MINIMALIST"), null, "SHORT_SLEEVE", "Uniqlo", true),
                new EvaluationGarment(b, "Trousers", "PANTS", null, "BLACK", List.of("COTTON"), null,
                        List.of("MINIMALIST"), null, null, "COS", true),
                new EvaluationGarment(c, "Loafers", "SHOES", null, "BLACK", List.of("LEATHER"), null,
                        List.of("MINIMALIST"), null, null, "Bass", false)
        ), EvaluationContext.empty());

        assertThat(report.totalValidOutfits()).isEqualTo(1);
        assertThat(report.topOutfits()).hasSize(1);
        assertThat(report.topOutfits().getFirst().outfitId())
                .isEqualTo(OutfitEvaluationPolicy.deterministicOutfitId(List.of(a, b, c)));
    }
}
