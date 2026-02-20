package com.latam.user.command;


import com.latam.domain.user.Role;

public record CreateUserCommand(
        String username,
        String email,
        String firstName,
        String lastName,
        Role role
) {}
