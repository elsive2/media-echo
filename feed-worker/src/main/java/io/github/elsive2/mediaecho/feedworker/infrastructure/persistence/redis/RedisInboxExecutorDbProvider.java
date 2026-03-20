package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.redis;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.InboxExecutorDbProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RedisInboxExecutorDbProvider implements InboxExecutorDbProvider {
    private static final String INBOX_SET = "inbox";

    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public boolean existsByKey(String key) {
        Boolean result = redisTemplate.opsForSet()
                .isMember(INBOX_SET, key);

        return Boolean.TRUE.equals(result);
    }

    @Override
    public void saveKey(String key) {
        redisTemplate.opsForSet().add(INBOX_SET, key);
    }
}
