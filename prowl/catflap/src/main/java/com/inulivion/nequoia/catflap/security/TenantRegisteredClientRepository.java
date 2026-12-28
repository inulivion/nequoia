package com.inulivion.nequoia.catflap.security;

import com.inulivion.nequoia.knead.entity.Application;
import com.inulivion.nequoia.knead.entity.ApplicationSecret;
import com.inulivion.nequoia.knead.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.context.AuthorizationServerContextHolder;
import org.springframework.stereotype.Component;

/**
 * アクセス中のテナントに属するアプリケーションを、SASのクライアントとして返す
 */
@Component
@NullMarked
@RequiredArgsConstructor
public class TenantRegisteredClientRepository implements RegisteredClientRepository {

    private final ApplicationService applicationService;

    @Override
    public void save(RegisteredClient registeredClient) {
        throw new UnsupportedOperationException("アプリケーションの登録・更新はSAS経由では行わない");
    }

    @Override
    public @Nullable RegisteredClient findById(String id) {
        // idにはclient_idと同じ値を入れている
        return findByClientId(id);
    }

    @Override
    public @Nullable RegisteredClient findByClientId(String clientId) {
        // 別のテナントのクライアントを使えないように、テナントIDでも絞り込む
        var issuer = AuthorizationServerContextHolder.getContext().getIssuer();
        return applicationService.findApplication(TenantPath.tenantId(issuer), clientId)
                .map(this::toRegisteredClient)
                .orElse(null);
    }

    private RegisteredClient toRegisteredClient(Application application) {
        var clientId = application.getClientId();
        var builder = RegisteredClient.withId(clientId)
                .clientId(clientId)
                .clientName(application.getName())
                .redirectUris((uris) -> uris.addAll(application.getRedirectUris()))
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                .scope(OidcScopes.OPENID);

        switch (application.getType()) {
            // クライアントIDとシークレットをBasic認証で送信する
            case WEB -> builder
                    .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                    .clientSecret(applicationService.findSecret(clientId)
                            .map(ApplicationSecret::getClientSecretHash)
                            .orElse(null));
            // シークレットを安全に持てないので、PKCEだけで確認する
            case NATIVE -> builder.clientAuthenticationMethod(ClientAuthenticationMethod.NONE);
        }
        return builder.build();
    }
}
