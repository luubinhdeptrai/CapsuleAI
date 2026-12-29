package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.SavedLookRepository;
import com.capsuleai.outfitadviceanduse.domain.SavedLook;
import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link SavedLookRepository} (V18, schema outfit_advice_and_use). */
public final class JdbcSavedLookRepository implements SavedLookRepository {

    private static final String UPSERT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_saved_look (
                owner_account_id, outfit_key, title, context_label, garment_ids, saved_at)
            VALUES (?, ?, ?, ?, ?, ?)
            ON CONFLICT (owner_account_id, outfit_key)
            DO UPDATE SET title = EXCLUDED.title,
                          context_label = EXCLUDED.context_label,
                          garment_ids = EXCLUDED.garment_ids,
                          saved_at = EXCLUDED.saved_at
            """;

    private static final String SELECT_ONE = """
            SELECT owner_account_id, outfit_key, title, context_label, garment_ids, saved_at
            FROM outfit_advice_and_use.outfit_advice_and_use_saved_look
            WHERE owner_account_id = :ownerAccountId AND outfit_key = :outfitKey
            """;

    private static final String SELECT_ALL = """
            SELECT owner_account_id, outfit_key, title, context_label, garment_ids, saved_at
            FROM outfit_advice_and_use.outfit_advice_and_use_saved_look
            WHERE owner_account_id = :ownerAccountId
            ORDER BY saved_at DESC
            """;

    private static final String DELETE_ONE = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_saved_look
            WHERE owner_account_id = :ownerAccountId AND outfit_key = :outfitKey
            """;

    private final JdbcClient jdbc;
    private final JdbcTemplate jdbcTemplate;

    public JdbcSavedLookRepository(JdbcClient jdbc, JdbcTemplate jdbcTemplate) {
        this.jdbc = jdbc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public SavedLook upsert(SavedLook look) {
        jdbcTemplate.update(connection -> {
            var ps = connection.prepareStatement(UPSERT);
            ps.setObject(1, look.ownerAccountId());
            ps.setString(2, look.outfitKey());
            ps.setString(3, look.title());
            ps.setString(4, look.contextLabel());
            Array uuidArray = connection.createArrayOf("uuid", look.garmentIds().toArray(UUID[]::new));
            ps.setArray(5, uuidArray);
            ps.setTimestamp(6, Timestamp.from(look.savedAt()));
            return ps;
        });
        return look;
    }

    @Override
    public Optional<SavedLook> find(UUID ownerAccountId, String outfitKey) {
        return jdbc.sql(SELECT_ONE)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitKey", outfitKey)
                .query(JdbcSavedLookRepository::mapRow)
                .optional();
    }

    @Override
    public List<SavedLook> findAllByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_ALL)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcSavedLookRepository::mapRow)
                .list();
    }

    @Override
    public void delete(UUID ownerAccountId, String outfitKey) {
        jdbc.sql(DELETE_ONE)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitKey", outfitKey)
                .update();
    }

    private static SavedLook mapRow(ResultSet row, int rowNum) throws SQLException {
        Array array = row.getArray("garment_ids");
        List<UUID> garmentIds = new ArrayList<>();
        if (array != null) {
            Object raw = array.getArray();
            if (raw instanceof Object[] items) {
                for (Object item : items) {
                    if (item instanceof UUID u) {
                        garmentIds.add(u);
                    } else if (item != null) {
                        garmentIds.add(UUID.fromString(item.toString()));
                    }
                }
            }
            array.free();
        }
        OffsetDateTime savedAt = row.getObject("saved_at", OffsetDateTime.class);
        return new SavedLook(
                row.getObject("owner_account_id", UUID.class),
                row.getString("outfit_key"),
                row.getString("title"),
                row.getString("context_label"),
                garmentIds,
                savedAt.toInstant().atOffset(ZoneOffset.UTC).toInstant());
    }
}
