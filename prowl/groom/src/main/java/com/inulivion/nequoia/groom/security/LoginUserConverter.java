package com.inulivion.nequoia.groom.security;

import com.inulivion.nequoia.knead.dto.UserDto;
import com.inulivion.nequoia.knead.service.UserService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * 検証済みのアクセストークンから、ログイン中のユーザーを取得する
 * コントローラーでは {@code @CurrentUser UserDto currentUser} で受け取れる
 */
@Component
@NullMarked
@RequiredArgsConstructor
public class LoginUserConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final UserService userService;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        // subにはcatflapがユーザーIDを入れている
        // トークンの発行後に削除されたユーザーは401にする
        var user = userService.findById(UUID.fromString(Objects.requireNonNull(jwt.getSubject())))
                .map(UserDto::from)
                .orElseThrow(() -> new InvalidBearerTokenException("ユーザーが見つかりません。"));
        return new JwtAuthenticationToken(jwt, user, List.of());
    }
}
