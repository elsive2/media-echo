package io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async;

import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PostCreatedAsyncCommand extends AsyncCommand {
    private @NotNull Long id;
    private @NotNull UUID userId;

    public static PostCreatedAsyncCommand ofAggregate(@NotNull final String id, @NotNull final UUID userId) {
        PostCreatedAsyncCommand dto = new PostCreatedAsyncCommand();
        dto.setInboxKey(id);
        dto.setId(Long.valueOf(id));
        dto.setUserId(userId);
        return dto;
    }
}
