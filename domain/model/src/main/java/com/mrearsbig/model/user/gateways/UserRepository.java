package com.mrearsbig.model.user.gateways;

import com.mrearsbig.model.user.User;

import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> register(User user);
    Mono<User> findByEmail(String email);
    Mono<Boolean> existsByEmailAndDocument(String email, String document);
}
