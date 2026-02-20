package com.latam.domain.user;

import java.util.UUID;

public class UserNotFoundException extends Exception {

    public UserNotFoundException(UUID id) {
        super(String.format("User with id %s was not found", id));
    }
}
