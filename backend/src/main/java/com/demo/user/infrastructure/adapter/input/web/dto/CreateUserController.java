package com.demo.user.infrastructure.adapter.input.web.dto;

import com.demo.user.application.port.input.CreateUserUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class CreateUserController {
    private final CreateUserUseCase createUserUseCase;

    public CreateUserController(CreateUserUseCase createUserUseCase) {
        this.createUserUseCase = createUserUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateUserResponse createUser(
            @Valid @RequestBody CreateUserRequest request
    ) {
        var command = new CreateUserUseCase.CreateUserCommand(
                request.username(),
                request.email(),
                request.password(),
                "ROLE_USER"
        );

        var user = createUserUseCase.createUser(command);

        return new CreateUserResponse(
                user.id(),
                user.username(),
                user.email(),
                user.roleId(),
                user.enabled()
        );
    }
}