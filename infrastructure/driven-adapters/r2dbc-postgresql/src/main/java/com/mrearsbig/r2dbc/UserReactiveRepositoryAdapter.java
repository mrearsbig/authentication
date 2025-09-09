package com.mrearsbig.r2dbc;

import com.mrearsbig.model.role.Role;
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
public class UserReactiveRepositoryAdapter
        extends ReactiveAdapterOperations<User, UserEntity, UUID, UserReactiveRepository> implements UserRepository {
    private final TransactionalOperator transactionalOperator;

    public UserReactiveRepositoryAdapter(UserReactiveRepository repository, ObjectMapper mapper,
            TransactionalOperator transactionalOperator) {
        super(repository, mapper, d -> mapper.map(d, User.class));
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    protected User toEntity(UserEntity data) {
        if (data == null)
            return null;

        // Usa ObjectMapper para lo común
        User user = mapper.map(data, User.class);

        // Corrige el campo role manualmente
        user.setRole(Role.builder().id(data.getRole()).build());
        return user;
    }

    @Override
    protected UserEntity toData(User domain) {
        if (domain == null)
            return null;

        return UserEntity.builder()
                .id(domain.getId())
                .firstName(domain.getFirstName())
                .lastName(domain.getLastName())
                .document(domain.getDocument())
                .birthdate(domain.getBirthdate())
                .address(domain.getAddress())
                .phoneNumber(domain.getPhoneNumber())
                .email(domain.getEmail())
                .password(domain.getPassword())
                .baseSalary(domain.getBaseSalary())
                .role(domain.getRole() != null ? domain.getRole().getId() : null)
                .build();
    }

    @Override
    public Mono<User> register(User user) {
        return this.save(user).as(transactionalOperator::transactional);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(this::toEntity)
                .as(transactionalOperator::transactional);
    }

    @Override
    public Mono<Boolean> existsByEmailAndDocument(String email, String document) {
        return repository.existsByEmailAndDocument(email, document).as(transactionalOperator::transactional);
    }
}
