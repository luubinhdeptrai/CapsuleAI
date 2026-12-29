package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.OutfitRepository;
import com.capsuleai.outfitadviceanduse.domain.OutfitOrigin;
import com.capsuleai.outfitadviceanduse.domain.OutfitSlot;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfit;
import com.capsuleai.outfitadviceanduse.domain.SavedOutfitGarment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link OutfitRepository} (V18 and V20, schema outfit_advice_and_use). */
public final class JdbcOutfitRepository implements OutfitRepository {

    private static final String INSERT_OUTFIT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_outfit (
                id, owner_account_id, title, context_label, summary, origin, match_score, created_at, updated_at)
            VALUES (
                :id, :ownerAccountId, :title, :contextLabel, :summary, :origin, :matchScore, :createdAt, :updatedAt)
            """;

    private static final String INSERT_OUTFIT_GARMENT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_outfit_garment (
                outfit_id, garment_id, slot_role, display_order,
                snapshot_name, snapshot_category, snapshot_subtype, snapshot_color, snapshot_brand)
            VALUES (
                :outfitId, :garmentId, :slotRole, :displayOrder,
                :snapshotName, :snapshotCategory, :snapshotSubtype, :snapshotColor, :snapshotBrand)
            """;

    private static final String SELECT_BY_ID = """
            SELECT o.id, o.owner_account_id, o.title, o.context_label, o.summary, o.origin, o.match_score,
                   o.created_at, o.updated_at, o.shared_at,
                   g.garment_id, g.slot_role, g.display_order,
                   g.snapshot_name, g.snapshot_category, g.snapshot_subtype, g.snapshot_color, g.snapshot_brand
            FROM outfit_advice_and_use.outfit_advice_and_use_outfit o
            LEFT JOIN outfit_advice_and_use.outfit_advice_and_use_outfit_garment g ON g.outfit_id = o.id
            WHERE o.owner_account_id = :ownerAccountId AND o.id = :outfitId
            ORDER BY g.display_order ASC
            """;

    private static final String SELECT_ALL_BY_OWNER = """
            SELECT o.id, o.owner_account_id, o.title, o.context_label, o.summary, o.origin, o.match_score,
                   o.created_at, o.updated_at, o.shared_at,
                   g.garment_id, g.slot_role, g.display_order,
                   g.snapshot_name, g.snapshot_category, g.snapshot_subtype, g.snapshot_color, g.snapshot_brand
            FROM outfit_advice_and_use.outfit_advice_and_use_outfit o
            LEFT JOIN outfit_advice_and_use.outfit_advice_and_use_outfit_garment g ON g.outfit_id = o.id
            WHERE o.owner_account_id = :ownerAccountId
            ORDER BY o.created_at DESC, o.id DESC, g.display_order ASC
            """;

    private static final String SELECT_BY_GARMENT = """
            SELECT o.id, o.owner_account_id, o.title, o.context_label, o.summary, o.origin, o.match_score,
                   o.created_at, o.updated_at, o.shared_at,
                   g.garment_id, g.slot_role, g.display_order,
                   g.snapshot_name, g.snapshot_category, g.snapshot_subtype, g.snapshot_color, g.snapshot_brand
            FROM outfit_advice_and_use.outfit_advice_and_use_outfit o
            LEFT JOIN outfit_advice_and_use.outfit_advice_and_use_outfit_garment g ON g.outfit_id = o.id
            WHERE o.owner_account_id = :ownerAccountId
              AND EXISTS (
                  SELECT 1 FROM outfit_advice_and_use.outfit_advice_and_use_outfit_garment filter_g
                  WHERE filter_g.outfit_id = o.id AND filter_g.garment_id = :garmentId
              )
            ORDER BY o.created_at DESC, o.id DESC, g.display_order ASC
            """;

    private static final String SHARE = """
            UPDATE outfit_advice_and_use.outfit_advice_and_use_outfit
            SET shared_at = COALESCE(shared_at, :sharedAt)
            WHERE owner_account_id = :ownerAccountId AND id = :outfitId AND origin = 'USER_CREATED'
            """;

    private static final String UNSHARE = """
            UPDATE outfit_advice_and_use.outfit_advice_and_use_outfit
            SET shared_at = NULL
            WHERE owner_account_id = :ownerAccountId AND id = :outfitId AND origin = 'USER_CREATED'
            """;

    private static final String DELETE_BY_ID = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_outfit
            WHERE owner_account_id = :ownerAccountId AND id = :outfitId
            """;

    private final JdbcClient jdbc;

    public JdbcOutfitRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void insert(SavedOutfit outfit) {
        jdbc.sql(INSERT_OUTFIT)
                .param("id", outfit.id())
                .param("ownerAccountId", outfit.ownerAccountId())
                .param("title", outfit.title())
                .param("contextLabel", outfit.contextLabel())
                .param("summary", outfit.summary())
                .param("origin", outfit.origin().name())
                .param("matchScore", outfit.matchScore())
                .param("createdAt", outfit.createdAt().atOffset(ZoneOffset.UTC))
                .param("updatedAt", outfit.updatedAt().atOffset(ZoneOffset.UTC))
                .update();

        for (SavedOutfitGarment g : outfit.garments()) {
            jdbc.sql(INSERT_OUTFIT_GARMENT)
                    .param("outfitId", outfit.id())
                    .param("garmentId", g.garmentId())
                    .param("slotRole", g.slotRole().name())
                    .param("displayOrder", g.displayOrder())
                    .param("snapshotName", g.snapshotName())
                    .param("snapshotCategory", g.snapshotCategory())
                    .param("snapshotSubtype", g.snapshotSubtype(), Types.VARCHAR)
                    .param("snapshotColor", g.snapshotColor())
                    .param("snapshotBrand", g.snapshotBrand(), Types.VARCHAR)
                    .update();
        }
    }

    @Override
    public Optional<SavedOutfit> findById(UUID ownerAccountId, UUID outfitId) {
        List<SavedOutfit> rows = jdbc.sql(SELECT_BY_ID)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitId", outfitId)
                .query(JdbcOutfitRepository::extractOutfits);
        return rows.stream().findFirst();
    }

    @Override
    public List<SavedOutfit> findAllByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_ALL_BY_OWNER)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcOutfitRepository::extractOutfits);
    }

    @Override
    public List<SavedOutfit> findByGarmentId(UUID ownerAccountId, UUID garmentId) {
        return jdbc.sql(SELECT_BY_GARMENT)
                .param("ownerAccountId", ownerAccountId)
                .param("garmentId", garmentId)
                .query(JdbcOutfitRepository::extractOutfits);
    }

    @Override
    public boolean share(UUID ownerAccountId, UUID outfitId, Instant sharedAt) {
        return jdbc.sql(SHARE)
                .param("sharedAt", sharedAt.atOffset(ZoneOffset.UTC))
                .param("ownerAccountId", ownerAccountId)
                .param("outfitId", outfitId)
                .update() > 0;
    }

    @Override
    public boolean unshare(UUID ownerAccountId, UUID outfitId) {
        return jdbc.sql(UNSHARE)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitId", outfitId)
                .update() > 0;
    }

    @Override
    public boolean deleteById(UUID ownerAccountId, UUID outfitId) {
        return jdbc.sql(DELETE_BY_ID)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitId", outfitId)
                .update() > 0;
    }

    private static List<SavedOutfit> extractOutfits(ResultSet rs) throws SQLException {
        Map<UUID, SavedOutfitBuilder> builders = new LinkedHashMap<>();
        while (rs.next()) {
            UUID id = rs.getObject("id", UUID.class);
            SavedOutfitBuilder builder = builders.computeIfAbsent(id, ignored -> {
                try {
                    OffsetDateTime sharedAt = rs.getObject("shared_at", OffsetDateTime.class);
                    return new SavedOutfitBuilder(
                            id,
                            rs.getObject("owner_account_id", UUID.class),
                            rs.getString("title"),
                            rs.getString("context_label"),
                            rs.getString("summary"),
                            OutfitOrigin.valueOf(rs.getString("origin")),
                            rs.getInt("match_score"),
                            rs.getObject("created_at", OffsetDateTime.class).toInstant(),
                            rs.getObject("updated_at", OffsetDateTime.class).toInstant(),
                            sharedAt == null ? null : sharedAt.toInstant());
                } catch (SQLException e) {
                    throw new IllegalStateException("Failed reading outfit row", e);
                }
            });
            UUID garmentId = rs.getObject("garment_id", UUID.class);
            if (garmentId != null) {
                builder.garments.add(new SavedOutfitGarment(
                        garmentId,
                        OutfitSlot.valueOf(rs.getString("slot_role")),
                        rs.getShort("display_order"),
                        rs.getString("snapshot_name"),
                        rs.getString("snapshot_category"),
                        rs.getString("snapshot_subtype"),
                        rs.getString("snapshot_color"),
                        rs.getString("snapshot_brand")));
            }
        }
        return builders.values().stream().map(SavedOutfitBuilder::build).toList();
    }

    private static final class SavedOutfitBuilder {
        final UUID id;
        final UUID ownerAccountId;
        final String title;
        final String contextLabel;
        final String summary;
        final OutfitOrigin origin;
        final int matchScore;
        final Instant createdAt;
        final Instant updatedAt;
        final Instant sharedAt;
        final List<SavedOutfitGarment> garments = new ArrayList<>();

        SavedOutfitBuilder(UUID id, UUID ownerAccountId, String title, String contextLabel, String summary,
                           OutfitOrigin origin, int matchScore, Instant createdAt,
                           Instant updatedAt, Instant sharedAt) {
            this.id = id;
            this.ownerAccountId = ownerAccountId;
            this.title = title;
            this.contextLabel = contextLabel;
            this.summary = summary;
            this.origin = origin;
            this.matchScore = matchScore;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
            this.sharedAt = sharedAt;
        }

        SavedOutfit build() {
            return new SavedOutfit(id, ownerAccountId, title, contextLabel, summary, origin, matchScore,
                    garments, createdAt, updatedAt, sharedAt);
        }
    }
}
