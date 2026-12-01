package com.demo.auth.application.service;

import com.demo.auth.application.port.input.LoginUseCase;
import com.demo.auth.application.port.output.AuthenticationPort;
import com.demo.auth.application.port.output.TokenProviderPort;

public class LoginService implements LoginUseCase {
    private final AuthenticationPort authenticationPort;
    private final TokenProviderPort tokenProviderPort;

    public LoginService(
            AuthenticationPort authenticationPort,
            TokenProviderPort tokenProviderPort
    ) {
        this.tokenProviderPort = tokenProviderPort;
        this.authenticationPort = authenticationPort;
    }

    @Override
    public LoginResult login(LoginCommand command) {
        if (
                command == null
                        || command.username().isBlank()
                        || command.password() == null
                        || command.password().isBlank()
        ) {
            throw new IllegalArgumentException("Username and password are required");
        }

        var authenticatedUser = authenticationPort.authenticate(
                command.username(),
                command.password()
        );

        var accessToken = tokenProviderPort.generateAccessToken(
                authenticatedUser.userId(),
                authenticatedUser.username(),
                authenticatedUser.roles()
        );

        return new LoginResult(
                authenticatedUser.username(),
                accessToken,
                "Bearer"
        );
    }
}
