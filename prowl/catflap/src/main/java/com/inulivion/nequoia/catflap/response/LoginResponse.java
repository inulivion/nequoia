package com.inulivion.nequoia.catflap.response;

public record LoginResponse(String code, String redirectUri) {

    public static LoginResponse from(String code, String redirectUri) {
        return new LoginResponse(code, redirectUri);
    }
}
