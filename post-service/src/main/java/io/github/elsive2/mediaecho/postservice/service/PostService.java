package io.github.elsive2.mediaecho.postservice.service;

import io.github.elsive2.mediaecho.postservice.dto.PreSignMultipartUploadDto;
import io.github.elsive2.mediaecho.postservice.dto.request.PostCommitDto;
import io.github.elsive2.mediaecho.postservice.dto.request.PostInitDto;
import io.github.elsive2.mediaecho.postservice.dto.response.PostDto;
import io.github.elsive2.mediaecho.postservice.dto.response.PostInitiatedDto;
import io.github.elsive2.mediaecho.postservice.entity.cassandra.Post;
import io.github.elsive2.mediaecho.postservice.entity.redis.PostUploadRequest;
import io.github.elsive2.mediaecho.postservice.entity.redis.UploadSession;
import io.github.elsive2.mediaecho.postservice.mapper.PostMapper;
import io.github.elsive2.mediaecho.postservice.repository.cassandra.PostRepository;
import io.github.elsive2.mediaecho.postservice.repository.redis.PostUploadRequestRepository;
import io.github.elsive2.mediaecho.postservice.repository.redis.UploadSessionRepository;
import io.github.elsive2.mediaecho.sharedcontext.exception.ClientException;
import io.github.elsive2.mediaecho.sharedcontext.service.SnowflakeIdGenerator;
import io.minio.messages.Part;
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
    private final PostUploadRequestRepository postUploadRequestRepository;
    private final PostMapper postMapper;

    // todo: cqrs?
    @NotNull
    public PostInitiatedDto init(@NotNull final PostInitDto dto) {
        // todo: check idempotency with identity String redisKey = "idem:" + userId + ":" + idempotencyKey;

        // todo: refactoring
        List<CompletableFuture<PreSignMultipartUploadDto>> futures = new ArrayList<>();

        UUID idempotentKey = dto.clientRequestId();

        Optional<PostUploadRequest> postUploadRequestOpt = postUploadRequestRepository.findById(idempotentKey);

        if (postUploadRequestOpt.isPresent()) {
            PostUploadRequest postUploadRequest = postUploadRequestOpt.get();

            for (PostUploadRequest.Media mediaEl : postUploadRequest.getMedia()) {
                CompletableFuture<PreSignMultipartUploadDto> media = minioService.preSignMultipartUpload(
                        mediaEl.id().toString(), mediaEl.size()
                );

                futures.add(media);
            }

            List<PostInitiatedDto.MediaResponseDto> media = futures.stream()
                    .map(CompletableFuture::join)
                    .map(res -> PostInitiatedDto.MediaResponseDto.builder()
                            .mediaId(res.mediaId())
                            .parts(res.parts())
                            .build())
                    .toList();

            return new PostInitiatedDto(postUploadRequest.getPostId(), media);
        }

        long postId = idGenerator.generateId();

        List<UploadSession.Media> sessionMedia = new ArrayList<>();
        List<PostUploadRequest.Media> requestMedia = new ArrayList<>();
        for (PostInitDto.MediaDto mediaDto : dto.media()) {
            UUID mediaId = UUID.randomUUID();

            CompletableFuture<PreSignMultipartUploadDto> media = minioService.preSignMultipartUpload(
                    mediaId.toString(), mediaDto.size()
            );

            futures.add(media);
            requestMedia.add(new PostUploadRequest.Media(mediaId, mediaDto.size()));
        }

        List<PostInitiatedDto.MediaResponseDto> media =
                futures.stream()
                        .map(CompletableFuture::join)
                        .map(res -> {
                            sessionMedia.add(
                                    new UploadSession.Media(res.mediaId(), res.uploadUrl())
                            );

                            return PostInitiatedDto.MediaResponseDto.builder()
                                    .mediaId(res.mediaId())
                                    .parts(res.parts())
                                    .build();
                        })
                        .toList();

        UploadSession uploadSession = new UploadSession(postId, sessionMedia);
        uploadSessionRepository.save(uploadSession);

        PostUploadRequest postUploadRequest = new PostUploadRequest(idempotentKey, postId, requestMedia);
        postUploadRequestRepository.save(postUploadRequest);

        return new PostInitiatedDto(postId, media);
    }

    @NotNull
    public PostDto commit(@NotNull final PostCommitDto dto) {
        // todo: transaction
        UploadSession uploadSession = uploadSessionRepository.findById(String.valueOf(dto.id()))
                .orElseThrow(() -> new ClientException("UPLOAD_SESSION_NOT_FOUND", "Upload session not found"));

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

//            minioService.completeMultipartUpload(
//                    mediaEl.mediaId(), parts, uploadUrls.getFirst()
//            );
        }

        List<String> images = dto.media()
                .stream()
                .map(PostCommitDto.MediaDto::mediaId)
                .toList();

        Post post = Post.builder()
                .id(dto.id())
                .title(dto.title())
                .description(dto.description())
                .images(images)
                .userId(1L) // TODO: User
                .build();

        postRepository.save(post);

        return postMapper.toDto(post);
    }

    @NotNull
    public PostDto findById(@NotNull final Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> postNotFound(id));

        return postMapper.toDto(post);
    }

    private ClientException postNotFound(final Long id) {
        return new ClientException("POST_NOT_FOUND", "Post #%d not found".formatted(id));
    }
}
