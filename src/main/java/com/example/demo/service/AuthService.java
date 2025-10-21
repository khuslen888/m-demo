package com.example.demo.service;

import com.example.demo.config.DemoConfig;
import com.example.demo.entity.TokenResponse;
import com.example.demo.entity.base.MResponse;
import com.example.demo.model.TokenRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthService {
    private final DemoConfig config;

    public AuthService(DemoConfig config) {
        this.config = config;
    }

    public MResponse<TokenResponse> getToken(TokenRequest request) {
        // TODO task 1.3 decrupt password with RSA private key
        String password = request.getPassword();

        // TODO task 1.4 call library to get token
        TokenResponse response = new TokenResponse();

        return null; // TODO task 1.4 return TokenResponse
    }

}
