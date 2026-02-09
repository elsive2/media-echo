package io.github.elsive2.mediaecho.postservice.infrastructure.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.Callable;

@Component
@RequiredArgsConstructor
public class IdempotencyExecutor {
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.idemp.ttl}")
    public long ttl;


    @SneakyThrows
    @NotNull
    public <T> T execute(
            @NotNull Callable<T> func,
            @NotNull String idempKey,
            @NotNull Class<T> responseType
    ) {
        String redisRes = redisTemplate.opsForValue().get(idempKey);

        if (StringUtils.hasText(redisRes)) {
            return objectMapper.readValue(redisRes, responseType);
        }

        T res = func.call();

        redisTemplate.opsForValue().set(
                "idemp:" + idempKey,
                objectMapper.writeValueAsString(res),
                ttl
        );

        return res;
    }
}
