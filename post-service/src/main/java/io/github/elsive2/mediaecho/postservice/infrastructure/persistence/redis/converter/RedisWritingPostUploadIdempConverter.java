package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.stereotype.Component;

import static io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSessionEntity.*;

@Component
@WritingConverter
public final class RedisWritingPostUploadIdempConverter implements Converter<UploadSessionEntityId, String> {
    @Override
    public String convert(UploadSessionEntityId source) {
        return "idemp:%s:%s".formatted(source.clientRequestId(), source.userId());
    }
}
