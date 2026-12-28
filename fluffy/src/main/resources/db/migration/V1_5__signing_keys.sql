CREATE TABLE tenant_signing_keys
(
    kid         VARCHAR(64) PRIMARY KEY,
    tenant_id   VARCHAR(63) NOT NULL UNIQUE REFERENCES tenants (id) ON DELETE CASCADE,
    private_jwk TEXT        NOT NULL,

    version     INT         NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE tenant_signing_keys IS '[TRANSACTION] テナント署名鍵';
