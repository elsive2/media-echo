package io.github.elsive2.mediaecho.sharedcontext.infrastructure.service;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.InboxExecutorDbProvider;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.dto.async.AsyncCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

public class InboxExecutor {
    private static final Logger log = LoggerFactory.getLogger(InboxExecutor.class);

    private final InboxExecutorDbProvider dbProvider;

    public InboxExecutor(InboxExecutorDbProvider dbProvider) {
        this.dbProvider = dbProvider;
    }

    public void execute(Runnable func, AsyncCommand event) {
        String key = event.getInboxKey();
        if (!StringUtils.hasText(key)) {
            throw new IllegalStateException(String.format("No key found for %s", event));
        }

        synchronized (this) {
            boolean exists = dbProvider.existsByKey(key);

            if (exists) {
                log.warn(String.format("Key %s already handled", key));
                return;
            }

            func.run();

            dbProvider.saveKey(key);
        }
    }
}
