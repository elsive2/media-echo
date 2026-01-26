package io.github.elsive2.postservice.handler.http;

import io.github.elsive2.postservice.dto.request.PostInitDto;
import io.github.elsive2.postservice.dto.response.PostInitiatedResponseDto;
import io.github.elsive2.postservice.service.PostService;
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
    public PostInitiatedResponseDto init(@RequestBody final PostInitDto requestDto) {
        return postService.init(requestDto);
    }
}
