package io.github.elsive2.mediaecho.postservice.infrastructure.handler.http;

import io.github.elsive2.mediaecho.postservice.application.command.PostCommitCommand;
import io.github.elsive2.mediaecho.postservice.application.command.PostInitCommand;
import io.github.elsive2.mediaecho.postservice.application.result.PostCreatedResult;
import io.github.elsive2.mediaecho.postservice.application.result.PostInitResult;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostCommitUseCase;
import io.github.elsive2.mediaecho.postservice.application.usecases.PostInitUseCase;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostCommitRequest;
import io.github.elsive2.mediaecho.postservice.infrastructure.dto.request.PostInitRequest;
import io.github.elsive2.mediaecho.postservice.infrastructure.result.CachedPostInitResult;
import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.IdempotencyExecutor;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
@RequestMapping("/posts")
@RestController
public class PostController {
    public static final UUID USER_ID = UUID.fromString("d04ae53e-20e4-4cdb-81a4-115e7d0bea5c");

    private final PostInitUseCase postInitUseCase;
    private final PostCommitUseCase postCommitUseCase;
    private final IdempotencyExecutor idempotencyExecutor;
    private final MeterRegistry meterRegistry;

    @PostMapping("/init")
    public CachedPostInitResult init(@Valid @RequestBody final PostInitRequest request) {
        String idempKey = getIdempKey(request.clientRequestId(), "post_init");

        PostInitCommand command = PostInitCommand.fromRequest(request, USER_ID);
        return idempotencyExecutor.execute(() -> {
            Timer timer = Timer.builder("post_init_duration_seconds")
                    .description("Time required for post init process")
                    .publishPercentileHistogram()
                    .tag("service", "post_service")
                    .register(meterRegistry);

            PostInitResult res = timer.record(() -> postInitUseCase.handle(command));
            // Trade-off for media result abstraction (couldn't deserialize from redis)
            return CachedPostInitResult.ofRes(Objects.requireNonNull(res));
        }, idempKey, CachedPostInitResult.class);
    }

    @PostMapping("/commit")
    public PostCreatedResult commit(@Valid @RequestBody final PostCommitRequest request) {
        String idempKey = getIdempKey(request.clientRequestId(), "post_commit");

        PostCommitCommand command = PostCommitCommand.fromRequest(request, USER_ID);
        return idempotencyExecutor.execute(() -> {
                    Timer timer = Timer.builder("post_commit_duration_seconds")
                            .description("Time required for post commit process")
                            .publishPercentileHistogram()
                            .tag("service", "post_service")
                            .register(meterRegistry);

                    return timer.record(() -> postCommitUseCase.commit(command));
                }, idempKey, PostCreatedResult.class
        );
    }

    // TODO: Concurrent update / Look at cache strategies / Strategies of concurrent update (version how it works) / Thread-safety web container like webflux

    private @NonNull String getIdempKey(@NotNull UUID clientRequestId, @NotNull String prefix) {
        return prefix + ":" + USER_ID + ":" + clientRequestId;
    }
}
