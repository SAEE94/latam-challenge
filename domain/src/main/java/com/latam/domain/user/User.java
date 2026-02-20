package com.latam.domain.user;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;


@Getter
public class User {

    private UUID id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean active;

    public User(UUID id,
                String username,
                String email,
                String firstName,
                String lastName,
                Role role,
                boolean active) {

        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.active = active;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void update(String email,
                       String firstName,
                       String lastName,
                       Role role,
                       boolean active) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.active = active;
        this.updatedAt = LocalDateTime.now();
    }
}