package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.handler.http;

import io.github.elsive2.mediaecho.sharedcontext.infrastructure.service.IdempotencyExecutor;
import io.github.elsive2.mediaecho.socialgraphservice.application.command.SubscribeCommand;
import io.github.elsive2.mediaecho.socialgraphservice.application.usecases.SubscribeUseCase;
import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.dto.result.SubscriptionSuccessResult;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController {
    private final SubscribeUseCase subscribeUseCase;
    private final IdempotencyExecutor idempotencyExecutor;

    @PostMapping("/{followeeId}")
    public SubscriptionSuccessResult subscribe(
            @PathVariable UUID followeeId,
            @AuthenticationPrincipal Jwt jwt
    ) {

        UUID followerId = UUID.fromString(jwt.getSubject());
        String idempotencyKey = getIdempotencyKey(followerId, followeeId);
        SubscribeCommand command = new SubscribeCommand(followerId, followeeId);

        return idempotencyExecutor.execute(() -> {
            subscribeUseCase.handle(command);
            return SubscriptionSuccessResult.active(followeeId);
        }, idempotencyKey, SubscriptionSuccessResult.class);
    }

    private String getIdempotencyKey(UUID followerId, UUID followeeId) {
        return "subscribe:" + followerId + ":" + followeeId;
    }
}
