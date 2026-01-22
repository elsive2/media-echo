package io.github.elsive2.postservice.service;

import io.github.elsive2.postservice.dto.request.PostInitDto;
import io.github.elsive2.postservice.dto.response.MediaResponseDto;
import io.github.elsive2.postservice.dto.response.PostInitiatedResponseDto;
import io.github.elsive2.postservice.repository.PostRepository;
import io.github.elsive2.postservice.service.common.SnowflakeIdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PostService {
    private final PostRepository postRepository;
    private final SnowflakeIdGenerator idGenerator;

    public PostInitiatedResponseDto init(PostInitDto requestDto) {
        long id = idGenerator.generateId();

        // S3 preflight requests
    }
}
