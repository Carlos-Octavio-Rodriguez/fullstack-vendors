package com.demo.auth.infrastructure.adapter.input.web;

import com.demo.auth.application.port.input.LoginUseCase;
import com.demo.auth.infrastructure.adapter.input.web.dto.CurrentUserResponse;
import com.demo.auth.infrastructure.adapter.input.web.dto.LoginRequest;
import com.demo.auth.infrastructure.adapter.input.web.dto.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid
            @RequestBody
            LoginRequest loginRequest
    ) {

        var result = loginUseCase.login(
                new LoginUseCase.LoginCommand(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );

        var response = new LoginResponse(
                result.username(),
                result.accessToken(),
                result.tokenType()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<CurrentUserResponse> me(
            @AuthenticationPrincipal Jwt jwt
    ){
        var response = new CurrentUserResponse(
                UUID.fromString(jwt.getSubject()),
                jwt.getClaimAsString("username"),
                jwt.getClaimAsStringList("roles")
        );

        return ResponseEntity.ok(response);
    }

}