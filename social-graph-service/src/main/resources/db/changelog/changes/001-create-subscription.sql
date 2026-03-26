--liquibase formatted sql

--changeset codex:001-create-subscription
CREATE TABLE subscription
(
    follower_id UUID                     NOT NULL,
    followee_id UUID                     NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_subscription PRIMARY KEY (follower_id, followee_id),
    CONSTRAINT chk_subscription_distinct_users CHECK (follower_id <> followee_id)
);

CREATE INDEX idx_subscription_followee_id ON subscription (followee_id);

--rollback DROP TABLE subscription;
