package com.inulivion.nequoia.catflap.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;

import java.util.Set;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * SASのエンドポイント（authorize、tokenなど）に適用する設定
     */
    @Bean
    @Order(1)
    SecurityFilterChain authorizationServer(
            HttpSecurity http,
            TenantSecurityContextRepository securityContextRepository,
            @Value("${app.hiss-url}") String hissUrl) throws Exception {
        // ブラウザからのアクセスのみ
        var htmlRequest = new MediaTypeRequestMatcher(MediaType.TEXT_HTML);
        htmlRequest.setIgnoredMediaTypes(Set.of(MediaType.ALL));

        http
                .oauth2AuthorizationServer((server) -> {
                    // この設定の対象をSASのエンドポイントだけに絞る
                    http.securityMatcher(server.getEndpointsMatcher());
                    server.oidc(Customizer.withDefaults());
                })
                // ログイン状態をテナントごとに読み込む
                .securityContext((context) -> context.securityContextRepository(securityContextRepository))
                .authorizeHttpRequests((authorize) -> authorize
                        .anyRequest().authenticated()
                )
                // userinfoなどで、送られてきたアクセストークン（JWT）を検証する
                .oauth2ResourceServer((resource) -> resource.jwt(Customizer.withDefaults()))
                // 未ログインのブラウザをhissのログイン画面へリダイレクトする
                .exceptionHandling((exceptions) -> exceptions
                        .defaultAuthenticationEntryPointFor(
                                new TenantLoginEntryPoint(hissUrl), htmlRequest)
                );
        return http.build();
    }

    /**
     * SAS以外のパス（ログインAPIなど）に適用する設定
     */
    @Bean
    @Order(2)
    SecurityFilterChain springSecurity(
            HttpSecurity http, TenantSecurityContextRepository securityContextRepository) throws Exception {
        http
                // ログイン状態をテナントごとに読み込む
                .securityContext((context) -> context.securityContextRepository(securityContextRepository))
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers(HttpMethod.POST, "/{tenantId}/oauth2/login").permitAll()
                        .anyRequest().authenticated()
                )
                // ログインAPIはJSONのみ受け付けるので、CSRF保護の対象から外す
                .csrf((csrf) -> csrf.ignoringRequestMatchers("/{tenantId}/oauth2/login"));
        return http.build();
    }

    /**
     * 未ログインのユーザーを、テナントごとのログイン画面へ送る
     */
    @NullMarked // null安全性を保証するために、@NullMarkedを付与
    private static class TenantLoginEntryPoint extends LoginUrlAuthenticationEntryPoint {

        TenantLoginEntryPoint(String hissUrl) {
            super(hissUrl);
        }

        @Override
        protected String determineUrlToUseForThisRequest(
                HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) {
            // {hissUrl}/{tenantId}/login を組み立てる
            return getLoginFormUrl() + "/" + TenantPath.tenantId(request) + "/login";
        }
    }
}
