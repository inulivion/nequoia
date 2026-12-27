-- テナントIDを、URLに使う読みやすい値にする
ALTER TABLE tenants ALTER COLUMN id TYPE VARCHAR(63);
ALTER TABLE tenants DROP COLUMN name;
ALTER TABLE tenants
    ADD CONSTRAINT tenants_id_check CHECK (id ~ '^[a-z0-9]([a-z0-9-]*[a-z0-9])?$');

CREATE TABLE users
(
    id          UUID    PRIMARY KEY,
    tenant_id   VARCHAR(63) NOT NULL REFERENCES tenants (id),
    email       VARCHAR(255) NOT NULL,
    connection  VARCHAR(50) NOT NULL CHECK (connection IN ('USERNAME_PASSWORD_AUTHENTICATION', 'GOOGLE_OAUTH2')),

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    UNIQUE (tenant_id, email, connection)
);
COMMENT ON TABLE users IS '[TRANSACTION] ユーザー';

CREATE TABLE user_credentials
(
    user_id         UUID PRIMARY KEY REFERENCES users (id),
    password_hash   VARCHAR(255) NOT NULL,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE user_credentials IS '[TRANSACTION] ユーザー認証情報';
