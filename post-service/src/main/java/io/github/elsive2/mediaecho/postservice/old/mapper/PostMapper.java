package io.github.elsive2.mediaecho.postservice.old.mapper;

import io.github.elsive2.mediaecho.postservice.old.dto.response.PostDto;
import io.github.elsive2.mediaecho.postservice.old.entity.cassandra.Post;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;

@Component
public class PostMapper {
    @NotNull
    public PostDto toDto(@NotNull final Post post) {
        PostDto.PostDtoBuilder postBuilder = PostDto.builder();

        if (!CollectionUtils.isEmpty(post.getImages())) {
            postBuilder.media(post.getImages().stream()
                    .map(PostDto.MediaDto::new) // todo: build image url
                    .toList());
        } else {
            postBuilder.media(new ArrayList<>());
        }

        if (!CollectionUtils.isEmpty(post.getTags())) {
            postBuilder.tags(post.getTags().stream()
                    .map(PostDto.TagDto::new)
                    .toList());
        } else {
            postBuilder.tags(new ArrayList<>());
        }

        return postBuilder
                .id(post.getId())
                .title(post.getTitle())
                .build();
    }
}
