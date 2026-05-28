package io.github.elsive2.mediaecho.postservice.infrastructure.dto.async;

import io.github.elsive2.mediaecho.postservice.domain.post.Post;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.AsyncMessageDto;
import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode(callSuper = true)
@Data
public class PostCreatedAsyncMessageDto extends AsyncMessageDto {
    private @NotNull Long id;
    private @NotNull UUID userId;

    public static PostCreatedAsyncMessageDto ofAggregate(@NotNull final Post post) {
        PostCreatedAsyncMessageDto dto = new PostCreatedAsyncMessageDto();
        dto.setInboxKey(String.valueOf(post.getId().id()));
        dto.setId(post.getId().id());
        dto.setUserId(post.getUserId().id());
        return dto;
    }
}
