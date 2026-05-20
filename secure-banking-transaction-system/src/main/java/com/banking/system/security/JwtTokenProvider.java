package com.banking.system.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenProvider {

    private final String JWT_SECRET ="myVerySecretKeyForSecureBankingTransactionSystemApplicationJwtTokenGenerationSecurityKey2026Secure";
            
    private final long JWT_EXPIRATION =
            86400000;

    public String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + JWT_EXPIRATION
                        )
                )
                .signWith(
                        SignatureAlgorithm.HS256,
                        JWT_SECRET
                )
                .compact();
    }
}