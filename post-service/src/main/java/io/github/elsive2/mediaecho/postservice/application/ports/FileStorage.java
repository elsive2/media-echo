package io.github.elsive2.mediaecho.postservice.application.ports;

import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface FileStorage {
    @NotNull
    CompletableFuture<PreSignMultipartUploadResult> preSignMultipartUpload(
            @NotNull String objectKey, long size
    );
}
