CREATE table notification_outbox
(
    id         uuid PRIMARY KEY NOT NULL,
    created_at TIMESTAMP DEFAULT now() NOT NULL,
    topic VARCHAR NOT NULL,
    key VARCHAR NOT NULL,
    value TEXT NOT NULL,
    sent BOOLEAN DEFAULT FALSE NOT NULL,
    attempt INTEGER DEFAULT 1 NOT NULL
)