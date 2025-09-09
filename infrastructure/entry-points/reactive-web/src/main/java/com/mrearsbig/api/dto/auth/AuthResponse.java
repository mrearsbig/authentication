package com.mrearsbig.api.dto.auth;

public record AuthResponse(String token, long expiresInMillis) {

}
