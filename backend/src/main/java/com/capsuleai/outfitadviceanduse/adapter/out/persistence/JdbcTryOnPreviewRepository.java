package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.TryOnPreviewRepository;
import com.capsuleai.outfitadviceanduse.domain.TryOnPreview;
import java.sql.Array;
import java.sql.Timestamp;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;

/** PostgreSQL implementation of {@link TryOnPreviewRepository} (V18, schema outfit_advice_and_use). */
public final class JdbcTryOnPreviewRepository implements TryOnPreviewRepository {

    private static final String INSERT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_try_on_preview (
                id, owner_account_id, outfit_id, model_preset, status, summary, garment_ids, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public JdbcTryOnPreviewRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void insert(TryOnPreview preview) {
        jdbcTemplate.update(connection -> {
            var ps = connection.prepareStatement(INSERT);
            ps.setObject(1, preview.id());
            ps.setObject(2, preview.ownerAccountId());
            ps.setString(3, preview.outfitId());
            ps.setString(4, preview.modelPreset());
            ps.setString(5, preview.status());
            ps.setString(6, preview.summary());
            Array uuidArray = connection.createArrayOf("uuid", preview.garmentIds().toArray(UUID[]::new));
            ps.setArray(7, uuidArray);
            ps.setTimestamp(8, Timestamp.from(preview.createdAt()));
            return ps;
        });
    }
}
