package com.demo.user.infrastructure.bootstrap;

import com.demo.user.application.port.input.CreateUserUseCase;
import com.demo.user.application.port.output.UserRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminBootstrapInitializer implements ApplicationRunner {

    private static final Logger log =
            LoggerFactory.getLogger(AdminBootstrapInitializer.class);

    private static final String ADMIN_ROLE = "ROLE_ADMIN";

    private final CreateUserUseCase createUserUseCase;
    private final UserRepositoryPort userRepository;

    private final String username;
    private final String email;
    private final String password;

    public AdminBootstrapInitializer(
            CreateUserUseCase createUserUseCase,
            UserRepositoryPort userRepository,
            @Value("${app.bootstrap.admin.username}") String username,
            @Value("${app.bootstrap.admin.email}") String email,
            @Value("${app.bootstrap.admin.password}") String password
    ) {

        log.info("Bootstrap username: {}", username);
        log.info("Bootstrap email: {}", email);
        log.info("Bootstrap password configured: {}",
                password != null && !password.isBlank());
        this.userRepository = userRepository;
        this.createUserUseCase = createUserUseCase;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (password == null || password.isBlank()) {
            log.info("Admin bootstrap skipped: Password is blank");
            return;
        }

        var existingUsername = userRepository.findByUsername(username);
        var existingEmail = userRepository.findByEmail(email);

        if (
                existingUsername.isPresent() &&
                existingEmail.isPresent() &&
                existingEmail.get().id().equals(existingUsername.get().id())
        ) {
            log.info("Admin bootstrap skipped: Username or email already exists");
            return;
        }

        if(existingEmail.isPresent() || existingUsername.isPresent()) {
            log.info("Admin bootstrap skipped: Username or email already exists");
            return;
        }

        createUserUseCase.createUser(
                new CreateUserUseCase.CreateUserCommand(
                        username,
                        email,
                        password,
                        "ROLE_ADMIN"
                )
        );

        log.info("Initial admin: User created");
    }
}
