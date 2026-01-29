package io.github.elsive2.mediaecho.postservice.mapper;

import io.github.elsive2.mediaecho.postservice.dto.response.PostDto;
import io.github.elsive2.mediaecho.postservice.entity.cassandra.Post;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PostMapper {
    @NotNull
    public PostDto toDto(@NotNull final Post post) {
        List<PostDto.MediaDto> media = post.getImages().stream()
                .map(PostDto.MediaDto::new) // todo: build image url
                .toList();

        List<PostDto.TagDto> tags = post.getTags().stream()
                .map(PostDto.TagDto::new)
                .toList();

        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .media(media)
                .tags(tags)
                .build();
    }
}
