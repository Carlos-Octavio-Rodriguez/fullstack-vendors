package com.demo.user.domain.model;

import java.util.UUID;

public record User(
        UUID id,
        String username,
        String email,
        String password,
        UUID roleId,
        boolean enabled
) {
    public User{
        if(id == null) throw new IllegalArgumentException("User id is required");
        if(username == null || username.isBlank()) throw new IllegalArgumentException("Username is required");
        if(email == null || email.isBlank()) throw new IllegalArgumentException("Email is required");
        if(password == null || password.isBlank()) throw new IllegalArgumentException("Password is required");
        if(roleId == null) throw new IllegalArgumentException("Role is required");
    }
}
