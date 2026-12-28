package com.inulivion.nequoia.catflap.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.context.DeferredSecurityContext;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.web.context.HttpRequestResponseHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

/**
 * ログイン状態を、セッションの中でテナントごとに分けて保存する
 */
@Component
@NullMarked
public class TenantSecurityContextRepository implements SecurityContextRepository {

    /**
     * セッションのキーにテナントIDを付けたリポジトリを返す
     */
    private static SecurityContextRepository repositoryFor(HttpServletRequest request) {
        var repository = new HttpSessionSecurityContextRepository();
        repository.setSpringSecurityContextKey(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY
                        + ":" + TenantPath.tenantId(request));
        return repository;
    }

    @Override
    @SuppressWarnings("deprecation")
    public SecurityContext loadContext(HttpRequestResponseHolder holder) {
        return repositoryFor(holder.getRequest()).loadContext(holder);
    }

    @Override
    public DeferredSecurityContext loadDeferredContext(HttpServletRequest request) {
        return repositoryFor(request).loadDeferredContext(request);
    }

    @Override
    public void saveContext(SecurityContext context, HttpServletRequest request, HttpServletResponse response) {
        repositoryFor(request).saveContext(context, request, response);
    }

    @Override
    public boolean containsContext(HttpServletRequest request) {
        return repositoryFor(request).containsContext(request);
    }
}
