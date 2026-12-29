package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitPosition;
import com.capsuleai.outfitadviceanduse.application.ports.SharedOutfitRepository;
import com.capsuleai.outfitadviceanduse.domain.OutfitOrigin;
import com.capsuleai.outfitadviceanduse.domain.OutfitSlot;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfit;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfitGarment;
import com.capsuleai.outfitadviceanduse.domain.SharedOutfit;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link SharedOutfitRepository} (V20, schema outfit_advice_and_use). */
public final class JdbcSharedOutfitRepository implements SharedOutfitRepository {

    // Feedback and saves of a shared outfit are keyed by its id, never by its garment set, so
    // state of an equal-looking suggestion does not carry over to it (BRULE-PERS-001).
    private static final String SELECT_PAGE = """
            SELECT o.id, o.owner_account_id, o.title, o.context_label, o.summary, o.origin, o.match_score,
                   o.created_at, o.updated_at, o.shared_at,
                   (SELECT count(*) FROM outfit_advice_and_use.outfit_advice_and_use_feedback f
                    WHERE f.outfit_key = CAST(o.id AS TEXT) AND f.sentiment = 'LIKE') AS like_count,
                   EXISTS (SELECT 1 FROM outfit_advice_and_use.outfit_advice_and_use_feedback f
                           WHERE f.owner_account_id = :viewerId AND f.outfit_key = CAST(o.id AS TEXT)
                             AND f.sentiment = 'LIKE') AS liked_by_viewer,
                   EXISTS (SELECT 1 FROM outfit_advice_and_use.outfit_advice_and_use_saved_look s
                           WHERE s.owner_account_id = :viewerId
                             AND s.outfit_key = CAST(o.id AS TEXT)) AS saved_by_viewer
            FROM outfit_advice_and_use.outfit_advice_and_use_outfit o
            WHERE o.shared_at IS NOT NULL
              AND o.owner_account_id <> :viewerId
              AND (CAST(:outfitId AS UUID) IS NULL OR o.id = :outfitId)
              AND (CAST(:afterSharedAt AS TIMESTAMPTZ) IS NULL
                   OR (o.shared_at, o.id) < (CAST(:afterSharedAt AS TIMESTAMPTZ), CAST(:afterId AS UUID)))
              AND (NOT :savedOnly
                   OR EXISTS (SELECT 1 FROM outfit_advice_and_use.outfit_advice_and_use_saved_look s
                              WHERE s.owner_account_id = :viewerId AND s.outfit_key = CAST(o.id AS TEXT)))
            ORDER BY o.shared_at DESC, o.id DESC
            LIMIT :limit
            """;

    private static final String SELECT_GARMENTS = """
            SELECT outfit_id, garment_id, slot_role, display_order,
                   snapshot_name, snapshot_category, snapshot_subtype, snapshot_color, snapshot_brand
            FROM outfit_advice_and_use.outfit_advice_and_use_outfit_garment
            WHERE outfit_id IN (:outfitIds)
            ORDER BY outfit_id, display_order
            """;

    /** An outfit row before its garments are attached. */
    private record OutfitRow(
            UUID id, UUID ownerAccountId, String title, String contextLabel, String summary, OutfitOrigin origin,
            int matchScore, Instant createdAt, Instant updatedAt, Instant sharedAt,
            int likeCount, boolean likedByViewer, boolean savedByViewer) {

        SharedOutfit with(List<SavedOutfitGarment> garments) {
            return new SharedOutfit(
                    new SavedOutfit(id, ownerAccountId, title, contextLabel, summary, origin, matchScore,
                            garments, createdAt, updatedAt, sharedAt),
                    likeCount, likedByViewer, savedByViewer);
        }
    }

    private final JdbcClient jdbc;

    public JdbcSharedOutfitRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<SharedOutfit> findPage(
            UUID viewerAccountId, boolean savedOnly, Optional<SharedOutfitPosition> after, int limit) {
        return query(viewerAccountId, null, savedOnly, after, limit);
    }

    @Override
    public Optional<SharedOutfit> findById(UUID viewerAccountId, UUID outfitId) {
        return query(viewerAccountId, outfitId, false, Optional.empty(), 1).stream().findFirst();
    }

    private List<SharedOutfit> query(
            UUID viewerId, UUID outfitId, boolean savedOnly, Optional<SharedOutfitPosition> after, int limit) {
        OffsetDateTime afterSharedAt = after.map(position -> position.sharedAt().atOffset(ZoneOffset.UTC)).orElse(null);
        List<OutfitRow> rows = jdbc.sql(SELECT_PAGE)
                .param("viewerId", viewerId)
                .param("outfitId", outfitId, Types.OTHER)
                .param("savedOnly", savedOnly)
                .param("afterSharedAt", afterSharedAt, Types.TIMESTAMP_WITH_TIMEZONE)
                .param("afterId", after.map(SharedOutfitPosition::outfitId).orElse(null), Types.OTHER)
                .param("limit", limit)
                .query(JdbcSharedOutfitRepository::mapOutfit)
                .list();
        if (rows.isEmpty()) {
            return List.of();
        }
        Map<UUID, List<SavedOutfitGarment>> garments = findGarments(rows.stream().map(OutfitRow::id).toList());
        return rows.stream().map(row -> row.with(garments.getOrDefault(row.id(), List.of()))).toList();
    }

    private Map<UUID, List<SavedOutfitGarment>> findGarments(List<UUID> outfitIds) {
        Map<UUID, List<SavedOutfitGarment>> byOutfit = new HashMap<>();
        jdbc.sql(SELECT_GARMENTS).param("outfitIds", outfitIds).query(row -> {
            byOutfit.computeIfAbsent(row.getObject("outfit_id", UUID.class), ignored -> new ArrayList<>())
                    .add(new SavedOutfitGarment(
                            row.getObject("garment_id", UUID.class),
                            OutfitSlot.valueOf(row.getString("slot_role")),
                            row.getShort("display_order"),
                            row.getString("snapshot_name"),
                            row.getString("snapshot_category"),
                            row.getString("snapshot_subtype"),
                            row.getString("snapshot_color"),
                            row.getString("snapshot_brand")));
        });
        return byOutfit;
    }

    private static OutfitRow mapOutfit(ResultSet row, int rowNumber) throws SQLException {
        return new OutfitRow(
                row.getObject("id", UUID.class),
                row.getObject("owner_account_id", UUID.class),
                row.getString("title"),
                row.getString("context_label"),
                row.getString("summary"),
                OutfitOrigin.valueOf(row.getString("origin")),
                row.getInt("match_score"),
                row.getObject("created_at", OffsetDateTime.class).toInstant(),
                row.getObject("updated_at", OffsetDateTime.class).toInstant(),
                row.getObject("shared_at", OffsetDateTime.class).toInstant(),
                row.getInt("like_count"),
                row.getBoolean("liked_by_viewer"),
                row.getBoolean("saved_by_viewer"));
    }
}
