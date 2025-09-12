package com.mrearsbig.api.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.mrearsbig.api.handler.UserHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

import org.springdoc.core.annotations.RouterOperation;

@Configuration
public class UserRouterRest {
    @Bean
    @RouterOperation(
        path = "/api/v1/users",
        method = RequestMethod.POST,
        beanClass = UserHandler.class,
        beanMethod = "register",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public RouterFunction<ServerResponse> userRouterFunction(UserHandler handler) {
        return route(POST("/api/v1/users"), handler::register)
                .andRoute(GET("/api/v1/users"), handler::existsByEmailAndDocument)
                .andRoute(GET("/api/v1/users/email"), handler::findByEmail);
    }
}
