package io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.converter;

import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.redis.entity.UploadSession;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.stereotype.Component;

@Component
@WritingConverter
public final class RedisWritingUploadSessionConverter implements Converter<UploadSession.UploadSessionId, String> {
    @Override
    public String convert(UploadSession.UploadSessionId source) {
        return "upload_session:%s:%s".formatted(source.postId(), source.userId());
    }
}
