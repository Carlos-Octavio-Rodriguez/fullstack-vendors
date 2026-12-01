package com.demo.auth.infrastructure.adapter.input.web.dto;

public record LoginResponse(
        String username,
        String accessToken,
        String tokenType
) {
}
