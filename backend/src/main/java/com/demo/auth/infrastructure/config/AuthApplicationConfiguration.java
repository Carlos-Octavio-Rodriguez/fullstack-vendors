package com.demo.auth.infrastructure.config;

import com.demo.auth.application.port.output.AuthenticationPort;
import com.demo.auth.application.port.output.TokenProviderPort;
import com.demo.auth.application.service.LoginService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthApplicationConfiguration {

    @Bean
    public LoginService loginService(
            AuthenticationPort authenticationPort,
            TokenProviderPort tokenProviderPort
    ) {
        return new LoginService(authenticationPort, tokenProviderPort);
    }
}
