package com.latam.domain.user;

public class UserNameExistsException extends Exception {

    public UserNameExistsException(String username) {
        super(String.format("User with username %s already exists", username));
    }
}
