package com.mrearsbig.r2dbc;

import com.mrearsbig.model.role.Role;
import com.mrearsbig.model.role.gateways.RoleRepository;
import com.mrearsbig.r2dbc.entity.RoleEntity;
import com.mrearsbig.r2dbc.helper.ReactiveAdapterOperations;

import reactor.core.publisher.Mono;

import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;

@Repository
public class RoleReactiveRepositoryAdapter extends ReactiveAdapterOperations<
    Role,
    RoleEntity,
    Integer,
    RoleReactiveRepository
> implements RoleRepository {
    private final TransactionalOperator transactionalOperator;

    public RoleReactiveRepositoryAdapter(RoleReactiveRepository repository, ObjectMapper mapper, TransactionalOperator transactionalOperator) {
        super(repository, mapper, d -> mapper.map(d, Role.class));
        this.transactionalOperator = transactionalOperator;
    }

    public Mono<Role> findById(Integer id) {
        return super.findById(id).as(transactionalOperator::transactional);
    }
}
