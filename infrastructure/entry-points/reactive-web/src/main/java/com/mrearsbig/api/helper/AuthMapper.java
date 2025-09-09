package com.mrearsbig.api.helper;

import org.mapstruct.Mapper;

import com.mrearsbig.api.dto.auth.AuthResponse;

@Mapper(componentModel = "spring")
public interface AuthMapper {
    default AuthResponse toAuthResponse(String token, long expiresInMillis) {
        return new AuthResponse(token, expiresInMillis);
    }
}
