package io.github.elsive2.mediaecho.feedworker.infrastructure.persistence.redis;

import io.github.elsive2.mediaecho.feedworker.application.repository.CelebrityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public final class RedisCelebrityRepository implements CelebrityRepository {
    private static final String CELEBRITY_SET = "celebrity_users";

    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public boolean has(UUID authorId) {
        Boolean result = redisTemplate.opsForSet()
                .isMember(CELEBRITY_SET, authorId.toString());

        return Boolean.TRUE.equals(result);
    }

    @Override
    public void add(UUID authorId) {
        redisTemplate.opsForSet().add(CELEBRITY_SET, authorId.toString());
    }

    @Override
    public void remove(UUID authorId) {
        redisTemplate.opsForSet().remove(CELEBRITY_SET, authorId.toString());
    }
}
