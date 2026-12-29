package com.capsuleai.wardrobe.configuration;


import com.capsuleai.wardrobe.adapter.out.persistence.JdbcCatalogItemRepository;
import com.capsuleai.wardrobe.adapter.out.persistence.JdbcExtendedWardrobeSearchRepository;
import com.capsuleai.wardrobe.adapter.out.persistence.JdbcGarmentRepository;
import com.capsuleai.wardrobe.adapter.out.persistence.JdbcPhotoUploadRepository;
import com.capsuleai.wardrobe.adapter.out.persistence.JdbcWardrobeSearchRepository;
import com.capsuleai.wardrobe.adapter.out.persistence.SpringWardrobeTransactions;
import com.capsuleai.wardrobe.api.CurrentWardrobeModelInputs;
import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import com.capsuleai.wardrobe.application.AddGarmentService;
import com.capsuleai.wardrobe.application.BrowseWardrobeService;
import com.capsuleai.wardrobe.application.CatalogService;
import com.capsuleai.wardrobe.application.CurrentWardrobeModelInputsService;
import com.capsuleai.wardrobe.application.CurrentWardrobeSnapshotService;
import com.capsuleai.wardrobe.application.ExtendedWardrobeSearchService;
import com.capsuleai.wardrobe.application.InspectGarmentService;
import com.capsuleai.wardrobe.application.ReviseGarmentService;
import com.capsuleai.wardrobe.application.SearchWardrobeService;
import com.capsuleai.wardrobe.application.ports.CatalogItemRepository;
import com.capsuleai.wardrobe.application.ports.ExtendedWardrobeSearchRepository;
import com.capsuleai.wardrobe.application.ports.GarmentRepository;
import com.capsuleai.wardrobe.application.ports.PhotoUploadRepository;
import com.capsuleai.wardrobe.application.ports.WardrobeSearchRepository;
import com.capsuleai.wardrobe.application.ports.WardrobeTransactions;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Wires the Wardrobe module's private implementations. It reuses the
 * application's single {@link Clock} bean; declaring a second Clock would make
 * every Clock injection ambiguous.
 */
@Configuration(proxyBeanMethods = false)
public class WardrobeConfiguration {

    @Bean
    GarmentRepository garmentRepository(JdbcClient jdbcClient) {
        return new JdbcGarmentRepository(jdbcClient);
    }

    @Bean
    WardrobeTransactions wardrobeTransactions(PlatformTransactionManager transactionManager) {
        return new SpringWardrobeTransactions(transactionManager);
    }

    @Bean
    PhotoUploadRepository photoUploadRepository(JdbcClient jdbcClient) {
        return new JdbcPhotoUploadRepository(jdbcClient);
    }

    @Bean
    AddGarmentService addGarmentService(GarmentRepository garments, PhotoUploadRepository photoUploads,
                                        WardrobeTransactions transactions, Clock clock) {
        return new AddGarmentService(garments, photoUploads, transactions, clock);
    }

    @Bean
    BrowseWardrobeService browseWardrobeService(GarmentRepository garments) {
        return new BrowseWardrobeService(garments);
    }

    /** The published wardrobe query for the outfit model. */
    @Bean
    CurrentWardrobeModelInputs currentWardrobeModelInputs(GarmentRepository garments) {
        return new CurrentWardrobeModelInputsService(garments);
    }

    @Bean
    InspectGarmentService inspectGarmentService(GarmentRepository garments) {
        return new InspectGarmentService(garments);
    }

    @Bean
    ReviseGarmentService reviseGarmentService(GarmentRepository garments, WardrobeTransactions transactions) {
        return new ReviseGarmentService(garments, transactions);
    }

    /** US-WAR-003: read access for searches with conditions. */
    @Bean
    WardrobeSearchRepository wardrobeSearchRepository(JdbcClient jdbcClient) {
        return new JdbcWardrobeSearchRepository(jdbcClient);
    }

    @Bean
    SearchWardrobeService searchWardrobeService(GarmentRepository garmentRepository,
                                                WardrobeSearchRepository wardrobeSearchRepository,
                                                WardrobeTransactions wardrobeTransactions) {
        return new SearchWardrobeService(garmentRepository, wardrobeSearchRepository, wardrobeTransactions);
    }

    /** Published read-only snapshot query for downstream modules. */
    @Bean
    CurrentWardrobeSnapshot currentWardrobeSnapshot(GarmentRepository garments) {
        return new CurrentWardrobeSnapshotService(garments);
    }

    @Bean
    ExtendedWardrobeSearchRepository extendedWardrobeSearchRepository(JdbcClient jdbcClient) {
        return new JdbcExtendedWardrobeSearchRepository(jdbcClient);
    }

    @Bean
    ExtendedWardrobeSearchService extendedWardrobeSearchService(
            ExtendedWardrobeSearchRepository extendedWardrobeSearchRepository,
            WardrobeSearchRepository wardrobeSearchRepository,
            WardrobeTransactions wardrobeTransactions) {
        return new ExtendedWardrobeSearchService(extendedWardrobeSearchRepository, wardrobeSearchRepository,
                wardrobeTransactions);
    }

    @Bean
    CatalogItemRepository catalogItemRepository(JdbcClient jdbcClient) {
        return new JdbcCatalogItemRepository(jdbcClient);
    }

    @Bean
    CatalogService catalogService(CatalogItemRepository catalogItemRepository) {
        return new CatalogService(catalogItemRepository);
    }
}