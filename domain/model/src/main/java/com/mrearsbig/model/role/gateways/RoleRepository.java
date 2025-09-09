package com.mrearsbig.model.role.gateways;

import com.mrearsbig.model.role.Role;

import reactor.core.publisher.Mono;

public interface RoleRepository {
    Mono<Role> findById(Integer id);
}
