package com.mrearsbig.api.handler;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.dto.auth.AuthResponse;
import com.mrearsbig.api.dto.auth.LoginRequest;
import com.mrearsbig.api.dto.user.Response;
import com.mrearsbig.api.helper.AuthMapper;
import com.mrearsbig.api.helper.ValidatorUtil;
import com.mrearsbig.usecase.auth.AuthUseCase;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthHandler {
    private final AuthUseCase authUseCase;
    private final ValidatorUtil validatorUtil;
    private final AuthMapper authMapper;
    
    @Operation(
        operationId = "login",
        summary = "User login",
        description = "Authenticates a user and returns a JWT token if the credentials are valid.",
        tags = { "Auth" },
        requestBody = @RequestBody(
            required = true,
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = LoginRequest.class)
            )
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Login successful. Returns the JWT token and expiration time.",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = AuthResponse.class)
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Validation error or invalid credentials.",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            ),
            @ApiResponse(
                responseCode = "404",
                description = "User not found.",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Internal server error.",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            )
        }
    )
    public Mono<ServerResponse> login(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(LoginRequest.class)
                .flatMap(validatorUtil::validate)
                .flatMap(request -> authUseCase.login(request.email(), request.password()))
                .flatMap(token -> ServerResponse.status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(authMapper.toAuthResponse(token, System.currentTimeMillis() + 3600000)));
    }
}
