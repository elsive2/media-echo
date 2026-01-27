package io.github.elsive2.postservice.service;

import io.github.elsive2.postservice.dto.PreSignMultipartUploadDto;
import io.github.elsive2.postservice.dto.request.PostCommitDto;
import io.github.elsive2.postservice.dto.request.PostInitDto;
import io.github.elsive2.postservice.dto.response.PostCreatedDto;
import io.github.elsive2.postservice.dto.response.PostInitiatedDto;
import io.github.elsive2.postservice.entity.cassandra.Post;
import io.github.elsive2.postservice.entity.redis.UploadSession;
import io.github.elsive2.postservice.exception.PostDraftNotFoundException;
import io.github.elsive2.postservice.repository.PostRepository;
import io.github.elsive2.postservice.repository.redis.UploadSessionRepository;
import io.minio.ObjectWriteResponse;
import io.minio.messages.Part;
import io.minio.messages.Upload;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class PostService {
    private final PostRepository postRepository;
    private final SnowflakeIdGenerator idGenerator;
    private final MinioService minioService;
    private final UploadSessionRepository uploadSessionRepository;

    @NotNull
    public PostInitiatedDto init(@NotNull final PostInitDto dto) {
        // TODO: Check idempotent key, same data but new pre-signed urls
        UUID uuid = dto.clientRequestId();

        long postId = idGenerator.generateId();

        List<UploadSession.Media> sessionMedia = new ArrayList<>();
        List<CompletableFuture<PreSignMultipartUploadDto>> futures = new ArrayList<>();

        for (PostInitDto.MediaDto mediaDto : dto.media()) {
            UUID mediaId = UUID.randomUUID();

            CompletableFuture<PreSignMultipartUploadDto> media = minioService.preSignMultipartUpload(
                    mediaId.toString(), mediaDto.size()
            );

            futures.add(media);
        }

        List<PostInitiatedDto.MediaResponseDto> media = futures.stream()
                .map(CompletableFuture::join)
                .peek(res -> sessionMedia.add(
                        new UploadSession.Media(res.mediaId(), res.uploadUrl())
                ))
                .map(res -> PostInitiatedDto.MediaResponseDto.builder()
                        .mediaId(res.mediaId())
                        .parts(res.parts())
                        .build()
                )
                .toList();

        UploadSession uploadSession = new UploadSession(postId, sessionMedia);
        uploadSessionRepository.save(uploadSession);

        return new PostInitiatedDto(postId, media);
    }

    @NotNull
    public PostCreatedDto commit(@NotNull final PostCommitDto dto) {
        List<CompletableFuture<ObjectWriteResponse>> futures = new ArrayList<>();

        UploadSession uploadSession = uploadSessionRepository.findById(String.valueOf(dto.id()))
                .orElseThrow(PostDraftNotFoundException::new);

        Map<UUID, List<String>> groupedUploadSession = uploadSession.getMedia().stream().collect(
                Collectors.groupingBy(
                        UploadSession.Media::mediaId,
                        Collectors.mapping(UploadSession.Media::uploadId, Collectors.toList())
                )
        );

        for (PostCommitDto.MediaDto mediaEl : dto.media()) {
            Part[] parts = mediaEl.parts()
                    .stream()
                    .map(partDto -> new Part(partDto.part(), partDto.etag()))
                    .toArray(Part[]::new);

            List<String> uploadUrls = groupedUploadSession.get(
                    UUID.fromString(mediaEl.mediaId())
            );

            if (CollectionUtils.isEmpty(uploadUrls)) {
                continue;
            }

            // Join all parts
            futures.add(minioService.completeMultipartUpload(
                    mediaEl.mediaId(), parts, uploadUrls.getFirst()
            ));
        }

        futures.forEach(CompletableFuture::join);

        Post.builder()
                .id(dto.id())
                .title(dto.title())
                .description(dto.description())
//                .images()
                .userId(1L)
                .build();

        return PostCreatedDto.builder().build();
    }
}
