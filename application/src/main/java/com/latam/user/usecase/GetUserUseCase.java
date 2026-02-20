package com.latam.user.usecase;

import com.latam.domain.user.User;
import com.latam.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetUserUseCase {

    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }
}
