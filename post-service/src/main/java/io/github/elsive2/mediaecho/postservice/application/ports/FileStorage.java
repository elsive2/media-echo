package io.github.elsive2.mediaecho.postservice.application.ports;

import com.google.common.collect.ImmutableMultimap;
import io.github.elsive2.mediaecho.postservice.application.result.PreSignMultipartUploadResult;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface FileStorage {
    public static final ImmutableMultimap<String, String> EMPTY_MAP = ImmutableMultimap.of();

    @NotNull
    String preSignUploadUrl(@NotNull String objectKey);

    @NotNull
    CompletableFuture<PreSignMultipartUploadResult> preSignMultipartUpload(
            @NotNull String objectKey, long size
    );

    @NotNull
    CompletableFuture<ObjectWriteResponse> completeMultipartUpload(
            @NotNull String objectKey,
            @NotNull Part[] parts,
            @NotNull String uploadUrl
    ) {
        return minioAsyncClient.completeMultipartUploadAsync(
                bucket, region, objectKey, uploadUrl, parts, EMPTY_MAP, EMPTY_MAP
        );
    }
}
