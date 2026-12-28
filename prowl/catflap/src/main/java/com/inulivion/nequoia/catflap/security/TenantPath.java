package com.inulivion.nequoia.catflap.security;

import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.NullMarked;

import java.net.URI;

/**
 * URLのパスからテナントIDを取り出す
 */
@NullMarked
final class TenantPath {

    private TenantPath() {
    }

    /**
     * /{tenantId}/... の先頭を返す。パスが / だけなら空文字を返す
     */
    static String tenantId(HttpServletRequest request) {
        return request.getRequestURI().split("/", 3)[1];
    }

    /**
     * issuer（http://localhost:8080/{tenantId}）のパス部分を返す。パスがなければ空文字を返す
     */
    static String tenantId(String issuer) {
        return URI.create(issuer).getPath().replaceFirst("^/", "");
    }
}
