package com.mrearsbig.r2dbc;

import com.mrearsbig.model.user.User;
import com.mrearsbig.model.user.gateways.UserRepository;
import com.mrearsbig.r2dbc.entity.UserEntity;
import com.mrearsbig.r2dbc.helper.ReactiveAdapterOperations;

import reactor.core.publisher.Mono;

import java.util.UUID;

import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;

@Repository
public class UserReactiveRepositoryAdapter extends ReactiveAdapterOperations<
    User,
    UserEntity,
    UUID,
    UserReactiveRepository
> implements UserRepository {
    private final TransactionalOperator transactionalOperator;

    public UserReactiveRepositoryAdapter(UserReactiveRepository repository, ObjectMapper mapper, TransactionalOperator transactionalOperator) {
        super(repository, mapper, d -> mapper.map(d, User.class));
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<User> register(User user) {
        return this.save(user).as(transactionalOperator::transactional);
    }

    @Override
    public Mono<Boolean> existsByEmailAndDocument(String email, String document) {
        return repository.existsByEmailAndDocument(email, document);
    }

}
