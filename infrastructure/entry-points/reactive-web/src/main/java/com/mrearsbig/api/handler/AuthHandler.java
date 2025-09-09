package com.mrearsbig.api.handler;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.dto.auth.LoginRequest;
import com.mrearsbig.api.helper.AuthMapper;
import com.mrearsbig.api.helper.ValidatorUtil;
import com.mrearsbig.usecase.auth.AuthUseCase;

import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthHandler {
    private final AuthUseCase authUseCase;
    private final ValidatorUtil validatorUtil;
    private final AuthMapper authMapper;

    public Mono<ServerResponse> login(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(LoginRequest.class)
                .flatMap(validatorUtil::validate)
                .flatMap(request -> authUseCase.login(request.email(), request.password()))
                .flatMap(token -> ServerResponse.status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(authMapper.toAuthResponse(token, System.currentTimeMillis() + 3600000)));
    }
}
