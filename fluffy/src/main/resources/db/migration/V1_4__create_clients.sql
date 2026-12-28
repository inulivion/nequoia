CREATE TABLE applications
(
    client_id       VARCHAR(32) PRIMARY KEY,
    tenant_id       VARCHAR(63) NOT NULL REFERENCES tenants (id),
    name            VARCHAR(100) NOT NULL,
    type            VARCHAR(20) NOT NULL CHECK (type IN ('WEB', 'NATIVE')),
    redirect_uris   TEXT[] NOT NULL,
    
    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE applications IS '[TRANSACTION] アプリケーション';

CREATE TABLE application_secrets
(
    client_id           VARCHAR(32) PRIMARY KEY REFERENCES applications (client_id),
    client_secret_hash  VARCHAR(255) NOT NULL,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE application_secrets IS '[TRANSACTION] クライアントシークレット';

CREATE TABLE apis (
    id         UUID         PRIMARY KEY,
    tenant_id  VARCHAR(63)  NOT NULL REFERENCES tenants (id),
    name       VARCHAR(100) NOT NULL,
    identifier VARCHAR(255) NOT NULL,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    UNIQUE (tenant_id, identifier)
);
COMMENT ON TABLE apis IS '[TRANSACTION] API';
