package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.converter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

import java.util.UUID;

import static io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSessionEntity.UploadSessionEntityId;

@Component
@Slf4j
@ReadingConverter
public final class RedisReadingPostUploadIdempConverter implements Converter<String, UploadSessionEntityId> {

    @Override
    public UploadSessionEntityId convert(String source) {
        try {
            String[] splitKey = source.split(":");
            UUID clientRequestId = UUID.fromString(splitKey[1]);
            UUID userId = UUID.fromString(splitKey[2]);

            return new UploadSessionEntityId(clientRequestId, userId);
        } catch (RuntimeException e) {
            log.error("Something went wrong while reading post upload from redis");
            throw e;
        }
    }
}
