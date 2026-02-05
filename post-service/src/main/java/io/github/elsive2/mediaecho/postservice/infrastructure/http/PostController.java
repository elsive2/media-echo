package io.github.elsive2.mediaecho.postservice.infrastructure.http;

import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCase;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostInitRequest;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.SuccessResponse;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostCommitRequest;
import io.github.elsive2.mediaecho.postservice.old.dto.response.PostDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RequestMapping("/posts")
@RestController
public class PostController {
    private final PostInitUseCase postInitUseCase;

    @PostMapping("init")
    public SuccessResponse init(@Valid @RequestBody final PostInitRequest request) {
        PostInitCommand command = mapFromInitRequestToCommand(request);
        postInitUseCase.handle(command);

        return new SuccessResponse("created");
    }

    @PostMapping("/commit")
    public PostDto commit(@Valid @RequestBody final PostCommitRequest dto) {
        return postService.commit(dto);
    }

    @NotNull
    private PostInitCommand mapFromInitRequestToCommand(@NotNull PostInitRequest request) {
        return PostInitCommand.builder()
                .clientRequestId(request.clientRequestId())
                .media(
                        request.media().stream().map(mediaDto ->
                                new PostInitCommand.MediaDto(mediaDto.type(), mediaDto.size())
                        ).toList()
                )
                .userId(UUID.fromString("d04ae53e-20e4-4cdb-81a4-115e7d0bea5c"))
                .build();
    }
}
