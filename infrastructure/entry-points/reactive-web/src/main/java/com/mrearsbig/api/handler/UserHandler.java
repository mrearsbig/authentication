package com.mrearsbig.api.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.dto.user.Response;
import com.mrearsbig.api.dto.user.UserRequest;
import com.mrearsbig.api.helper.ResponseUtil;
import com.mrearsbig.api.helper.UserMapper;
import com.mrearsbig.api.helper.ValidatorUtil;
import com.mrearsbig.usecase.user.UserUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserHandler {
    private final UserUseCase userUseCase;
    private final UserMapper mapper;
    private final ValidatorUtil validatorUtil;

    @Operation(
        operationId = "register",
        summary = "Register a new user",
        description = "Register a new user with your basic personal information",
        tags = { "Users" },
        requestBody = @RequestBody(
            required = true,
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = UserRequest.class)
            )
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Successfully registered user",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class) // Response<UserResponse>
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Validation error",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            ),
            @ApiResponse(
                responseCode = "409",
                description = "Email already registered",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Response.class)
                )
            )
        }
    )
    public Mono<ServerResponse> register(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(UserRequest.class)
                .flatMap(validatorUtil::validate)
                .map(mapper::toDomain)
                .flatMap(userUseCase::register)
                .map(mapper::toResponse)
                .flatMap(response -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ResponseUtil.responseCreated(response)));
    }

    public Mono<ServerResponse> existsByEmailAndDocument(ServerRequest serverRequest) {
        String email = serverRequest.queryParam("email").orElse("");
        String document = serverRequest.queryParam("document").orElse("");

        return userUseCase.existsByEmailAndDocument(email, document)
                .flatMap(exists -> ServerResponse.status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ResponseUtil.responseSuccess(exists)));
    }

    public Mono<ServerResponse> findByEmail(ServerRequest serverRequest) {
        String email = serverRequest.queryParam("email").orElse("");

        return userUseCase.findByEmail(email)
                .map(mapper::toResponse)
                .flatMap(response -> ServerResponse.status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ResponseUtil.responseSuccess(response)));
    }
}
