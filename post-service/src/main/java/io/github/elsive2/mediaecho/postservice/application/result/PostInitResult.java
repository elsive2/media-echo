package io.github.elsive2.mediaecho.postservice.application.result;

import io.github.elsive2.mediaecho.sharedcontext.application.result.UseCaseResult;
import lombok.Builder;

import java.util.List;

@Builder
public record PostInitResult(
        long id,
        List<? extends MediaResult> media
) implements UseCaseResult {
}

