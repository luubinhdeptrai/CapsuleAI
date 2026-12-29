package com.capsuleai.wardrobe.adapter.out.persistence;

import com.capsuleai.wardrobe.application.WardrobeExtendedSearchCriteria;
import com.capsuleai.wardrobe.application.WardrobeSearchQuery;
import com.capsuleai.wardrobe.application.WardrobeSearchQuery.TextMatch;
import com.capsuleai.wardrobe.application.ports.ExtendedWardrobeSearchRepository;
import com.capsuleai.wardrobe.domain.Garment;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;

/**
 * PostgreSQL implementation of {@link ExtendedWardrobeSearchRepository}. All SQL queries are compile-time
 * constants with schema-qualified Wardrobe tables and bound parameters only.
 */
public final class JdbcExtendedWardrobeSearchRepository implements ExtendedWardrobeSearchRepository {

    private static final String FILTER_PREDICATES = """
            WHERE g.owner_account_id = :ownerAccountId AND g.removed_at IS NULL
              AND (CAST(:hasText AS boolean) = false
                   OR g.category = ANY(string_to_array(CAST(:textCategories AS text), ','))
                   OR g.subtype = ANY(string_to_array(CAST(:textSubtypes AS text), ','))
                   OR g.color = ANY(string_to_array(CAST(:textColors AS text), ','))
                   OR g.pattern = ANY(string_to_array(CAST(:textPatterns AS text), ','))
                   OR (CAST(:textMaterials AS text) <> ''
                       AND ARRAY(SELECT tm.material FROM wardrobe.wardrobe_garment_material tm
                                 WHERE tm.garment_id = g.id)
                           && string_to_array(CAST(:textMaterials AS text), ','))
                   OR (CAST(:textStyles AS text) <> ''
                       AND ARRAY(SELECT ts.style FROM wardrobe.wardrobe_garment_style ts
                                 WHERE ts.garment_id = g.id)
                           && string_to_array(CAST(:textStyles AS text), ','))
                   OR lower(normalize(g.brand, NFC)) LIKE lower(CAST(:brandPattern AS text)) ESCAPE '\\')
              AND (CAST(:categories AS text) = ''
                   OR g.category = ANY(string_to_array(CAST(:categories AS text), ',')))
              AND (CAST(:colors AS text) = ''
                   OR g.color = ANY(string_to_array(CAST(:colors AS text), ',')))
              AND (CAST(:subtypes AS text) = ''
                   OR g.subtype = ANY(string_to_array(CAST(:subtypes AS text), ',')))
              AND (CAST(:materials AS text) = ''
                   OR ARRAY(SELECT fm.material FROM wardrobe.wardrobe_garment_material fm
                            WHERE fm.garment_id = g.id)
                      && string_to_array(CAST(:materials AS text), ','))
              AND (CAST(:patterns AS text) = ''
                   OR g.pattern = ANY(string_to_array(CAST(:patterns AS text), ',')))
              AND (CAST(:styles AS text) = ''
                   OR ARRAY(SELECT fs.style FROM wardrobe.wardrobe_garment_style fs
                            WHERE fs.garment_id = g.id)
                      && string_to_array(CAST(:styles AS text), ','))
              AND (CAST(:fits AS text) = ''
                   OR g.fit = ANY(string_to_array(CAST(:fits AS text), ',')))
              AND (CAST(:necklines AS text) = ''
                   OR g.neckline = ANY(string_to_array(CAST(:necklines AS text), ',')))
              AND (CAST(:sleeveLengths AS text) = ''
                   OR g.sleeve_length = ANY(string_to_array(CAST(:sleeveLengths AS text), ',')))
              AND (CAST(:lengths AS text) = ''
                   OR g.length = ANY(string_to_array(CAST(:lengths AS text), ',')))
              AND (CAST(:silhouettes AS text) = ''
                   OR g.silhouette = ANY(string_to_array(CAST(:silhouettes AS text), ',')))
            """;

    private static final String SELECT_NEWEST = JdbcGarmentRepository.SELECT_GARMENT + FILTER_PREDICATES + """
            ORDER BY g.created_at DESC, g.id DESC
            LIMIT :maximumCount OFFSET :offset
            """;

    private static final String SELECT_OLDEST = JdbcGarmentRepository.SELECT_GARMENT + FILTER_PREDICATES + """
            ORDER BY g.created_at ASC, g.id ASC
            LIMIT :maximumCount OFFSET :offset
            """;

    private static final String SELECT_BRAND_ASC = JdbcGarmentRepository.SELECT_GARMENT + FILTER_PREDICATES + """
            ORDER BY lower(g.brand) ASC NULLS LAST, g.created_at DESC, g.id DESC
            LIMIT :maximumCount OFFSET :offset
            """;

    private final JdbcClient jdbcClient;

    public JdbcExtendedWardrobeSearchRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<Garment> findCurrentMatching(UUID ownerAccountId, WardrobeExtendedSearchCriteria criteria,
                                             WardrobeSearchQuery baseQuery, int offset, int maximumCount) {
        String sql = switch (criteria.sortOrder()) {
            case NEWEST -> SELECT_NEWEST;
            case OLDEST -> SELECT_OLDEST;
            case BRAND_ASC -> SELECT_BRAND_ASC;
        };
        boolean hasText = baseQuery.textMatch().isPresent();
        TextMatch textMatch = baseQuery.textMatch().orElse(null);
        return jdbcClient.sql(sql)
                .param("ownerAccountId", ownerAccountId)
                .param("hasText", hasText)
                .param("textCategories", hasText ? codes(textMatch.categories()) : "")
                .param("textSubtypes", hasText ? codes(textMatch.subtypes()) : "")
                .param("textColors", hasText ? codes(textMatch.colors()) : "")
                .param("textPatterns", hasText ? codes(textMatch.patterns()) : "")
                .param("textMaterials", hasText ? codes(textMatch.materials()) : "")
                .param("textStyles", hasText ? codes(textMatch.styles()) : "")
                .param("brandPattern", hasText ? JdbcWardrobeSearchRepository.containsPattern(textMatch.brandText()) : "")
                .param("categories", codes(baseQuery.categories()))
                .param("colors", codes(baseQuery.colors()))
                .param("subtypes", codes(criteria.subtypes()))
                .param("materials", codes(criteria.materials()))
                .param("patterns", codes(criteria.patterns()))
                .param("styles", codes(criteria.styles()))
                .param("fits", codes(criteria.fits()))
                .param("necklines", codes(criteria.necklines()))
                .param("sleeveLengths", codes(criteria.sleeveLengths()))
                .param("lengths", codes(criteria.lengths()))
                .param("silhouettes", codes(criteria.silhouettes()))
                .param("maximumCount", maximumCount)
                .param("offset", offset)
                .query((row, rowNumber) -> JdbcGarmentRepository.mapGarment(row))
                .list();
    }

    private static String codes(Set<? extends Enum<?>> values) {
        return values.stream().map(Enum::name).sorted().collect(Collectors.joining(","));
    }
}
