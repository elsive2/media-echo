package io.github.elsive2.postservice.service;

import com.google.common.collect.ImmutableMultimap;
import io.github.elsive2.postservice.dto.PartDto;
import io.github.elsive2.postservice.dto.PreSignMultipartUploadDto;
import io.github.elsive2.postservice.dto.request.PostCommitDto;
import io.github.elsive2.postservice.dto.response.PostInitiatedDto;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioAsyncClient;
import io.minio.MinioClient;
import io.minio.ObjectWriteResponse;
import io.minio.http.Method;
import io.minio.messages.Part;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
public class MinioService {
    public static final ImmutableMultimap<String, String> EMPTY_MAP = ImmutableMultimap.of();
    public static final int PREFLIGHT_TTL_MINUTES = 15;

    private final MinioClient minioClient;
    private final MinioAsyncClient minioAsyncClient;

    @Value("${minio.bucket}")
    private String bucket;

    @Value("${minio.region}")
    private String region;

    @Value("${app.max-part-size-bytes:5000000}")
    private Long maxPartSizeBytes;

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

    /**
     * returns upload id s3
     */
    @NotNull
    @SneakyThrows
    public CompletableFuture<PreSignMultipartUploadDto> preSignMultipartUpload(
            @NotNull String objectKey,
            long fileSizeBytes
    ) {
        int partCount = (int) Math.ceil((double) fileSizeBytes / maxPartSizeBytes);

        return minioAsyncClient.createMultipartUploadAsync(
                bucket, region, objectKey, EMPTY_MAP, EMPTY_MAP
        ).thenApply((res) -> {
            String uploadId = res.result().uploadId();

            List<PartDto> parts = IntStream.rangeClosed(1, partCount)
                    .mapToObj(partNumber -> {
                        try {
                            String url = minioClient.getPresignedObjectUrl(
                                    GetPresignedObjectUrlArgs.builder()
                                            .method(Method.PUT)
                                            .bucket(bucket)
                                            .object(objectKey)
                                            .expiry(PREFLIGHT_TTL_MINUTES, TimeUnit.MINUTES)
                                            .extraQueryParams(Map.of(
                                                    "uploadId", uploadId,
                                                    "partNumber", String.valueOf(partNumber)
                                            ))
                                            .build()
                            );
                            return new PartDto(url, partNumber);
                        } catch (Exception e) {
                            throw new IllegalStateException(
                                    "Failed to generate presigned URL for part " + partNumber,
                                    e
                            );
                        }
                    })
                    .toList();
            return new PreSignMultipartUploadDto(uploadId, parts, UUID.fromString(objectKey));
        });
    }

    @NotNull
    @SneakyThrows
    public CompletableFuture<ObjectWriteResponse> completeMultipartUpload(
            @NotNull String objectKey,
            @NotNull Part[] parts,
            @NotNull String uploadUrl
    ) {
        return minioAsyncClient.completeMultipartUploadAsync(
                bucket, region, objectKey, uploadUrl, parts, EMPTY_MAP, EMPTY_MAP
        );
    }
}
