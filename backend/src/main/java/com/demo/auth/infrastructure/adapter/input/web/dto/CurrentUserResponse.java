package com.demo.auth.infrastructure.adapter.input.web.dto;

import java.util.List;
import java.util.UUID;

public record CurrentUserResponse(
        UUID userId,
        String username,
        List<String> roles
) {
}
