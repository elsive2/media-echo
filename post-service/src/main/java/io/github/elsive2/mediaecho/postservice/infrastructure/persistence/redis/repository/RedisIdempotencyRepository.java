package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.repository;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdempotencyRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public final class RedisIdempotencyRepository implements IdempotencyRepository {
    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean tryAcquire(@NotNull String idempotencyKey, @NotNull Duration ttl) {
        return Boolean.TRUE.equals(redisTemplate.opsForValue()
                .setIfAbsent(lockKey(idempotencyKey), "1", ttl));
    }

    @Override
    public @NotNull Optional<String> findResponse(@NotNull String idempotencyKey) {
        return Optional.ofNullable(redisTemplate.opsForValue().get(responseKey(idempotencyKey)));
    }

    @Override
    public void saveResponse(
            @NotNull String idempotencyKey,
            @NotNull String responseBody,
            @NotNull Duration ttl
    ) {
        redisTemplate.opsForValue().set(responseKey(idempotencyKey), responseBody, ttl);
    }

    @Override
    public void release(@NotNull String idempotencyKey) {
        redisTemplate.delete(lockKey(idempotencyKey));
    }

    private @NotNull String responseKey(@NotNull String idempotencyKey) {
        return "idemp:res:" + idempotencyKey;
    }

    private @NotNull String lockKey(@NotNull String idempotencyKey) {
        return "idemp:lock:" + idempotencyKey;
    }
}
