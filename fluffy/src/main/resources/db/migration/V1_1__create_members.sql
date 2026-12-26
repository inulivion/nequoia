CREATE TABLE members
(
    id      UUID            PRIMARY KEY,
    email   VARCHAR(255)    NOT NULL UNIQUE,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE members IS '[TRANSACTION] メンバー';
