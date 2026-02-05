package io.github.elsive2.mediaecho.postservice.infrastructure.service.adapter;

import io.github.elsive2.mediaecho.postservice.application.ports.IdGenerator;
import io.github.elsive2.mediaecho.sharedcontext.service.SnowflakeIdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class SnowflakeIdGeneratorAdapter implements IdGenerator {
    private final SnowflakeIdGenerator idGenerator;

    @Override
    public long generateId() {
        return idGenerator.generateId();
    }
}
