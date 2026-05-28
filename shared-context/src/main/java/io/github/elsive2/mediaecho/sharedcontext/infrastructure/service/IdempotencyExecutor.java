package io.github.elsive2.mediaecho.sharedcontext.infrastructure.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.IdempotencyRepository;
import io.github.elsive2.mediaecho.sharedcontext.domain.exception.RequestIsProcessingException;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.autoconfig.IdempotencyProperties;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.util.concurrent.Callable;

@RequiredArgsConstructor
public class IdempotencyExecutor {
    private final IdempotencyRepository idempotencyRepository;
    private final ObjectMapper objectMapper;
    private final IdempotencyProperties properties;

    @SneakyThrows
    public <T> T execute(
            Callable<T> func,
            String idempotencyKey,
            Class<T> responseType
    ) {
        if (!properties.isCache()) {
            return func.call();
        }

        Duration ttl = properties.getTtl();
        boolean acquired = idempotencyRepository.tryAcquire(idempotencyKey, ttl);

        if (!acquired) {
            String cached = idempotencyRepository.findResponse(idempotencyKey)
                    .orElse(null);

            if (StringUtils.hasText(cached)) {
                return objectMapper.readValue(cached, responseType);
            }

            throw new RequestIsProcessingException();
        }

        try {
            T response = func.call();

            idempotencyRepository.saveResponse(
                    idempotencyKey,
                    objectMapper.writeValueAsString(response),
                    ttl
            );

            return response;
        } catch (Exception e) {
            idempotencyRepository.release(idempotencyKey);
            throw e;
        }
    }
}
