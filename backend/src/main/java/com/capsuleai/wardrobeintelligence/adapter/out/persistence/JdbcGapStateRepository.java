package com.capsuleai.wardrobeintelligence.adapter.out.persistence;

import com.capsuleai.wardrobeintelligence.application.ports.GapStateRepository;
import com.capsuleai.wardrobeintelligence.domain.GapState;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link GapStateRepository} (V19, schema wardrobe_intelligence). */
public final class JdbcGapStateRepository implements GapStateRepository {

    private static final String SELECT_BY_OWNER = """
            SELECT owner_account_id, gap_id, wishlisted, owned_marked, updated_at
            FROM wardrobe_intelligence.wardrobe_intelligence_gap_state
            WHERE owner_account_id = :ownerAccountId
            ORDER BY gap_id ASC
            """;

    private static final String SELECT_ONE = """
            SELECT owner_account_id, gap_id, wishlisted, owned_marked, updated_at
            FROM wardrobe_intelligence.wardrobe_intelligence_gap_state
            WHERE owner_account_id = :ownerAccountId AND gap_id = :gapId
            """;

    private static final String UPSERT = """
            INSERT INTO wardrobe_intelligence.wardrobe_intelligence_gap_state (
                owner_account_id, gap_id, wishlisted, owned_marked, updated_at)
            VALUES (:ownerAccountId, :gapId, :wishlisted, :ownedMarked, :updatedAt)
            ON CONFLICT (owner_account_id, gap_id)
            DO UPDATE SET wishlisted = EXCLUDED.wishlisted,
                          owned_marked = EXCLUDED.owned_marked,
                          updated_at = EXCLUDED.updated_at
            """;

    private final JdbcClient jdbc;

    public JdbcGapStateRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<GapState> findByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_BY_OWNER)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcGapStateRepository::mapRow)
                .list();
    }

    @Override
    public Optional<GapState> find(UUID ownerAccountId, String gapId) {
        return jdbc.sql(SELECT_ONE)
                .param("ownerAccountId", ownerAccountId)
                .param("gapId", gapId)
                .query(JdbcGapStateRepository::mapRow)
                .optional();
    }

    @Override
    public GapState upsert(GapState state) {
        jdbc.sql(UPSERT)
                .param("ownerAccountId", state.ownerAccountId())
                .param("gapId", state.gapId())
                .param("wishlisted", state.wishlisted())
                .param("ownedMarked", state.ownedMarked())
                .param("updatedAt", Timestamp.from(state.updatedAt()))
                .update();
        return state;
    }

    private static GapState mapRow(ResultSet row, int rowNum) throws SQLException {
        OffsetDateTime updatedAt = row.getObject("updated_at", OffsetDateTime.class);
        return new GapState(
                row.getObject("owner_account_id", UUID.class),
                row.getString("gap_id"),
                row.getBoolean("wishlisted"),
                row.getBoolean("owned_marked"),
                updatedAt.toInstant().atOffset(ZoneOffset.UTC).toInstant());
    }
}
