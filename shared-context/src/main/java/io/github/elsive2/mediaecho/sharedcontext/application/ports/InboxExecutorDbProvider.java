package io.github.elsive2.mediaecho.sharedcontext.application.ports;

public interface InboxExecutorDbProvider {
    boolean existsByKey(String key);

    void saveKey(String key);
}
