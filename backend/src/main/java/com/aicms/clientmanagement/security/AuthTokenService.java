package com.aicms.clientmanagement.security;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthTokenService {

    private final Map<String, Long> tokenStore = new ConcurrentHashMap<>();

    public String createToken(Long advisorId) {
        String token = UUID.randomUUID().toString();
        tokenStore.put(token, advisorId);
        return token;
    }

    public boolean isValid(String token) {
        return tokenStore.containsKey(token);
    }
}
