-- ローカルテスト用データ（何度実行しても重複しない）

INSERT INTO workspaces (id, name, version)
VALUES ('localws1', 'ローカルテスト', 0)
ON CONFLICT DO NOTHING;

INSERT INTO tenants (id, workspace_id, environment, version)
VALUES ('dev-test-1', 'localws1', 'DEV', 0),
       ('dev-test-2', 'localws1', 'DEV', 0)
ON CONFLICT DO NOTHING;

-- テナント分離の確認用に、同じメールアドレスを両方のテナントに登録する
INSERT INTO users (id, tenant_id, email, connection, version)
VALUES ('00000000-0000-4000-8000-000000000001', 'dev-test-1', '01@smith.com', 'USERNAME_PASSWORD_AUTHENTICATION', 0),
       ('00000000-0000-4000-8000-000000000002', 'dev-test-2', '01@smith.com', 'USERNAME_PASSWORD_AUTHENTICATION', 0)
ON CONFLICT DO NOTHING;

-- パスワードは dev-test-1 が smith、dev-test-2 が smith2
INSERT INTO user_credentials (user_id, password_hash, version)
VALUES ('00000000-0000-4000-8000-000000000001', '{bcrypt}$2a$10$EFkzNYmn/EZg3nrEgxUUIurgXlGw4IFYWK4mCFc6I3ULpOOzs3kfC', 0),
       ('00000000-0000-4000-8000-000000000002', '{bcrypt}$2a$10$RrKOyqM9cBsRZxNp6NRvAuGRVGuXBcIL/J21IYET4oc9SH7PdEFYO', 0)
ON CONFLICT DO NOTHING;
