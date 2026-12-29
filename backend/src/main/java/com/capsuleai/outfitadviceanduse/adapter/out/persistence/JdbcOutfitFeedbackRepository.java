package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.OutfitFeedbackRepository;
import com.capsuleai.outfitadviceanduse.domain.FeedbackSentiment;
import com.capsuleai.outfitadviceanduse.domain.OutfitFeedback;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link OutfitFeedbackRepository} (V18, schema outfit_advice_and_use). */
public final class JdbcOutfitFeedbackRepository implements OutfitFeedbackRepository {

    private static final String UPSERT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_feedback (
                owner_account_id, outfit_key, sentiment, created_at, updated_at)
            VALUES (:ownerAccountId, :outfitKey, :sentiment, :now, :now)
            ON CONFLICT (owner_account_id, outfit_key)
            DO UPDATE SET sentiment = EXCLUDED.sentiment, updated_at = EXCLUDED.updated_at
            RETURNING owner_account_id, outfit_key, sentiment, created_at, updated_at
            """;

    private static final String SELECT_ONE = """
            SELECT owner_account_id, outfit_key, sentiment, created_at, updated_at
            FROM outfit_advice_and_use.outfit_advice_and_use_feedback
            WHERE owner_account_id = :ownerAccountId AND outfit_key = :outfitKey
            """;

    private static final String SELECT_ALL = """
            SELECT owner_account_id, outfit_key, sentiment, created_at, updated_at
            FROM outfit_advice_and_use.outfit_advice_and_use_feedback
            WHERE owner_account_id = :ownerAccountId
            ORDER BY updated_at DESC
            """;

    private static final String DELETE_ONE = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_feedback
            WHERE owner_account_id = :ownerAccountId AND outfit_key = :outfitKey
            """;

    private final JdbcClient jdbc;

    public JdbcOutfitFeedbackRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public OutfitFeedback upsert(UUID ownerAccountId, String outfitKey, FeedbackSentiment sentiment, Instant now) {
        return jdbc.sql(UPSERT)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitKey", outfitKey)
                .param("sentiment", sentiment.name())
                .param("now", now.atOffset(ZoneOffset.UTC))
                .query(JdbcOutfitFeedbackRepository::mapRow)
                .single();
    }

    @Override
    public Optional<OutfitFeedback> find(UUID ownerAccountId, String outfitKey) {
        return jdbc.sql(SELECT_ONE)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitKey", outfitKey)
                .query(JdbcOutfitFeedbackRepository::mapRow)
                .optional();
    }

    @Override
    public List<OutfitFeedback> findAllByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_ALL)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcOutfitFeedbackRepository::mapRow)
                .list();
    }

    @Override
    public void delete(UUID ownerAccountId, String outfitKey) {
        jdbc.sql(DELETE_ONE)
                .param("ownerAccountId", ownerAccountId)
                .param("outfitKey", outfitKey)
                .update();
    }

    private static OutfitFeedback mapRow(ResultSet row, int rowNum) throws SQLException {
        return new OutfitFeedback(
                row.getObject("owner_account_id", UUID.class),
                row.getString("outfit_key"),
                FeedbackSentiment.valueOf(row.getString("sentiment")),
                row.getObject("created_at", OffsetDateTime.class).toInstant(),
                row.getObject("updated_at", OffsetDateTime.class).toInstant());
    }
}
