package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.handler.http;

import io.github.elsive2.mediaecho.socialgraphservice.application.command.SubscribeCommand;
import io.github.elsive2.mediaecho.socialgraphservice.application.usecases.SubscribeUseCase;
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
@RequestMapping(value = "/api/subscription", version = "1.0")
public class SubscriptionController {
    private final SubscribeUseCase subscribeUseCase;

    @PostMapping("/{followeeId}")
    public void subscribe(
            @PathVariable UUID followeeId,
            @AuthenticationPrincipal Jwt jwt
    ) {

        UUID followerId = UUID.fromString(jwt.getSubject());

        SubscribeCommand command = new SubscribeCommand(followeeId, followerId);

        subscribeUseCase.handle(command);
    }
}
