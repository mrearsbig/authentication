package com.mrearsbig.model.auth.gateways;

import java.util.UUID;

import com.mrearsbig.model.user.User;

public interface TokenProvider {
    String generateToken(User user);
    boolean validateToken(String token);
    UUID getUserIdFromToken(String token);
    String getUserEmailFromToken(String token);
    String getUserDocumentFromToken(String token);
    String getUserRoleFromToken(String token);
}
