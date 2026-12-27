package com.inulivion.nequoia.catflap.response;

public record TokenResponse(

        String accessToken,

        String tokenType,

        int expiresIn,

        String refreshToken,

        String scope) {

    public static TokenResponse from(String accessToken, String tokenType, int expiresIn, String refreshToken, String scope) {
        return new TokenResponse(accessToken, tokenType, expiresIn, refreshToken, scope);
    }
}
