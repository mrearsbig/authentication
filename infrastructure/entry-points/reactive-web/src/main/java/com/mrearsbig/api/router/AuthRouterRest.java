package com.mrearsbig.api.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.handler.AuthHandler;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

import org.springdoc.core.annotations.RouterOperation;

@Configuration
public class AuthRouterRest {
    @Bean
    @RouterOperation(
        path = "/api/v1/login",
        method = RequestMethod.POST,
        beanClass = AuthHandler.class,
        beanMethod = "login",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public RouterFunction<ServerResponse> authRouterFunction(AuthHandler handler) {
        return route(POST("/api/v1/login"), handler::login);
    }
}
