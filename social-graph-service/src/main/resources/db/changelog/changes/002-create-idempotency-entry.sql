--liquibase formatted sql

--changeset codex:002-create-idempotency-entry
CREATE TABLE idempotency_entry
(
    idempotency_key VARCHAR(255) PRIMARY KEY,
    response_body   TEXT,
    expires_at      TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_idempotency_entry_expires_at ON idempotency_entry (expires_at);

--rollback DROP TABLE idempotency_entry;
