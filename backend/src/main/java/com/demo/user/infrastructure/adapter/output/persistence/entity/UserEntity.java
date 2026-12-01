package com.demo.user.infrastructure.adapter.output.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "role_id", nullable = false)
    private UUID roleId;

    @Column(nullable = false)
    private boolean enabled;

    protected UserEntity() { }

    public UserEntity(
            UUID id,
            String username,
            String email,
            String password,
            UUID roleId,
            boolean enabled
    ){
        this.email = email;
        this.id = id;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
        this.enabled = enabled;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public UUID getRoleId() {
        return roleId;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
