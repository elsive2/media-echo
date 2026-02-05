package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.stereotype.Component;

import static io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.PostUploadIdempEntity.*;

@Component
@WritingConverter
public final class RedisWritingPostUploadIdempConverter implements Converter<PostUploadIdempEntityId, String> {
    @Override
    public String convert(PostUploadIdempEntityId source) {
        return "idemp:%s:%s".formatted(source.clientRequestId(), source.userId());
    }
}
