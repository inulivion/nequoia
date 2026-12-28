package com.inulivion.nequoia.catflap.controller;


import com.inulivion.nequoia.catflap.request.LoginRequest;
import com.inulivion.nequoia.catflap.response.LoginResponse;
import com.inulivion.nequoia.catflap.security.TenantSecurityContextRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.savedrequest.RequestCache;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/{tenantId}/oauth2")
public class OAuthController {

    private final AuthenticationManager authenticationManager;

    private final RequestCache requestCache = new HttpSessionRequestCache();

    private final TenantSecurityContextRepository securityContextRepository;

    public OAuthController(
            AuthenticationConfiguration configuration,
            TenantSecurityContextRepository securityContextRepository) throws Exception {
        this.securityContextRepository = securityContextRepository;
        this.authenticationManager = configuration.getAuthenticationManager();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @PathVariable String tenantId,
            @Valid @RequestBody LoginRequest loginRequest,
            HttpServletRequest request,
            HttpServletResponse response) {
        // Spring Securityが保存したリクエストを取得
        var savedRequest = requestCache.getRequest(request, response);
        if (savedRequest == null) {
            return ResponseEntity.badRequest().build();
        }

        // メール・パスワード照合
        var token = UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequest.email(), loginRequest.password());
        token.setDetails(tenantId);
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(token);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        // セッション固定攻撃対策
        request.changeSessionId();

        // ログイン状態をテナントごとに保存する
        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        securityContextRepository.saveContext(context, request, response);

        // 元のauthorize URLを返す
        // ブラウザが戻ると、Spring Authorization Serverが認可コードを返す
        var redirectUrl = savedRequest.getRedirectUrl();
        return ResponseEntity.ok(new LoginResponse(redirectUrl));
    }
}
