package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.User;
import com.patrick.accessapi.core.ports.UserRepositoryPort;
import com.patrick.accessapi.core.ports.UserServicePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserService implements UserServicePort {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public User createUser(User user) {
        return userRepositoryPort.create(user);
    }
}
