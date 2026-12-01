package com.demo.user.infrastructure.adapter.output.persistence;

import com.demo.user.application.port.output.RoleRepositoryPort;
import com.demo.user.infrastructure.adapter.output.persistence.repository.RoleJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class RolePersistenceAdapter implements RoleRepositoryPort {

    private final RoleJpaRepository roleJpaRepository;

    public RolePersistenceAdapter(RoleJpaRepository roleJpaRepository) {
        this.roleJpaRepository = roleJpaRepository;
    }

    @Override
    public Optional<Role> findByName(String name){
        return this.roleJpaRepository.findByName(name)
                .map(entity-> new Role(
                        entity.getId(),
                        entity.getName(),
                        entity.getDescription()
                ));
    }

    @Override
    public Optional<Role> findById(UUID id){
        return this.roleJpaRepository.findById(id)
                .map(entity -> new Role(
                        entity.getId(),
                        entity.getName(),
                        entity.getDescription()
                ));
    }
}
