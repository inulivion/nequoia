package com.inulivion.nequoia.catflap.security;

import com.inulivion.nequoia.knead.entity.TenantSigningKey;
import com.inulivion.nequoia.knead.service.TenantService;
import com.inulivion.nequoia.knead.service.TenantSigningKeyService;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.KeySourceException;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSelector;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.oauth2.server.authorization.context.AuthorizationServerContextHolder;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.List;
import java.util.UUID;

/**
 * アクセス中のテナントの署名鍵を返す
 * トークンの署名、トークンの検証、公開鍵の配布（/oauth2/jwks）のときにSASから呼ばれる
 */
@Component
@NullMarked
@RequiredArgsConstructor
public class TenantJwkSource implements JWKSource<SecurityContext> {

    private final TenantService tenantService;

    private final TenantSigningKeyService tenantSigningKeyService;

    @Override
    public List<JWK> get(JWKSelector jwkSelector, @Nullable SecurityContext securityContext)
            throws KeySourceException {
        // issuer（http://localhost:8080/{tenantId}）からテナントIDを取り出す
        var issuer = AuthorizationServerContextHolder.getContext().getIssuer();
        var tenantId = TenantPath.tenantId(issuer);

        // 登録済みの鍵を探し、なければ初回アクセスとして作る
        var signingKey = tenantSigningKeyService.findByTenantId(tenantId).orElse(null);
        if (signingKey == null) {
            // 存在しないテナントの鍵は作らない
            if (!tenantService.exists(tenantId)) {
                return List.of();
            }
            signingKey = createSigningKey(tenantId);
        }

        try {
            // DBに保存したJSONを鍵に戻す
            var jwk = JWK.parse(signingKey.getPrivateJwk());
            // SASが求める条件（アルゴリズムやkidなど）に合う鍵だけを返す
            return jwkSelector.select(new JWKSet(jwk));
        } catch (ParseException e) {
            throw new KeySourceException("署名鍵を読み込めません。tenantId=" + tenantId);
        }
    }

    /**
     * RSAの鍵を生成し、テナントの署名鍵として登録する
     */
    private TenantSigningKey createSigningKey(String tenantId) throws KeySourceException {
        try {
            var key = new RSAKeyGenerator(2048)
                    .keyUse(KeyUse.SIGNATURE) // 用途を署名に限定する
                    .keyID(UUID.randomUUID().toString()) // JWTのヘッダーに入り、検証に使う鍵の目印になる
                    .generate();
            return tenantSigningKeyService.create(tenantId, key.getKeyID(), key.toJSONString());
        } catch (DataIntegrityViolationException e) {
            // 同時アクセスで先に登録されていたら、その鍵を使う
            return tenantSigningKeyService.findByTenantId(tenantId).orElseThrow(() -> e);
        } catch (JOSEException e) {
            throw new KeySourceException("署名鍵を生成できません。tenantId=" + tenantId, e);
        }
    }
}
