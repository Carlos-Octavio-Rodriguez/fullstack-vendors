package com.demo.user.application.port.output;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepositoryPort {
    Optional<Role> findByName(String name);
    Optional<Role> findById(UUID id);

    record Role(
            UUID id,
            String name,
            String description
    ){}
}
