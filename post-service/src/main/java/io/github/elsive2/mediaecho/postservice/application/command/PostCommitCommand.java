package io.github.elsive2.mediaecho.postservice.application.command;

import io.github.elsive2.mediaecho.postservice.application.dto.PartDto;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostCommitRequest;
import io.github.elsive2.mediaecho.sharedcontext.application.command.Command;
import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Builder
public record PostCommitCommand(
        @NotNull Long id,
        @NotNull String title,
        @NotNull String description,
        @NotNull Set<UUID> tags,
        @NotNull List<MediaDto> media,
        @NotNull UUID userId
) implements Command {
    public record MediaDto(
            @NotNull UUID mediaId,
            @NotNull List<PartDto> parts
    ) { }

    @NotNull
    public static PostCommitCommand fromRequest(@NotNull final PostCommitRequest request, @NotNull final UUID userId) {
        return PostCommitCommand.builder()
                .id(request.id())
                .title(request.title())
                .description(request.description())
                .tags(request.tags())
                .media(request.media().stream().map(mediaDto ->
                        new PostCommitCommand.MediaDto(
                                mediaDto.mediaId(),
                                mediaDto.parts().stream().map(partDto ->
                                        new PartDto(partDto.part(), partDto.etag())
                                ).toList()
                        )).toList()
                )
                .userId(userId)
                .build();
    }
}
