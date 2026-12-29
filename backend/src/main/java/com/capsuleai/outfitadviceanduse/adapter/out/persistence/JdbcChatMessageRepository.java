package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.ChatMessageRepository;
import com.capsuleai.outfitadviceanduse.domain.ChatMessage;
import com.capsuleai.outfitadviceanduse.domain.ChatRole;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;

/** PostgreSQL implementation of {@link ChatMessageRepository} (V18, schema outfit_advice_and_use). */
public final class JdbcChatMessageRepository implements ChatMessageRepository {

    private static final String INSERT = """
            INSERT INTO outfit_advice_and_use.outfit_advice_and_use_chat_message (
                id, owner_account_id, role, message_text, created_at)
            VALUES (:id, :ownerAccountId, :role, :messageText, :createdAt)
            """;

    private static final String SELECT_ALL = """
            SELECT id, owner_account_id, role, message_text, created_at
            FROM outfit_advice_and_use.outfit_advice_and_use_chat_message
            WHERE owner_account_id = :ownerAccountId
            ORDER BY created_at ASC, id ASC
            """;

    private static final String DELETE_ALL = """
            DELETE FROM outfit_advice_and_use.outfit_advice_and_use_chat_message
            WHERE owner_account_id = :ownerAccountId
            """;

    private final JdbcClient jdbc;

    public JdbcChatMessageRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void insert(ChatMessage message) {
        jdbc.sql(INSERT)
                .param("id", message.id())
                .param("ownerAccountId", message.ownerAccountId())
                .param("role", message.role().name())
                .param("messageText", message.text())
                .param("createdAt", message.createdAt().atOffset(ZoneOffset.UTC))
                .update();
    }

    @Override
    public List<ChatMessage> findAllByOwner(UUID ownerAccountId) {
        return jdbc.sql(SELECT_ALL)
                .param("ownerAccountId", ownerAccountId)
                .query(JdbcChatMessageRepository::mapRow)
                .list();
    }

    @Override
    public void deleteAllByOwner(UUID ownerAccountId) {
        jdbc.sql(DELETE_ALL)
                .param("ownerAccountId", ownerAccountId)
                .update();
    }

    private static ChatMessage mapRow(ResultSet row, int rowNum) throws SQLException {
        return new ChatMessage(
                row.getObject("id", UUID.class),
                row.getObject("owner_account_id", UUID.class),
                ChatRole.valueOf(row.getString("role")),
                row.getString("message_text"),
                row.getObject("created_at", OffsetDateTime.class).toInstant());
    }
}
