package com.latam.user.usecase;


import com.latam.domain.user.UserNotFoundException;
import com.latam.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class DeleteUserUseCase {

    private final UserRepository userRepository;

    public void delete(UUID id) throws UserNotFoundException {

        if (userRepository.findById(id).isEmpty()) {
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(id);
    }
}