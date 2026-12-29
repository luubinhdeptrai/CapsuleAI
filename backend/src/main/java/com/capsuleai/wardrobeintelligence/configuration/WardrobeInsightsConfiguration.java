package com.capsuleai.wardrobeintelligence.configuration;

import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationPolicy;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummaryQuery;
import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import com.capsuleai.wardrobeintelligence.adapter.out.persistence.JdbcGapStateRepository;
import com.capsuleai.wardrobeintelligence.application.WardrobeInsightsService;
import com.capsuleai.wardrobeintelligence.application.ports.GapStateRepository;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.simple.JdbcClient;

/** Wires Wardrobe Intelligence persistence and application services. */
@Configuration(proxyBeanMethods = false)
public class WardrobeInsightsConfiguration {

    @Bean
    GapStateRepository gapStateRepository(JdbcClient jdbcClient) {
        return new JdbcGapStateRepository(jdbcClient);
    }

    @Bean
    WardrobeInsightsService wardrobeInsightsService(
            CurrentWardrobeSnapshot wardrobeSnapshot,
            CurrentPersonalContextSnapshot personalContextSnapshot,
            OutfitEvaluationPolicy evaluationPolicy,
            ReportedUseSummaryQuery reportedUseSummaryQuery,
            GapStateRepository gapStateRepository,
            Clock clock) {
        return new WardrobeInsightsService(
                wardrobeSnapshot,
                personalContextSnapshot,
                evaluationPolicy,
                reportedUseSummaryQuery,
                gapStateRepository,
                clock);
    }
}
