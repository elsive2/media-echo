package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import io.github.elsive2.mediaecho.postservice.infrastructure.exception.RequestIsProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class IdempotencyExecutor {
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.idemp.ttl}")
    private long ttl;

    @Value("${app.idemp.cache:false}")
    private boolean useCache;


    @SneakyThrows
    @NotNull
    public <T> T execute(
            @NotNull Callable<T> func,
            @NotNull String idempKey,
            @NotNull Class<T> responseType
    ) {
        if (!useCache) return func.call();

        String resKey = "idemp:res:" + idempKey;
        String lockKey = "idemp:lock:" + idempKey;

        Boolean locked = redisTemplate.opsForValue()
                .setIfAbsent(lockKey, "1", ttl, TimeUnit.SECONDS);

        if (Boolean.FALSE.equals(locked)) {
            String cached = redisTemplate.opsForValue().get(resKey);

            if (StringUtils.hasText(cached)) {
                return objectMapper.readValue(cached, responseType);
            }

            throw new RequestIsProcessingException();
        }

        try {
            T res = func.call();

            redisTemplate.opsForValue().set(
                    resKey,
                    objectMapper.writeValueAsString(res),
                    ttl,
                    TimeUnit.SECONDS
            );

            return res;
        } catch (Exception e) {
            redisTemplate.delete(lockKey);
            throw e;

        }
    }
}
