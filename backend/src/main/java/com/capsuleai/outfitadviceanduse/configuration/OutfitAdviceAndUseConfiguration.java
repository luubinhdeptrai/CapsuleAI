package com.capsuleai.outfitadviceanduse.configuration;

import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcChatMessageRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcOutfitFeedbackRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcOutfitRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcSavedLookRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcSharedOutfitRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcTryOnPreviewRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.JdbcWearEventRepository;
import com.capsuleai.outfitadviceanduse.adapter.out.persistence.SpringOutfitTransactions;
import com.capsuleai.outfitadviceanduse.adapter.out.stylist.WardrobeAwareStylistReplyGenerator;
import com.capsuleai.outfitadviceanduse.api.OutfitEvaluationPolicy;
import com.capsuleai.outfitadviceanduse.api.ReportedUseSummaryQuery;
import com.capsuleai.outfitadviceanduse.application.CommunityFeedService;
import com.capsuleai.outfitadviceanduse.application.HomeFeedService;
import com.capsuleai.outfitadviceanduse.application.OutfitAssemblySupport;
import com.capsuleai.outfitadviceanduse.application.OutfitEvaluationPolicyService;
import com.capsuleai.outfitadviceanduse.application.OutfitService;
import com.capsuleai.outfitadviceanduse.application.ProfileSummaryService;
import com.capsuleai.outfitadviceanduse.application.ReportedUseSummaryQueryService;
import com.capsuleai.outfitadviceanduse.application.StylistChatService;
import com.capsuleai.outfitadviceanduse.application.WearEventService;
import com.capsuleai.outfitadviceanduse.application.ports.ChatMessageRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitFeedbackRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitRepository;
import com.capsuleai.outfitadviceanduse.application.ports.OutfitTransactions;
import com.capsuleai.outfitadviceanduse.application.ports.SavedLookRepository;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitRepository;
import com.capsuleai.outfitadviceanduse.application.ports.StylistReplyGenerator;
import com.capsuleai.outfitadviceanduse.application.ports.TryOnPreviewRepository;
import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.OutfitEvaluator;
import com.capsuleai.personalcontext.api.CurrentPersonalContextSnapshot;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.PlatformTransactionManager;

/** Wires Outfit Advice and Use repositories, published APIs, stylist adapter, and use-case services. */
@Configuration(proxyBeanMethods = false)
public class OutfitAdviceAndUseConfiguration {

    @Bean
    OutfitEvaluator outfitEvaluator() {
        return new OutfitEvaluator();
    }

    @Bean
    OutfitEvaluationPolicy outfitEvaluationPolicy(OutfitEvaluator outfitEvaluator) {
        return new OutfitEvaluationPolicyService(outfitEvaluator);
    }

    @Bean
    OutfitRepository outfitRepository(JdbcClient jdbcClient) {
        return new JdbcOutfitRepository(jdbcClient);
    }

    @Bean
    SharedOutfitRepository sharedOutfitRepository(JdbcClient jdbcClient) {
        return new JdbcSharedOutfitRepository(jdbcClient);
    }

    @Bean
    OutfitFeedbackRepository outfitFeedbackRepository(JdbcClient jdbcClient) {
        return new JdbcOutfitFeedbackRepository(jdbcClient);
    }

    @Bean
    SavedLookRepository savedLookRepository(JdbcClient jdbcClient, JdbcTemplate jdbcTemplate) {
        return new JdbcSavedLookRepository(jdbcClient, jdbcTemplate);
    }

    @Bean
    WearEventRepository wearEventRepository(JdbcClient jdbcClient) {
        return new JdbcWearEventRepository(jdbcClient);
    }

    @Bean
    TryOnPreviewRepository tryOnPreviewRepository(JdbcTemplate jdbcTemplate) {
        return new JdbcTryOnPreviewRepository(jdbcTemplate);
    }

    @Bean
    ChatMessageRepository chatMessageRepository(JdbcClient jdbcClient) {
        return new JdbcChatMessageRepository(jdbcClient);
    }

    @Bean
    OutfitTransactions outfitTransactions(PlatformTransactionManager transactionManager) {
        return new SpringOutfitTransactions(transactionManager);
    }

    @Bean
    StylistReplyGenerator stylistReplyGenerator() {
        return new WardrobeAwareStylistReplyGenerator();
    }

    @Bean
    ReportedUseSummaryQuery reportedUseSummaryQuery(WearEventRepository wearEventRepository, Clock clock) {
        return new ReportedUseSummaryQueryService(wearEventRepository, clock);
    }

    @Bean
    OutfitAssemblySupport outfitAssemblySupport(
            CurrentAccountIdentity currentAccountIdentity,
            CurrentPersonalContextSnapshot currentPersonalContextSnapshot,
            CurrentWardrobeSnapshot currentWardrobeSnapshot,
            OutfitRepository outfitRepository,
            SharedOutfitRepository sharedOutfitRepository,
            OutfitFeedbackRepository outfitFeedbackRepository,
            SavedLookRepository savedLookRepository,
            WearEventRepository wearEventRepository,
            OutfitEvaluator outfitEvaluator) {
        return new OutfitAssemblySupport(
                currentAccountIdentity,
                currentPersonalContextSnapshot,
                currentWardrobeSnapshot,
                outfitRepository,
                sharedOutfitRepository,
                outfitFeedbackRepository,
                savedLookRepository,
                wearEventRepository,
                outfitEvaluator);
    }

    @Bean
    HomeFeedService homeFeedService(OutfitAssemblySupport assemblySupport, Clock clock) {
        return new HomeFeedService(assemblySupport, clock);
    }

    @Bean
    CommunityFeedService communityFeedService(
            SharedOutfitRepository sharedOutfitRepository, CurrentAccountIdentity currentAccountIdentity) {
        return new CommunityFeedService(sharedOutfitRepository, currentAccountIdentity);
    }

    @Bean
    OutfitService outfitService(
            OutfitAssemblySupport assemblySupport,
            OutfitRepository outfitRepository,
            OutfitFeedbackRepository outfitFeedbackRepository,
            SavedLookRepository savedLookRepository,
            WearEventRepository wearEventRepository,
            TryOnPreviewRepository tryOnPreviewRepository,
            OutfitTransactions outfitTransactions,
            Clock clock) {
        return new OutfitService(
                assemblySupport,
                outfitRepository,
                outfitFeedbackRepository,
                savedLookRepository,
                wearEventRepository,
                tryOnPreviewRepository,
                outfitTransactions,
                clock);
    }

    @Bean
    WearEventService wearEventService(
            OutfitAssemblySupport assemblySupport,
            WearEventRepository wearEventRepository,
            Clock clock) {
        return new WearEventService(assemblySupport, wearEventRepository, clock);
    }

    @Bean
    ProfileSummaryService profileSummaryService(
            CurrentAccountIdentity currentAccountIdentity,
            CurrentPersonalContextSnapshot currentPersonalContextSnapshot,
            CurrentWardrobeSnapshot currentWardrobeSnapshot,
            WearEventRepository wearEventRepository,
            WearEventService wearEventService,
            Clock clock) {
        return new ProfileSummaryService(
                currentAccountIdentity,
                currentPersonalContextSnapshot,
                currentWardrobeSnapshot,
                wearEventRepository,
                wearEventService,
                clock);
    }

    @Bean
    StylistChatService stylistChatService(
            OutfitAssemblySupport assemblySupport,
            ChatMessageRepository chatMessageRepository,
            StylistReplyGenerator stylistReplyGenerator,
            Clock clock) {
        return new StylistChatService(assemblySupport, chatMessageRepository, stylistReplyGenerator, clock);
    }
}
