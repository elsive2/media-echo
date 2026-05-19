package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "subscription",
        schema = "public",
        indexes = {
                @Index(name = "idx_subscription_followee_id", columnList = "followee_id")
        })
public class SubscriptionEntity {
    @EmbeddedId
    private SubscriptionEntityId id;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
}
