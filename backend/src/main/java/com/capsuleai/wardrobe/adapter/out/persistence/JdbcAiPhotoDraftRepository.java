package com.capsuleai.wardrobe.adapter.out.persistence;

import com.capsuleai.wardrobe.application.ports.AiPhotoDraftRepository;
import com.capsuleai.wardrobe.domain.AiDraftStatus;
import com.capsuleai.wardrobe.domain.AiPhotoDraft;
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
import java.sql.Types;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link AiPhotoDraftRepository}. */
public final class JdbcAiPhotoDraftRepository implements AiPhotoDraftRepository {

    private static final String SELECT_BASE = """
            SELECT id, owner_account_id, photo_upload_id, bulk_import_item_id, status, flag_label,
                   match_confidence, proposed_category, proposed_subtype, proposed_color,
                   proposed_materials, proposed_pattern, proposed_styles, proposed_fit,
                   proposed_neckline, proposed_sleeve_length, proposed_length, proposed_silhouette,
                   detected_tags, material_summary, selected, created_at, updated_at
            FROM wardrobe.wardrobe_ai_photo_draft
            """;

    private static final String INSERT_DRAFT = """
            INSERT INTO wardrobe.wardrobe_ai_photo_draft (
                id, owner_account_id, photo_upload_id, bulk_import_item_id, status, flag_label,
                match_confidence, proposed_category, proposed_subtype, proposed_color,
                proposed_materials, proposed_pattern, proposed_styles, proposed_fit,
                proposed_neckline, proposed_sleeve_length, proposed_length, proposed_silhouette,
                detected_tags, material_summary, selected, created_at, updated_at)
            VALUES (
                :id, :ownerAccountId, :photoUploadId, :bulkImportItemId, :status, :flagLabel,
                :matchConfidence, :proposedCategory, :proposedSubtype, :proposedColor,
                CAST(:proposedMaterials AS text[]), :proposedPattern, CAST(:proposedStyles AS text[]), :proposedFit,
                :proposedNeckline, :proposedSleeveLength, :proposedLength, :proposedSilhouette,
                CAST(:detectedTags AS text[]), :materialSummary, :selected, :createdAt, :updatedAt)
            """;

    private static final String UPDATE_DRAFT = """
            UPDATE wardrobe.wardrobe_ai_photo_draft
            SET status = :status,
                flag_label = :flagLabel,
                match_confidence = :matchConfidence,
                proposed_category = :proposedCategory,
                proposed_subtype = :proposedSubtype,
                proposed_color = :proposedColor,
                proposed_materials = CAST(:proposedMaterials AS text[]),
                proposed_pattern = :proposedPattern,
                proposed_styles = CAST(:proposedStyles AS text[]),
                proposed_fit = :proposedFit,
                proposed_neckline = :proposedNeckline,
                proposed_sleeve_length = :proposedSleeveLength,
                proposed_length = :proposedLength,
                proposed_silhouette = :proposedSilhouette,
                detected_tags = CAST(:detectedTags AS text[]),
                material_summary = :materialSummary,
                selected = :selected,
                updated_at = :updatedAt
            WHERE id = :id AND owner_account_id = :ownerAccountId
            """;

    private static final String SELECT_OWNED = SELECT_BASE + """
            WHERE owner_account_id = :ownerAccountId AND id = :id
            """;

    private static final String SELECT_LATEST_OWNED = SELECT_BASE + """
            WHERE owner_account_id = :ownerAccountId
            ORDER BY created_at DESC, id DESC
            LIMIT 1
            """;

    private static final String SELECT_LATEST_BY_ITEM = SELECT_BASE + """
            WHERE owner_account_id = :ownerAccountId AND bulk_import_item_id = :bulkImportItemId
            ORDER BY created_at DESC, id DESC
            LIMIT 1
            """;

    private static final String SELECT_LATEST_BY_ITEMS = """
            SELECT DISTINCT ON (bulk_import_item_id)
                   id, owner_account_id, photo_upload_id, bulk_import_item_id, status, flag_label,
                   match_confidence, proposed_category, proposed_subtype, proposed_color,
                   proposed_materials, proposed_pattern, proposed_styles, proposed_fit,
                   proposed_neckline, proposed_sleeve_length, proposed_length, proposed_silhouette,
                   detected_tags, material_summary, selected, created_at, updated_at
            FROM wardrobe.wardrobe_ai_photo_draft
            WHERE owner_account_id = :ownerAccountId
              AND bulk_import_item_id = ANY(CAST(:itemIds AS uuid[]))
            ORDER BY bulk_import_item_id, created_at DESC, id DESC
            """;

    private final JdbcClient jdbcClient;

    public JdbcAiPhotoDraftRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public void save(AiPhotoDraft draft) {
        bindDraft(jdbcClient.sql(INSERT_DRAFT), draft)
                .param("photoUploadId", draft.photoUploadId())
                .param("bulkImportItemId", draft.bulkImportItemId().orElse(null), Types.OTHER)
                .param("createdAt", toDatabase(draft.createdAt()))
                .update();
    }

    @Override
    public void update(AiPhotoDraft draft) {
        bindDraft(jdbcClient.sql(UPDATE_DRAFT), draft).update();
    }

    @Override
    public Optional<AiPhotoDraft> findOwned(UUID ownerAccountId, UUID draftId) {
        return jdbcClient.sql(SELECT_OWNED)
                .param("ownerAccountId", ownerAccountId)
                .param("id", draftId)
                .query((row, rowNumber) -> mapDraft(row))
                .optional();
    }

    @Override
    public Optional<AiPhotoDraft> findLatestOwned(UUID ownerAccountId) {
        return jdbcClient.sql(SELECT_LATEST_OWNED)
                .param("ownerAccountId", ownerAccountId)
                .query((row, rowNumber) -> mapDraft(row))
                .optional();
    }

    @Override
    public Optional<AiPhotoDraft> findLatestByBulkImportItem(UUID ownerAccountId, UUID bulkImportItemId) {
        return jdbcClient.sql(SELECT_LATEST_BY_ITEM)
                .param("ownerAccountId", ownerAccountId)
                .param("bulkImportItemId", bulkImportItemId)
                .query((row, rowNumber) -> mapDraft(row))
                .optional();
    }

    @Override
    public List<AiPhotoDraft> findLatestByBulkImportItems(UUID ownerAccountId, Collection<UUID> bulkImportItemIds) {
        if (bulkImportItemIds.isEmpty()) {
            return List.of();
        }
        String arrayLiteral = bulkImportItemIds.stream()
                .map(UUID::toString)
                .collect(Collectors.joining(",", "{", "}"));
        return jdbcClient.sql(SELECT_LATEST_BY_ITEMS)
                .param("ownerAccountId", ownerAccountId)
                .param("itemIds", arrayLiteral)
                .query((row, rowNumber) -> mapDraft(row))
                .list();
    }

    private static JdbcClient.StatementSpec bindDraft(JdbcClient.StatementSpec spec, AiPhotoDraft draft) {
        return spec
                .param("id", draft.id())
                .param("ownerAccountId", draft.ownerAccountId())
                .param("status", draft.status().name())
                .param("flagLabel", draft.flagLabel().orElse(null), Types.VARCHAR)
                .param("matchConfidence", draft.matchConfidence())
                .param("proposedCategory", draft.proposedCategory().name())
                .param("proposedSubtype", code(draft.proposedSubtype()), Types.VARCHAR)
                .param("proposedColor", draft.proposedColor().name())
                .param("proposedMaterials", pgTextArray(draft.proposedMaterials().stream().map(Enum::name).toList()))
                .param("proposedPattern", code(draft.proposedPattern()), Types.VARCHAR)
                .param("proposedStyles", pgTextArray(draft.proposedStyles().stream().map(Enum::name).toList()))
                .param("proposedFit", code(draft.proposedFit()), Types.VARCHAR)
                .param("proposedNeckline", code(draft.proposedNeckline()), Types.VARCHAR)
                .param("proposedSleeveLength", code(draft.proposedSleeveLength()), Types.VARCHAR)
                .param("proposedLength", code(draft.proposedLength()), Types.VARCHAR)
                .param("proposedSilhouette", code(draft.proposedSilhouette()), Types.VARCHAR)
                .param("detectedTags", pgTextArray(draft.detectedTags()))
                .param("materialSummary", draft.materialSummary())
                .param("selected", draft.selected())
                .param("updatedAt", toDatabase(draft.updatedAt()));
    }

    private static AiPhotoDraft mapDraft(ResultSet row) throws SQLException {
        return new AiPhotoDraft(
                row.getObject("id", UUID.class),
                row.getObject("owner_account_id", UUID.class),
                row.getObject("photo_upload_id", UUID.class),
                Optional.ofNullable(row.getObject("bulk_import_item_id", UUID.class)),
                AiDraftStatus.valueOf(row.getString("status")),
                Optional.ofNullable(row.getString("flag_label")),
                row.getBigDecimal("match_confidence"),
                required(GarmentCategory.class, row.getString("proposed_category")),
                optional(GarmentSubtype.class, row.getString("proposed_subtype")),
                required(GarmentColor.class, row.getString("proposed_color")),
                enumList(GarmentMaterial.class, row.getArray("proposed_materials")),
                optional(GarmentPattern.class, row.getString("proposed_pattern")),
                enumList(GarmentStyle.class, row.getArray("proposed_styles")),
                optional(GarmentFit.class, row.getString("proposed_fit")),
                optional(GarmentNeckline.class, row.getString("proposed_neckline")),
                optional(GarmentSleeveLength.class, row.getString("proposed_sleeve_length")),
                optional(GarmentLength.class, row.getString("proposed_length")),
                optional(GarmentSilhouette.class, row.getString("proposed_silhouette")),
                stringList(row.getArray("detected_tags")),
                row.getString("material_summary"),
                row.getBoolean("selected"),
                row.getObject("created_at", OffsetDateTime.class).toInstant(),
                row.getObject("updated_at", OffsetDateTime.class).toInstant());
    }

    private static String pgTextArray(List<String> values) {
        if (values == null || values.isEmpty()) {
            return "{}";
        }
        return values.stream()
                .map(v -> "\"" + v.replace("\\", "\\\\").replace("\"", "\\\"") + "\"")
                .collect(Collectors.joining(",", "{", "}"));
    }

    private static String code(Optional<? extends ControlledValue> value) {
        return value.map(ControlledValue::name).orElse(null);
    }

    private static <E extends Enum<E> & ControlledValue> E required(Class<E> type, String code) {
        return ControlledValue.fromCode(type, code)
                .orElseThrow(() -> new IllegalStateException("Unknown draft " + type.getSimpleName() + ": " + code));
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

    private static List<String> stringList(Array array) throws SQLException {
        if (array == null) {
            return List.of();
        }
        return Arrays.asList((String[]) array.getArray());
    }

    private static OffsetDateTime toDatabase(Instant instant) {
        return instant.atOffset(ZoneOffset.UTC);
    }
}
