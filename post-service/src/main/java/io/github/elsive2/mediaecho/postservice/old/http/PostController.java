package io.github.elsive2.mediaecho.postservice.old.http;

import io.github.elsive2.mediaecho.postservice.old.dto.request.PostCommitDto;
import io.github.elsive2.mediaecho.postservice.old.dto.request.PostInitDto;
import io.github.elsive2.mediaecho.postservice.old.dto.response.PostDto;
import io.github.elsive2.mediaecho.postservice.old.dto.response.PostInitiatedDto;
import io.github.elsive2.mediaecho.postservice.old.service.PostService;
import jakarta.validation.Valid;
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
    public PostInitiatedDto init(@Valid @RequestBody final PostInitDto dto) {
        return postService.init(dto);
    }

    @PostMapping("/commit")
    public PostDto commit(@Valid @RequestBody final PostCommitDto dto) {
        return postService.commit(dto);
    }
}
