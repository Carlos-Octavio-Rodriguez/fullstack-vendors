package com.demo.user.application.service;

import com.demo.user.application.port.input.CreateUserUseCase;
import com.demo.user.application.port.output.PasswordEncoderPort;
import com.demo.user.application.port.output.RoleRepositoryPort;
import com.demo.user.application.port.output.UserRepositoryPort;
import com.demo.user.domain.model.User;

import java.util.UUID;

public class CreateUserService implements CreateUserUseCase {
    private final UserRepositoryPort userRepository;
    private final RoleRepositoryPort roleRepository;
    private final PasswordEncoderPort passwordEncoder;

    public CreateUserService(
            UserRepositoryPort userRepository,
            RoleRepositoryPort roleRepository,
            PasswordEncoderPort passwordEncoder
    )    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    @Override
    public User createUser(CreateUserCommand command) {
        if(userRepository.existsByUsername(command.username())){
            throw new IllegalArgumentException("Username already exists");
        }

        if(userRepository.existsByEmail(command.email())){
            throw new IllegalArgumentException("Email already exists");
        }

        var role = roleRepository.findByName(command.roleName())
                .orElseThrow(()-> new IllegalArgumentException("Role does not exist"));

        var encryptedPassword = passwordEncoder.encode(command.password());

        var user = new User(
                UUID.randomUUID(),
                command.username(),
                command.email(),
                encryptedPassword,
                role.id(),
                true
        );

        return userRepository.save(user);
    }

    public boolean existsByUsernameOrEmail(String username, String email) {
        return userRepository.existsByEmail(email) ||
                userRepository.existsByUsername(username);
    }
}
