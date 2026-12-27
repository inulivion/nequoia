package com.inulivion.nequoia.catflap.controller;


import com.inulivion.nequoia.catflap.request.LoginRequest;
import com.inulivion.nequoia.catflap.response.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/{tenantId}/oauth2")
@RequiredArgsConstructor
public class OAuthController {

    @Value("${app.hiss-url}")
    private String hissUrl;

    @PostMapping("/login")
    public LoginResponse login(@PathVariable String tenantId, @RequestBody LoginRequest request) {
        // TODO ログイン処理

        var code = "dummy-code";
        var redirectUri = "http://localhost:3000/auth/callback";

        return LoginResponse.from(code, redirectUri);
    }
}
