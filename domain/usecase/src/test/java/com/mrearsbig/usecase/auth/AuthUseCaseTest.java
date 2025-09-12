package com.mrearsbig.usecase.auth;

import com.mrearsbig.model.auth.gateways.PasswordHasher;
import com.mrearsbig.model.auth.gateways.TokenProvider;
import com.mrearsbig.model.role.Role;
import com.mrearsbig.model.role.gateways.RoleRepository;
import com.mrearsbig.model.user.User;
import com.mrearsbig.model.user.gateways.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

class AuthUseCaseTest {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordHasher passwordHasher;
    private TokenProvider tokenProvider;
    private AuthUseCase authUseCase;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        roleRepository = mock(RoleRepository.class);
        passwordHasher = mock(PasswordHasher.class);
        tokenProvider = mock(TokenProvider.class);
        authUseCase = new AuthUseCase(userRepository, roleRepository, passwordHasher, tokenProvider);
    }

    @Test
    void login_successful() {
        String email = "test@example.com";
        String rawPassword = "password";
        String hashedPassword = "hashed";
        String token = "jwt-token";
        Integer roleId = 1;

        Role role = new Role();
        role.setId(roleId);

        User user = new User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setRole(role);

        when(userRepository.findByEmail(email)).thenReturn(Mono.just(user));
        when(passwordHasher.matches(rawPassword, hashedPassword)).thenReturn(true);
        when(roleRepository.findById(roleId)).thenReturn(Mono.just(role));
        when(tokenProvider.generateToken(any(User.class))).thenReturn(token);

        StepVerifier.create(authUseCase.login(email, rawPassword))
                .expectNext(token)
                .verifyComplete();

        verify(userRepository).findByEmail(email);
        verify(passwordHasher).matches(rawPassword, hashedPassword);
        verify(roleRepository).findById(roleId);
        verify(tokenProvider).generateToken(any(User.class));
    }

    @Test
    void login_userNotFound() {
        String email = "notfound@example.com";
        String rawPassword = "password";

        when(userRepository.findByEmail(email)).thenReturn(Mono.empty());

        StepVerifier.create(authUseCase.login(email, rawPassword))
            .expectErrorSatisfies(throwable ->
                assertThat(throwable)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("User not found"))
                .verify();

        verify(userRepository).findByEmail(email);
        verifyNoMoreInteractions(passwordHasher, roleRepository, tokenProvider);
    }

    @Test
    void login_invalidPassword() {
        String email = "test@example.com";
        String rawPassword = "wrongpassword";
        String hashedPassword = "hashed";
        Integer roleId = 1;

        Role role = new Role();
        role.setId(roleId);

        User user = new User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setRole(role);

        when(userRepository.findByEmail(email)).thenReturn(Mono.just(user));
        when(passwordHasher.matches(rawPassword, hashedPassword)).thenReturn(false);

        StepVerifier.create(authUseCase.login(email, rawPassword))
            .expectErrorSatisfies(throwable -> {
                assertThat(throwable)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Invalid password");
            })
            .verify();

        verify(userRepository).findByEmail(email);
        verify(passwordHasher).matches(rawPassword, hashedPassword);
        verifyNoMoreInteractions(roleRepository, tokenProvider);
    }
}