package com.inulivion.nequoia.catflap.request;

import org.springframework.web.bind.annotation.BindParam;

public record AuthorizeRequest(

        String scope,

        @BindParam("response_type")
        String responseType,

        @BindParam("client_id")
        String clientId,

        @BindParam("redirect_uri")
        String redirectUri,

        String state,

        String nonce,

        @BindParam("code_challenge")
        String codeChallenge,

        @BindParam("code_challenge_method")
        String codeChallengeMethod
) {
}
