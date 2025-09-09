package com.mrearsbig.api.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.handler.AuthHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class AuthRouterRest {
    @Bean
    public RouterFunction<ServerResponse> authRouterFunction(AuthHandler handler) {
        return route(POST("/api/v1/login"), handler::login);
    }
}
