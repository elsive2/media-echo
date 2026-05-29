package io.github.elsive2.mediaecho.notificationservice.infrastructure.persistence.redis;

import io.github.elsive2.mediaecho.notificationservice.application.ports.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

@Repository
@RequiredArgsConstructor
public class RedisSubscriptionRepository implements SubscriptionRepository {
    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public void scanSubscriberIds(@NotNull UUID userId, @NotNull Consumer<List<UUID>> batchConsumer) {
        String key = "subscriptions:userId:" + userId;

        ScanOptions options = ScanOptions.scanOptions()
                .count(1000)
                .build();

        List<UUID> batch = new ArrayList<>(1000);

        try (Cursor<String> cursor = redisTemplate.opsForSet().scan(key, options)) {
            while (cursor.hasNext()) {
                batch.add(UUID.fromString(cursor.next()));

                if (batch.size() == 1000) {
                    batchConsumer.accept(batch);
                    batch = new ArrayList<>(1000);
                }
            }
        }

        if (!batch.isEmpty()) {
            batchConsumer.accept(batch);
        }
    }
}
