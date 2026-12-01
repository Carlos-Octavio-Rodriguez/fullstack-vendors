package com.demo.user.infrastructure.adapter.output.persistence;

import com.demo.user.application.port.output.UserRepositoryPort;
import com.demo.user.domain.model.User;
import com.demo.user.infrastructure.adapter.output.persistence.mapper.UserPersistenceMapper;
import com.demo.user.infrastructure.adapter.output.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserPersistenceMapper mapper;

    public UserPersistenceAdapter(
        UserJpaRepository userJpaRepository,
        UserPersistenceMapper mapper
    ){
        this.userJpaRepository = userJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user) {
        var entity = mapper.toEntity(user);
        var savedUser = userJpaRepository.save(entity);
        return mapper.toDomain(savedUser);
    }

    @Override
    public Optional<User> findByUsername(String username){
        return userJpaRepository.findByUsername(username)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username){
        return userJpaRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email){
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public Optional<User> findById(UUID id){
        return userJpaRepository.findById(id)
                .map(mapper::toDomain);
    }
}