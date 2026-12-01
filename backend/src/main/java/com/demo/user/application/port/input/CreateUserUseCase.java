package com.demo.user.application.port.input;

import com.demo.user.domain.model.User;

public interface CreateUserUseCase {
    User createUser(CreateUserCommand command);

    boolean existsByUsernameOrEmail(String username, String email);

    record CreateUserCommand(
            String username,
            String email,
            String password,
            String roleName
    ){}
}
