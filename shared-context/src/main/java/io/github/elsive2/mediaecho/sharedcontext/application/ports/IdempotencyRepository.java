package io.github.elsive2.mediaecho.sharedcontext.application.ports;

import java.time.Duration;
import java.util.Optional;

public interface IdempotencyRepository {
    boolean tryAcquire(String idempotencyKey, Duration ttl);

    Optional<String> findResponse(String idempotencyKey);

    void saveResponse(
            String idempotencyKey,
            String responseBody,
            Duration ttl
    );

    void release(String idempotencyKey);
}
