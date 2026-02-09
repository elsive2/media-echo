package io.github.elsive2.mediaecho.postservice.application.result;

import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record PostInitResult(
        long id,
        List<? extends MediaResult> media
) { }

