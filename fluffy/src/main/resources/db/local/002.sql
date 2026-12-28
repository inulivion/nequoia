INSERT INTO applications(client_id, tenant_id, name, type, redirect_uris, version)
VALUES ('oidc-client-1', 'dev-test-1', 'Test Client 1', 'WEB', ARRAY['http://localhost:3000/auth/callback'], 1),
       ('oidc-client-2', 'dev-test-2', 'Test Client 2', 'WEB', ARRAY['http://localhost:3000/auth/callback'], 1)
ON CONFLICT DO NOTHING;

INSERT INTO application_secrets(client_id, client_secret_hash, version)
VALUES ('oidc-client-1', '{bcrypt}$2y$10$0gZJoq6AFGnlQWjfNSwxUubmSuSsdY92hXGT1avBAd0DscJd4VDSa', 1),
       ('oidc-client-2', '{bcrypt}$2y$10$0gZJoq6AFGnlQWjfNSwxUubmSuSsdY92hXGT1avBAd0DscJd4VDSa', 1)
ON CONFLICT DO NOTHING;

INSERT INTO apis(id, tenant_id, name, identifier, version)
VALUES (gen_random_uuid(), 'dev-test-1', 'Test API 1', 'https://api.example.com', 1),
       (gen_random_uuid(), 'dev-test-2', 'Test API 2', 'https://api.example.com', 1)
ON CONFLICT DO NOTHING;
