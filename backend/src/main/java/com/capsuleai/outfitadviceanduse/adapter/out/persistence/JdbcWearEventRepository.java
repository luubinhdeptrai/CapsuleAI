package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.WearEventRepository;
import com.capsuleai.outfitadviceanduse.domain.WearEvent;
import com.capsuleai.outfitadviceanduse.domain.WearEventGarment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link WearEventRepository} (V18, schema outfit_advice_and_use). */
public final class JdbcWearEventRepository implements WearEventRepository {

    private static final String INSERT_EVENT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_wear_event (
                id, owner_account_id, outfit_id, outfit_title, worn_on, created_at, updated_at)
            VALUES (
                :id, :ownerAccountId, :outfitId, :outfitTitle, :wornOn, :createdAt, :updatedAt)
            """;

    private static final String INSERT_GARMENT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_wear_garment (
                wear_event_id, garment_id, snapshot_name, snapshot_category, snapshot_color)
            VALUES (
                :wearEventId, :garmentId, :snapshotName, :snapshotCategory, :snapshotColor)
            """;

    private static final String UPDATE_EVENT = """
            UPDATE outfit_advice_and_use.outfit_advice_and_use_wear_event
            SET outfit_title = :outfitTitle,
                worn_on = :wornOn,
                updated_at = :updatedAt
            WHERE id = :id AND owner_account_id = :ownerAccountId
            """;

    private static final String DELETE_GARMENTS = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_wear_garment
            WHERE wear_event_id = :wearEventId
            """;

    private static final String SELECT_BY_ID = """
            SELECT e.id, e.owner_account_id, e.outfit_id, e.outfit_title, e.worn_on, e.created_at, e.updated_at,
                   g.garment_id, g.snapshot_name, g.snapshot_category, g.snapshot_color
            FROM outfit_advice_and_use.outfit_advice_and_use_wear_event e
            LEFT JOIN outfit_advice_and_use.outfit_advice_and_use_wear_garment g ON g.wear_event_id = e.id
            WHERE e.owner_account_id = :ownerAccountId AND e.id = :id
            ORDER BY g.snapshot_category ASC, g.snapshot_name ASC
            """;

    private static final String SELECT_ALL_BY_OWNER = """
            SELECT e.id, e.owner_account_id, e.outfit_id, e.outfit_title, e.worn_on, e.created_at, e.updated_at,
                   g.garment_id, g.snapshot_name, g.snapshot_category, g.snapshot_color
            FROM outfit_advice_and_use.outfit_advice_and_use_wear_event e
            LEFT JOIN outfit_advice_and_use.outfit_advice_and_use_wear_garment g ON g.wear_event_id = e.id
            WHERE e.owner_account_id = :ownerAccountId
            ORDER BY e.worn_on DESC, e.created_at DESC, e.id DESC, g.snapshot_category ASC, g.snapshot_name ASC
            """;

    private static final String DELETE_EVENT = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_wear_event
            WHERE owner_account_id = :ownerAccountId AND id = :id
            """;

    private final JdbcClient jdbc;

    public JdbcWearEventRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void insert(WearEvent event) {
        jdbc.sql(INSERT_EVENT)
                .param("id", event.id())
                .param("ownerAccountId", event.ownerAccountId())
                .param("outfitId", event.outfitId(), Types.OTHER)
                .param("outfitTitle", event.outfitTitle())
                .param("wornOn", event.wornOn())
                .param("createdAt", event.createdAt().atOffset(ZoneOffset.UTC))
                .param("updatedAt", event.updatedAt().atOffset(ZoneOffset.UTC))
                .update();
        insertGarments(event);
    }

    @Override
    public boolean update(WearEvent event) {
        int rows = jdbc.sql(UPDATE_EVENT)
                .param("id", event.id())
                .param("ownerAccountId", event.ownerAccountId())
                .param("outfitTitle", event.outfitTitle())
                .param("wornOn", event.wornOn())
                .param("updatedAt", event.updatedAt().atOffset(ZoneOffset.UTC))
                .update();
        if (rows == 0) {
            return false;
        }
        jdbc.sql(DELETE_GARMENTS)
                .param("wearEventId", event.id())
                .update();
        insertGarments(event);
        return true;
    }

    @Override
    public Optional<WearEvent> findById(UUID ownerAccountId, UUID wearEventId) {
        List<WearEvent> events = jdbc.sql(SELECT_BY_ID)
                .param("ownerAccountId", ownerAccountId)
                .param("id", wearEventId)
                .query(JdbcWearEventRepository::extractEvents);
        return events.stream().findFirst();
    }

    @Override
    public List<WearEvent> findAllByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_ALL_BY_OWNER)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcWearEventRepository::extractEvents);
    }

    @Override
    public boolean deleteById(UUID ownerAccountId, UUID wearEventId) {
        return jdbc.sql(DELETE_EVENT)
                .param("ownerAccountId", ownerAccountId)
                .param("id", wearEventId)
                .update() > 0;
    }

    private void insertGarments(WearEvent event) {
        for (WearEventGarment g : event.garments()) {
            jdbc.sql(INSERT_GARMENT)
                    .param("wearEventId", event.id())
                    .param("garmentId", g.garmentId())
                    .param("snapshotName", g.snapshotName())
                    .param("snapshotCategory", g.snapshotCategory())
                    .param("snapshotColor", g.snapshotColor())
                    .update();
        }
    }

    private static List<WearEvent> extractEvents(ResultSet rs) throws SQLException {
        Map<UUID, WearEventBuilder> builders = new LinkedHashMap<>();
        while (rs.next()) {
            UUID id = rs.getObject("id", UUID.class);
            WearEventBuilder builder = builders.computeIfAbsent(id, ignored -> {
                try {
                    return new WearEventBuilder(
                            id,
                            rs.getObject("owner_account_id", UUID.class),
                            rs.getObject("outfit_id", UUID.class),
                            rs.getString("outfit_title"),
                            rs.getObject("worn_on", LocalDate.class),
                            rs.getObject("created_at", OffsetDateTime.class).toInstant(),
                            rs.getObject("updated_at", OffsetDateTime.class).toInstant());
                } catch (SQLException e) {
                    throw new IllegalStateException("Failed reading wear event row", e);
                }
            });
            UUID garmentId = rs.getObject("garment_id", UUID.class);
            if (garmentId != null) {
                builder.garments.add(new WearEventGarment(
                        garmentId,
                        rs.getString("snapshot_name"),
                        rs.getString("snapshot_category"),
                        rs.getString("snapshot_color")));
            }
        }
        return builders.values().stream().map(WearEventBuilder::build).toList();
    }

    private static final class WearEventBuilder {
        final UUID id;
        final UUID ownerAccountId;
        final UUID outfitId;
        final String outfitTitle;
        final LocalDate wornOn;
        final Instant createdAt;
        final Instant updatedAt;
        final List<WearEventGarment> garments = new ArrayList<>();

        WearEventBuilder(UUID id, UUID ownerAccountId, UUID outfitId, String outfitTitle, LocalDate wornOn,
                         Instant createdAt, Instant updatedAt) {
            this.id = id;
            this.ownerAccountId = ownerAccountId;
            this.outfitId = outfitId;
            this.outfitTitle = outfitTitle;
            this.wornOn = wornOn;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }

        WearEvent build() {
            return new WearEvent(id, ownerAccountId, outfitId, outfitTitle, wornOn, garments, createdAt, updatedAt);
        }
    }
}
