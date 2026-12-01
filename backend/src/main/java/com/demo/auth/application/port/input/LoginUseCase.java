package com.demo.auth.application.port.input;


public interface LoginUseCase {
    LoginResult login(LoginCommand command);

    record LoginCommand(
            String username,
            String password
    ){}

    record LoginResult(
            String username,
            String accessToken,
            String tokenType
    ){}
}
