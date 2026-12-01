package com.demo.user.infrastructure.adapter.input.web.dto;

import java.util.UUID;

public record CreateUserResponse(
        UUID id,
        String username,
        String email,
        UUID roleId,
        boolean enabled
) {
}
