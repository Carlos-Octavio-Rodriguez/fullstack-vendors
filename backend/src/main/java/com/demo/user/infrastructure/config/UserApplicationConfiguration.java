package com.demo.user.infrastructure.config;

import com.demo.user.application.port.output.PasswordEncoderPort;
import com.demo.user.application.port.output.RoleRepositoryPort;
import com.demo.user.application.port.output.UserRepositoryPort;
import com.demo.user.application.service.CreateUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserApplicationConfiguration {

    @Bean
    public CreateUserService createUserService(
            UserRepositoryPort userRepositoryPort,
            RoleRepositoryPort roleRepositoryPort,
            PasswordEncoderPort passwordEncoder
    ) {
        return new CreateUserService(
                userRepositoryPort,
                roleRepositoryPort,
                passwordEncoder
        );
    }
}
