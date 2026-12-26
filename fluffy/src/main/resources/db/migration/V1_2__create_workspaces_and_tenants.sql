CREATE TABLE workspaces
(
    id          CHAR(8)         PRIMARY KEY,
    name        VARCHAR(255)    NOT NULL,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE workspaces IS '[TRANSACTION] ワークスペース';

CREATE TABLE workspace_members
(
    workspace_id CHAR(8)        NOT NULL REFERENCES workspaces (id),
    member_id    UUID           NOT NULL REFERENCES members (id),
    role         VARCHAR(20)    NOT NULL CHECK (role IN ('OWNER', 'MEMBER')),

    version      INT             NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at   TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    PRIMARY KEY (workspace_id, member_id)
);
COMMENT ON TABLE workspace_members IS '[TRANSACTION] ワークスペースメンバー';

CREATE TABLE tenants
(
    id              CHAR(8)         PRIMARY KEY,
    workspace_id    CHAR(8)         NOT NULL REFERENCES workspaces (id),
    environment     VARCHAR(4)      NOT NULL CHECK(environment IN ('DEV', 'STG', 'PROD')),
    name            VARCHAR(255)    NOT NULL,

    version     INT             NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
COMMENT ON TABLE tenants IS '[TRANSACTION] テナント';
