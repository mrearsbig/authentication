package com.mrearsbig.usecase.user;

import com.mrearsbig.model.config.UserException;
import com.mrearsbig.model.config.ValidationException;
import com.mrearsbig.model.user.User;
import com.mrearsbig.model.user.gateways.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
public class UserUseCase {
    private final UserRepository userRepository;

    public Mono<User> register(User user) {
        log.info("Start registering user: {}", user);
        return userRepository.existsByEmailAndDocument(user.getEmail(), user.getDocument())
                .filter(exist -> !exist)
                .switchIfEmpty(Mono.error(new ValidationException("AUT_409", "The email is already registered")))
                .then(userRepository.register(user)
                        .doOnSuccess(userSaved -> log.info("User registered successfully: {}", userSaved))
                        .doOnError(error -> log.error("Error registering user: {}", error.getMessage())));
    }

    public Mono<Boolean> existsByEmailAndDocument(String email, String document) {
        log.info("Checking if user exists with email={} and document={}", email, document);
        return userRepository.existsByEmailAndDocument(email, document)
                .defaultIfEmpty(false);
    }
}
