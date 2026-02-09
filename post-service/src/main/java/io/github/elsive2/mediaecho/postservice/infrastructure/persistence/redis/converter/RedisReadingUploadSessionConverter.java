package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.converter;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@ReadingConverter
public final class RedisReadingUploadSessionConverter implements Converter<String, UploadSession.UploadSessionId> {

    @Override
    public UploadSession.UploadSessionId convert(String source) {
        try {
            String[] splitKey = source.split(":");
            Long postId = Long.parseLong(splitKey[1]);
            UUID userId = UUID.fromString(splitKey[2]);

            return new UploadSession.UploadSessionId(postId, userId);
        } catch (RuntimeException e) {
            log.error("Something went wrong while reading upload post idemp from redis");
            throw e;
        }
    }
}
