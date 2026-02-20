package com.latam.user.command;

import com.latam.domain.user.Role;

public record UpdateUserCommand(String email,
                                String firstName,
                                String lastName,
                                Role role,
                                boolean active) {
}
