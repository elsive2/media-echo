package io.github.elsive2.mediaecho.sharedcontext.infrastructure.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.elsive2.mediaecho.sharedcontext.application.ports.InboxExecutorDbProvider;

import java.util.List;
import java.util.Optional;

public class InboxExecutor {
    private static final List<String> POSSIBLE_KEY_NAMES = List.of(
            "inboxKey",
            "inbox_key"
    );

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final InboxExecutorDbProvider dbProvider;

    public InboxExecutor(InboxExecutorDbProvider dbProvider) {
        this.dbProvider = dbProvider;
    }

    public void execute(Runnable func, String data) throws JsonProcessingException {
        JsonNode node = objectMapper.readTree(data);

        Optional<String> keyOpt = tryToGetKey(node);
        if (keyOpt.isEmpty()) {
            throw new IllegalStateException(String.format("No key found for %s", data));
        }

        synchronized (this) {
            boolean exists = dbProvider.existsByKey(keyOpt.get());

            if (exists) {
                throw new IllegalStateException(String.format("Key %s already handled", keyOpt.get()));
            }

            dbProvider.saveKey(keyOpt.get());

            func.run();
        }
    }

    private Optional<String> tryToGetKey(JsonNode node) {
        for (String key : POSSIBLE_KEY_NAMES) {
            if (node.has(key)) {
                return Optional.of(key);
            }
        }
        return Optional.empty();
    }
}
