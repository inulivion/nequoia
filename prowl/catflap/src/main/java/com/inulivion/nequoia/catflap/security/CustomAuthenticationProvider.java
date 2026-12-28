package com.inulivion.nequoia.catflap.security;

import com.inulivion.nequoia.knead.service.UserService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.FactorGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * テナントに属するユーザーのメールアドレスとパスワードを照合する
 */
@Component
@NullMarked
@RequiredArgsConstructor
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        // テナントIDはログインAPIがdetailsに設定する
        var tenantId = (String) authentication.getDetails();
        var password = (String) authentication.getCredentials();

        // ユーザーの有無を推測されないように、どちらの失敗も同じ例外にする
        var credential = userService.findCredential(tenantId, authentication.getName())
                .filter(c -> passwordEncoder.matches(password, c.getPasswordHash()))
                .orElseThrow(() -> new BadCredentialsException("メールアドレスまたはパスワードが違います。"));

        // パスワードで認証した日時を持たせる（id_tokenのauth_timeになる）
        var authority = FactorGrantedAuthority.fromAuthority(FactorGrantedAuthority.PASSWORD_AUTHORITY);
        // ユーザーIDがトークンのsubになる
        return UsernamePasswordAuthenticationToken.authenticated(
                credential.getUserId().toString(), null, List.of(authority));
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
