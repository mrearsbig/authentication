package com.mrearsbig.r2dbc;

import java.util.UUID;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.mrearsbig.r2dbc.entity.UserEntity;

import reactor.core.publisher.Mono;

// TODO: This file is just an example, you should delete or modify it
public interface UserReactiveRepository extends ReactiveCrudRepository<UserEntity, UUID>, ReactiveQueryByExampleExecutor<UserEntity> {
        Mono<UserEntity> findByEmail(String email);
        Mono<Boolean> existsByEmailAndDocument(String email, String document);
}
