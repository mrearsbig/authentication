package com.mrearsbig.usecase.auth;

import com.mrearsbig.model.auth.gateways.PasswordHasher;
import com.mrearsbig.model.auth.gateways.TokenProvider;
import com.mrearsbig.model.role.gateways.RoleRepository;
import com.mrearsbig.model.user.gateways.UserRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AuthUseCase {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordHasher passwordHasher;
    private final TokenProvider tokenProvider;

    public Mono<String> login(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found")))
                .flatMap(user -> passwordHasher.matches(rawPassword, user.getPassword())
                        ? roleRepository.findById(user.getRole().getId())
                                .map(role -> {
                                    user.setRole(role);
                                    return user;
                                })
                                .flatMap(userWithRole -> Mono.just(tokenProvider.generateToken(userWithRole)))
                        : Mono.error(new IllegalArgumentException("Invalid password")));
    }
}
