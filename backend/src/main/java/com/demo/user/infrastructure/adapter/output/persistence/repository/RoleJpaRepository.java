package com.demo.user.infrastructure.adapter.output.persistence.repository;

import com.demo.user.infrastructure.adapter.output.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleJpaRepository
        extends JpaRepository<RoleEntity, UUID> {

    Optional<RoleEntity> findByName(String name);
    Optional<RoleEntity> findById(UUID id);
}
