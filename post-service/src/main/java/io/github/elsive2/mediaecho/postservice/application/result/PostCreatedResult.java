package io.github.elsive2.mediaecho.postservice.application.result;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.TagId;
import lombok.Builder;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.stream.Collectors;

@Builder
public record PostCreatedResult(
        @NotNull Long id,
        @NotNull String title,
        @NotNull String description,
        @NotNull Set<String> imageUrls,
        @NotNull Set<String> tags
) {
    @NotNull
    public static PostCreatedResult ofPostAggregate(@NotNull final Post post, @NotNull Set<String> urls) {
        return PostCreatedResult.builder()
                .id(post.id().id())
                .title(post.title())
                .description(post.description())
                .imageUrls(urls)
                .tags(post.tags().stream().map(TagId::toString).collect(Collectors.toSet())) // TODO: Tag mapping
                .build();
    }
}
