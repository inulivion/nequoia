package com.inulivion.nequoia.catflap.controller;


import com.inulivion.nequoia.catflap.request.AuthorizeRequest;
import com.inulivion.nequoia.catflap.request.LoginRequest;
import com.inulivion.nequoia.catflap.response.LoginResponse;
import com.inulivion.nequoia.catflap.response.TokenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/{tenantId}/oauth2")
@RequiredArgsConstructor
public class OAuthController {

    @Value("${app.hiss-url}")
    private String hissUrl;

    @GetMapping("/authorize")
    public ResponseEntity<Void> authorize(@PathVariable String tenantId, @ModelAttribute AuthorizeRequest request) {
        // TODO client_idなどの検証

        var location = UriComponentsBuilder.fromUriString(hissUrl)
                .path("/{tenantId}/login")
                .buildAndExpand(tenantId)
                .toUri();

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(location)
                .build();
    }

    @PostMapping("/login")
    public LoginResponse login(@PathVariable String tenantId, @RequestBody LoginRequest request) {
        // TODO ログイン処理

        var code = "dummy-code";
        var redirectUri = "http://localhost:3000/auth/callback";

        return LoginResponse.from(code, redirectUri);
    }

    @GetMapping("/token")
    public TokenResponse token(@PathVariable String tenantId) {
        // TODO トークン発行処理

        return TokenResponse.from("accessToken", "tokenType", 3600, "refreshToken", "scope");
    }
}
