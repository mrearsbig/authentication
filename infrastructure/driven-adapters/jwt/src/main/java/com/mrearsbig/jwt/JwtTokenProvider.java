package com.mrearsbig.jwt;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;

import com.mrearsbig.model.auth.gateways.TokenProvider;
import com.mrearsbig.model.user.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider implements TokenProvider {
    // JwtTokenProvider funciona en memoria, no es necesario utilizar Mono o Flux.
    private final SecretKey secretKey;
    private final long expirationMillis;

    public JwtTokenProvider(@Value("${security.jwt.secret-base64}") String secretKey,
            @Value("${security.jwt.expiration-ms}") long expirationMillis) {
        if (secretKey == null || secretKey.isBlank()) {
            throw new IllegalStateException("JWT secret not configured (security.jwt.secret-base64)");
        }

        byte[] keyBytes = Decoders.BASE64.decode(secretKey);

        if (keyBytes.length < 64) {
            throw new IllegalArgumentException("JWT secret must be at least 64 bytes for HS512");
        }

        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.expirationMillis = expirationMillis;
    }

    @Override
    public String generateToken(User user) {
        Instant now = Instant.now();
        Date issuedAt = Date.from(now);
        Date expiryDate = Date.from(now.plusMillis(expirationMillis));

        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("document", user.getDocument())
                .claim("role", user.getRole().getName())
                .issuedAt(issuedAt)
                .expiration(expiryDate)
                .signWith(secretKey)
                .compact();
    }

    @Override
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    //Método centralizado para obtener todos los Claims
    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    @Override
    public UUID getUserIdFromToken(String token) {
        return UUID.fromString(getClaims(token).getSubject());
    }

    @Override
    public String getUserEmailFromToken(String token) {
        return getClaims(token).get("email", String.class);
    }

    @Override
    public String getUserDocumentFromToken(String token) {
        return getClaims(token).get("document", String.class);
    }

    @Override
    public String getUserRoleFromToken(String token) {
        return getClaims(token).get("role", String.class);
    }
}
