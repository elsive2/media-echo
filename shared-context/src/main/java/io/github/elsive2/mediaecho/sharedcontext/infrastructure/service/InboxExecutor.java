package io.github.elsive2.mediaecho.sharedcontext.infrastructure.service;

import io.github.elsive2.mediaecho.sharedcontext.application.ports.InboxExecutorDbProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

public class InboxExecutor {
    private static final List<String> POSSIBLE_KEY_NAMES = List.of(
            "inboxKey",
            "inbox_key"
    );
    private static final Logger log = LoggerFactory.getLogger(InboxExecutor.class);

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final InboxExecutorDbProvider dbProvider;

    public InboxExecutor(InboxExecutorDbProvider dbProvider) {
        this.dbProvider = dbProvider;
    }

    public void execute(Runnable func, String data) {
        JsonNode node = objectMapper.readTree(data);

        Optional<String> keyOpt = tryToGetKey(node);
        if (keyOpt.isEmpty()) {
            throw new IllegalStateException(String.format("No key found for %s", data));
        }

        synchronized (this) {
            boolean exists = dbProvider.existsByKey(keyOpt.get());

            if (exists) {
                log.warn(String.format("Key %s already handled", keyOpt.get()));
                return;
            }

            func.run();

            dbProvider.saveKey(keyOpt.get());
        }
    }

    private Optional<String> tryToGetKey(JsonNode node) {
        for (String key : POSSIBLE_KEY_NAMES) {
            if (node.has(key)) {
                return Optional.of(node.get(key).stringValue());
            }
        }
        return Optional.empty();
    }
}
