package com.mrearsbig.usecase.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.mrearsbig.model.auth.gateways.PasswordHasher;
import com.mrearsbig.model.config.ValidationException;
import com.mrearsbig.model.user.User;
import com.mrearsbig.model.user.gateways.UserRepository;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class UserUseCaseTest {
    private UserRepository userRepository;
    private PasswordHasher passwordHasher;
    private UserUseCase userUseCase;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        passwordHasher = mock(PasswordHasher.class);
        userUseCase = new UserUseCase(userRepository, passwordHasher);
    }

    @Test
    void register_shouldRegisterUser_whenEmailNotExists() {
        User user = User.builder()
                .email("test@example.com")
                .document("123")
                .password("plainpass")
                .build();

        when(userRepository.existsByEmailAndDocument(user.getEmail(), user.getDocument()))
                .thenReturn(Mono.just(false));
        when(passwordHasher.hash("plainpass")).thenReturn("hashedpass");
        User savedUser = user.toBuilder().password("hashedpass").build();
        when(userRepository.register(any(User.class))).thenReturn(Mono.just(savedUser));

        StepVerifier.create(userUseCase.register(user))
                .expectNextMatches(u -> u.getPassword().equals("hashedpass"))
                .verifyComplete();

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).register(captor.capture());
        assertEquals("hashedpass", captor.getValue().getPassword());
    }

    @Test
    void register_shouldReturnError_whenEmailExists() {
        User user = User.builder()
                .email("test@example.com")
                .document("123")
                .password("plainpass")
                .build();

        when(userRepository.existsByEmailAndDocument(user.getEmail(), user.getDocument()))
                .thenReturn(Mono.just(true));

        StepVerifier.create(userUseCase.register(user))
                .expectErrorSatisfies(e -> {
                    assertTrue(e instanceof ValidationException);
                    assertEquals("AUT_409", ((ValidationException) e).getCode());
                })
                .verify();
    }

    @Test
    void existsByEmailAndDocument_shouldReturnTrue_whenUserExists() {
        when(userRepository.existsByEmailAndDocument("a@b.com", "doc"))
                .thenReturn(Mono.just(true));

        StepVerifier.create(userUseCase.existsByEmailAndDocument("a@b.com", "doc"))
                .expectNext(true)
                .verifyComplete();
    }

    @Test
    void existsByEmailAndDocument_shouldReturnFalse_whenUserDoesNotExist() {
        when(userRepository.existsByEmailAndDocument("a@b.com", "doc"))
                .thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.existsByEmailAndDocument("a@b.com", "doc"))
                .expectNext(false)
                .verifyComplete();
    }

    @Test
    void findByEmail_shouldReturnUser_whenFound() {
        User user = User.builder().email("a@b.com").build();
        when(userRepository.findByEmail("a@b.com")).thenReturn(Mono.just(user));

        StepVerifier.create(userUseCase.findByEmail("a@b.com"))
                .expectNext(user)
                .verifyComplete();
    }

    @Test
    void findByEmail_shouldReturnError_whenRepositoryFails() {
        when(userRepository.findByEmail("a@b.com")).thenReturn(Mono.error(new RuntimeException("fail")));

        StepVerifier.create(userUseCase.findByEmail("a@b.com"))
                .expectErrorMessage("fail")
                .verify();
    }
}
