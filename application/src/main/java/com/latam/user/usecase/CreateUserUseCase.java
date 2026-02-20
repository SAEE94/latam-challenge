package com.latam.user.usecase;


import com.latam.domain.user.User;
import com.latam.domain.user.UserNameExistsException;
import com.latam.domain.user.UserRepository;
import com.latam.user.command.CreateUserCommand;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;

    public User create(CreateUserCommand command) throws UserNameExistsException {

        if (userRepository.findByUsername(command.username()).isPresent()) {
            throw new UserNameExistsException(command.username());
        }

        User user = new User(
                null,
                command.username(),
                command.email(),
                command.firstName(),
                command.lastName(),
                command.role(),
                true
        );

        return userRepository.save(user);
    }
}