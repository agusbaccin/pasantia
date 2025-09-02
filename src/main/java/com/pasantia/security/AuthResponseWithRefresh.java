package com.pasantia.security;


public class AuthResponseWithRefresh {
    private String jwt;
    private String refreshToken;


    public AuthResponseWithRefresh(String jwt, String refreshToken) {
        this.jwt = jwt;
        this.refreshToken = refreshToken;
    }


    public String getJwt() {
        return jwt;
    }


    public String getRefreshToken() {
        return refreshToken;
    }
}