package com.latam.user.usecase;

import com.latam.domain.user.User;
import com.latam.domain.user.UserNotFoundException;
import com.latam.domain.user.UserRepository;
import com.latam.user.command.UpdateUserCommand;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class UpdateUserUseCase {

    private final UserRepository userRepository;

    public User update(UUID id, UpdateUserCommand command) throws UserNotFoundException {

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));

        user.update(
                command.email(),
                command.firstName(),
                command.lastName(),
                command.role(),
                command.active()
        );

        return userRepository.save(user);
    }
}