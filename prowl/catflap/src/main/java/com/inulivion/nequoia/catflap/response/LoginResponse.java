package com.inulivion.nequoia.catflap.response;

public record LoginResponse(String redirectUri) {

    public static LoginResponse from(String redirectUri) {
        return new LoginResponse(redirectUri);
    }
}
