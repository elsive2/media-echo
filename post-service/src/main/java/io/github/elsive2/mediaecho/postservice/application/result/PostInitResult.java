package io.github.elsive2.mediaecho.postservice.application.result;

import lombok.Builder;

import java.util.List;

@Builder
public record PostInitResult(
        long id,
        List<? extends MediaResult> media
) { }

