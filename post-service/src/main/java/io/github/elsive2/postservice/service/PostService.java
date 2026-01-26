package io.github.elsive2.postservice.service;

import io.github.elsive2.postservice.dto.request.MediaDto;
import io.github.elsive2.postservice.dto.request.PostInitDto;
import io.github.elsive2.postservice.dto.response.MediaResponseDto;
import io.github.elsive2.postservice.dto.response.PostInitiatedResponseDto;
import io.github.elsive2.postservice.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
@Service
public class PostService {
    private final static long MAX_PART_SIZE_BYTES = 5_000_000;

    private final PostRepository postRepository;
    private final SnowflakeIdGenerator idGenerator;
    private final MinioService minioService;

    public PostInitiatedResponseDto init(final PostInitDto requestDto) {
        long id = idGenerator.generateId();

        List<CompletableFuture<MediaResponseDto>> futures = new ArrayList<>();
        for (MediaDto mediaDto : requestDto.media()) {
            UUID mediaId = UUID.randomUUID();
            UUID uploadId = UUID.randomUUID();

            futures.add(
                    minioService.preSignMultipartUpload(
                            mediaId.toString(), mediaDto.size(), MAX_PART_SIZE_BYTES
                    )
            );
        }
        CompletableFuture.allOf(
                futures.toArray(new CompletableFuture[0])
        ).join();

        List<MediaResponseDto> media = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        return new PostInitiatedResponseDto(id, media);
    }
}
