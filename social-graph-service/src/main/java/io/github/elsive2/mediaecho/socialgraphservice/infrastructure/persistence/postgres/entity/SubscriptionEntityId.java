package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class SubscriptionEntityId implements Serializable {
    private static final long serialVersionUID = -1016009638131058896L;
    private UUID followerId;

    private UUID followeeId;


}