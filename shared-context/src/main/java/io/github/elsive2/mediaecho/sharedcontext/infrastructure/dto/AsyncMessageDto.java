package io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto;

import lombok.Data;

@Data
public abstract class AsyncMessageDto {
    private String inboxKey;
}
