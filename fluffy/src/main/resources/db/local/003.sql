-- Nequoia自身（管理画面）のログインに使うテナント
-- ローカル環境とdev環境で共用する。本番は環境がPRODの別テナントを使う

INSERT INTO workspaces (id, name, version)
VALUES ('nequoia1', 'Nequoia', 0)
ON CONFLICT DO NOTHING;

INSERT INTO tenants (id, workspace_id, environment, version)
VALUES ('nequoia-dev', 'nequoia1', 'DEV', 0)
ON CONFLICT DO NOTHING;

-- 管理画面にログインするユーザー（パスワードは smith）
INSERT INTO users (id, tenant_id, email, connection, version)
VALUES ('00000000-0000-4000-8000-000000000101', 'nequoia-dev', '01@smith.com', 'USERNAME_PASSWORD_AUTHENTICATION', 0)
ON CONFLICT DO NOTHING;

INSERT INTO user_credentials (user_id, password_hash, version)
VALUES ('00000000-0000-4000-8000-000000000101', '{bcrypt}$2a$10$EFkzNYmn/EZg3nrEgxUUIurgXlGw4IFYWK4mCFc6I3ULpOOzs3kfC', 0)
ON CONFLICT DO NOTHING;

-- 管理画面（whisker）
INSERT INTO applications (client_id, tenant_id, name, type, redirect_uris, version)
VALUES ('nequoia-dev-web', 'nequoia-dev', 'Nequoia管理画面', 'WEB', ARRAY['http://localhost:3000/auth/callback'], 0)
ON CONFLICT DO NOTHING;

-- クライアントシークレットは secret
INSERT INTO application_secrets (client_id, client_secret_hash, version)
VALUES ('nequoia-dev-web', '{bcrypt}$2y$10$0gZJoq6AFGnlQWjfNSwxUubmSuSsdY92hXGT1avBAd0DscJd4VDSa', 0)
ON CONFLICT DO NOTHING;
