package io.github.elsive2.postservice.service;

import com.google.common.collect.ImmutableMultimap;
import io.github.elsive2.postservice.dto.response.PostInitiatedResponseDto;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioAsyncClient;
import io.minio.MinioClient;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
public class MinioService {
    private final MinioClient minioClient;
    private final MinioAsyncClient minioAsyncClient;

    @Value("${minio.bucket}")
    private String bucket;

    @Value("${minio.region}")
    private String region;

    @NotNull
    @SneakyThrows
    public String preSignUploadUrl(@NotNull String objectKey) {
        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(Method.PUT)
                        .bucket(bucket)
                        .object(objectKey)
                        .expiry(15, TimeUnit.MINUTES)
                        .build()
        );
    }

    @SneakyThrows
    public CompletableFuture<PostInitiatedResponseDto.MediaResponseDto> preSignMultipartUpload(
            @NotNull String objectKey,
            long fileSizeBytes,
            long partSizeBytes
    ) {
        int partCount = (int) Math.ceil((double)fileSizeBytes / partSizeBytes);

        return minioAsyncClient.createMultipartUploadAsync(
                bucket, region, objectKey, ImmutableMultimap.of(), ImmutableMultimap.of()
        ).thenApply((res) -> {
            String uploadId = res.result().uploadId();

            List<PostInitiatedResponseDto.MediaResponseDto.PartDto> parts = IntStream.rangeClosed(1, partCount)
                    .mapToObj(partNumber -> {
                        try {
                            String url = minioClient.getPresignedObjectUrl(
                                    GetPresignedObjectUrlArgs.builder()
                                            .method(Method.PUT)
                                            .bucket(bucket)
                                            .object(objectKey)
                                            .expiry(15, TimeUnit.MINUTES)
                                            .extraQueryParams(Map.of(
                                                    "uploadId", uploadId,
                                                    "partNumber", String.valueOf(partNumber)
                                            ))
                                            .build()
                            );
                            return new PostInitiatedResponseDto.MediaResponseDto.PartDto(url, partNumber);
                        } catch (Exception e) {
                            // TODO: How to handle
                            throw new RuntimeException(e);
                        }
                    })
                    .toList();

            // TODO: What is media id
            UUID mediaId = UUID.randomUUID();
            return new PostInitiatedResponseDto.MediaResponseDto(mediaId, uploadId, parts);
        });

    }

    private static <T> CompletableFuture<T> failedFuture(Throwable t) {
        CompletableFuture<T> future = new CompletableFuture<>();
        future.completeExceptionally(t);
        return future;
    }
}
