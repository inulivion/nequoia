package com.inulivion.nequoia.catflap.controller;


import com.inulivion.nequoia.catflap.request.AuthorizeRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/{tenantId}/oauth2")
@RequiredArgsConstructor
public class OAuthController {

    @Value("${app.login-url}")
    private String loginUrl;

    @GetMapping("/authorize")
    public ResponseEntity<Void> authorize(@PathVariable String tenantId, @ModelAttribute AuthorizeRequest request) {
        // TODO client_idなどの検証

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(loginUrl))
                .build();
    }
}
