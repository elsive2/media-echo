package io.github.elsive2.mediaecho.postservice.application.result;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.postservice.domain.post.TagId;
import io.github.elsive2.mediaecho.sharedcontext.application.result.UseCaseResult;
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
) implements UseCaseResult {
    @NotNull
    public static PostCreatedResult ofAggregate(@NotNull final Post post, @NotNull Set<String> urls) {
        return PostCreatedResult.builder()
                .id(post.getId().id())
                .title(post.getTitle())
                .description(post.getDescription())
                .imageUrls(urls)
                .tags(post.getTags().stream().map(TagId::toString).collect(Collectors.toSet())) // TODO: Tag mapping
                .build();
    }
}
