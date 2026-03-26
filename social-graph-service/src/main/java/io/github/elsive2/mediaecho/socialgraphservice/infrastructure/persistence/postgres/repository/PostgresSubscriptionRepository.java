package io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.repository;

import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity.SubscriptionEntity;
import io.github.elsive2.mediaecho.socialgraphservice.infrastructure.persistence.postgres.entity.SubscriptionEntityId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostgresSubscriptionRepository extends JpaRepository<SubscriptionEntity, SubscriptionEntityId> {

}
