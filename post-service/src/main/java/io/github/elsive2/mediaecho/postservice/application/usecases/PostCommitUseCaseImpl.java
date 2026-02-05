package io.github.elsive2.mediaecho.postservice.application.usecases;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.ports.PostRepository;
import io.github.elsive2.mediaecho.postservice.application.ports.UploadSessionRepository;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostCommitRequest;
import io.github.elsive2.mediaecho.postservice.old.dto.response.PostDto;
import io.github.elsive2.mediaecho.postservice.infrastructure.persistence.cassandra.entity.Post;
import io.github.elsive2.mediaecho.postservice.old.entity.redis.UploadSession;
import io.github.elsive2.mediaecho.sharedcontext.exception.ClientException;
import io.minio.messages.Part;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public final class PostCommitUseCaseImpl implements PostCommitUseCase {
    private final UploadSessionRepository uploadSessionRepository;
    private final PostRepository postRepository;

    @Override
    @NotNull
    public Post commit(@NotNull final PostCommitCommand command) {
        // todo: transaction
        UploadSession uploadSession = uploadSessionRepository.findById(String.valueOf(dto.id()))
                .orElseThrow(() -> new ClientException("UPLOAD_SESSION_NOT_FOUND", "Upload session not found"));

        Map<UUID, List<String>> groupedUploadSession = uploadSession.getMedia().stream().collect(
                Collectors.groupingBy(
                        UploadSession.Media::mediaId,
                        Collectors.mapping(UploadSession.Media::uploadId, Collectors.toList())
                )
        );

        for (PostCommitRequest.MediaDto mediaEl : dto.media()) {
            Part[] parts = mediaEl.parts()
                    .stream()
                    .map(partDto -> new Part(partDto.part(), partDto.etag()))
                    .toArray(Part[]::new);

            List<String> uploadUrls = groupedUploadSession.get(mediaEl.mediaId());

            if (CollectionUtils.isEmpty(uploadUrls)) {
                continue;
            }

            minioService.completeMultipartUpload(
                    generateMediaPath(dto.id(), mediaEl.mediaId()),
                    parts,
                    uploadUrls.getFirst()
            );
        }

        List<UUID> images = dto.media()
                .stream()
                .map(PostCommitRequest.MediaDto::mediaId)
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

}
