package io.github.elsive2.mediaecho.postservice.application.command;

import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostInitRequest;
import io.github.elsive2.mediaecho.sharedcontext.application.command.Command;
import jakarta.validation.Valid;
import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

@Builder
public record PostInitCommand(
        @Valid List<PostInitCommand.MediaDto> media,
        @NotNull UUID clientRequestId,
        @NotNull UUID userId
) implements Command {
    public record MediaDto(
            @NotNull String extension,
            long size
    ) {  }

    @NotNull
    public static PostInitCommand fromRequest(@NotNull final PostInitRequest request, @NotNull final UUID userId) {
        return PostInitCommand.builder()
                .clientRequestId(request.clientRequestId())
                .media(
                        request.media().stream().map(mediaDto ->
                                new PostInitCommand.MediaDto(mediaDto.extension(), mediaDto.size())
                        ).toList()
                )
                .userId(userId)
                .build();
    }
}
