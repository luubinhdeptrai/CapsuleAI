package com.capsuleai.wardrobe.adapter.out.persistence;

import com.capsuleai.wardrobe.application.ports.CatalogItemRepository;
import com.capsuleai.wardrobe.domain.CatalogItem;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentFit;
import com.capsuleai.wardrobe.domain.GarmentLength;
import com.capsuleai.wardrobe.domain.GarmentMaterial;
import com.capsuleai.wardrobe.domain.GarmentNeckline;
import com.capsuleai.wardrobe.domain.GarmentPattern;
import com.capsuleai.wardrobe.domain.GarmentSilhouette;
import com.capsuleai.wardrobe.domain.GarmentSleeveLength;
import com.capsuleai.wardrobe.domain.GarmentStyle;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link CatalogItemRepository}. */
public final class JdbcCatalogItemRepository implements CatalogItemRepository {

    private static final String FILTER_CLAUSE = """
            WHERE (CAST(:categories AS text) = ''
                   OR c.category = ANY(string_to_array(CAST(:categories AS text), ',')))
              AND (CAST(:pattern AS text) = ''
                   OR lower(c.name) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.full_title) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.category) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.subtype) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.color) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.pattern) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(COALESCE(c.brand, '')) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(c.placeholder_label) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(array_to_string(c.materials, ' ')) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\'
                   OR lower(array_to_string(c.styles, ' ')) LIKE lower(CAST(:pattern AS text)) ESCAPE '\\')
            """;

    private static final String SELECT_BASE = """
            SELECT c.id, c.slug, c.name, c.full_title, c.category, c.subtype, c.color, c.materials,
                   c.pattern, c.styles, c.fit, c.neckline, c.sleeve_length, c.length, c.silhouette,
                   c.brand, c.placeholder_label, c.popularity
            FROM wardrobe.wardrobe_catalog_item c
            """;

    private static final String SELECT_SEARCH = SELECT_BASE + FILTER_CLAUSE + """
            ORDER BY c.popularity DESC, c.name ASC, c.id ASC
            LIMIT :limit
            """;

    private static final String COUNT_SEARCH = """
            SELECT count(*)
            FROM wardrobe.wardrobe_catalog_item c
            """ + FILTER_CLAUSE;

    private static final String SELECT_BY_ID = SELECT_BASE + "WHERE c.id = :id";

    private final JdbcClient jdbcClient;

    public JdbcCatalogItemRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public CatalogSearchResult search(Optional<String> query, Set<GarmentCategory> categories, int limit) {
        String categoryCodes = categories.stream().map(Enum::name).sorted().collect(Collectors.joining(","));
        String pattern = query.map(JdbcWardrobeSearchRepository::containsPattern).orElse("");
        int totalCount = jdbcClient.sql(COUNT_SEARCH)
                .param("categories", categoryCodes)
                .param("pattern", pattern)
                .query(Integer.class)
                .single();
        List<CatalogItem> items = jdbcClient.sql(SELECT_SEARCH)
                .param("categories", categoryCodes)
                .param("pattern", pattern)
                .param("limit", limit)
                .query((row, rowNumber) -> mapItem(row))
                .list();
        return new CatalogSearchResult(items, totalCount);
    }

    @Override
    public Optional<CatalogItem> findById(UUID catalogItemId) {
        return jdbcClient.sql(SELECT_BY_ID)
                .param("id", catalogItemId)
                .query((row, rowNumber) -> mapItem(row))
                .optional();
    }

    private static CatalogItem mapItem(ResultSet row) throws SQLException {
        return new CatalogItem(
                row.getObject("id", UUID.class),
                row.getString("slug"),
                row.getString("name"),
                row.getString("full_title"),
                required(GarmentCategory.class, row.getString("category")),
                required(GarmentSubtype.class, row.getString("subtype")),
                required(GarmentColor.class, row.getString("color")),
                enumList(GarmentMaterial.class, row.getArray("materials")),
                required(GarmentPattern.class, row.getString("pattern")),
                enumList(GarmentStyle.class, row.getArray("styles")),
                optional(GarmentFit.class, row.getString("fit")),
                optional(GarmentNeckline.class, row.getString("neckline")),
                optional(GarmentSleeveLength.class, row.getString("sleeve_length")),
                optional(GarmentLength.class, row.getString("length")),
                optional(GarmentSilhouette.class, row.getString("silhouette")),
                Optional.ofNullable(row.getString("brand")),
                row.getString("placeholder_label"),
                row.getInt("popularity"));
    }

    private static <E extends Enum<E> & ControlledValue> E required(Class<E> type, String code) {
        return ControlledValue.fromCode(type, code)
                .orElseThrow(() -> new IllegalStateException("Unknown catalog " + type.getSimpleName() + ": " + code));
    }

    private static <E extends Enum<E> & ControlledValue> Optional<E> optional(Class<E> type, String code) {
        return code == null ? Optional.empty() : Optional.of(required(type, code));
    }

    private static <E extends Enum<E> & ControlledValue> List<E> enumList(Class<E> type, Array array)
            throws SQLException {
        if (array == null) {
            return List.of();
        }
        return Arrays.stream((String[]) array.getArray())
                .map(code -> required(type, code))
                .toList();
    }
}
