package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.repository_adapter;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdempotencyRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public final class PostgresIdempotencyRepository implements IdempotencyRepository {
    private final JdbcTemplate jdbcTemplate;

    @Override
    public boolean tryAcquire(@NotNull String idempotencyKey, @NotNull Duration ttl) {
        Timestamp expiresAt = Timestamp.from(Instant.now().plus(ttl));

        int affectedRows = jdbcTemplate.update("""
                INSERT INTO idempotency_entry (idempotency_key, response_body, expires_at)
                VALUES (?, NULL, ?)
                ON CONFLICT (idempotency_key) DO UPDATE
                SET response_body = NULL,
                    expires_at = EXCLUDED.expires_at
                WHERE idempotency_entry.expires_at < CURRENT_TIMESTAMP
                """, idempotencyKey, expiresAt);

        return affectedRows > 0;
    }

    @Override
    public @NotNull Optional<String> findResponse(@NotNull String idempotencyKey) {
        return jdbcTemplate.query("""
                SELECT response_body
                FROM idempotency_entry
                WHERE idempotency_key = ?
                  AND expires_at >= CURRENT_TIMESTAMP
                  AND response_body IS NOT NULL
                """, rs -> rs.next() ? Optional.ofNullable(rs.getString("response_body")) : Optional.empty(), idempotencyKey);
    }

    @Override
    public void saveResponse(
            @NotNull String idempotencyKey,
            @NotNull String responseBody,
            @NotNull Duration ttl
    ) {
        jdbcTemplate.update("""
                UPDATE idempotency_entry
                SET response_body = ?,
                    expires_at = ?
                WHERE idempotency_key = ?
                """, responseBody, Timestamp.from(Instant.now().plus(ttl)), idempotencyKey);
    }

    @Override
    public void release(@NotNull String idempotencyKey) {
        jdbcTemplate.update("DELETE FROM idempotency_entry WHERE idempotency_key = ?", idempotencyKey);
    }
}
