package io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async;

import io.github.elsive2.mediaecho.sharedcontext.application.command.Command;
import lombok.Data;

@Data
public abstract class AsyncCommand implements Command {
    private String inboxKey;
}
