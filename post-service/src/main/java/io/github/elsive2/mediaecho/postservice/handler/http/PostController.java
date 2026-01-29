package io.github.elsive2.mediaecho.postservice.handler.http;

import io.github.elsive2.mediaecho.postservice.dto.request.PostCommitDto;
import io.github.elsive2.mediaecho.postservice.dto.request.PostInitDto;
import io.github.elsive2.mediaecho.postservice.dto.response.PostCreatedDto;
import io.github.elsive2.mediaecho.postservice.dto.response.PostInitiatedDto;
import io.github.elsive2.mediaecho.postservice.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/posts")
@RequiredArgsConstructor
@RestController
public class PostController {
    private final PostService postService;

    @PostMapping("/init")
    public PostInitiatedDto init(@RequestBody final PostInitDto dto) {
        return postService.init(dto);
    }

    @PostMapping("/commit")
    public PostCreatedDto commit(@RequestBody final PostCommitDto dto) {
        return postService.commit(dto);
    }
}
