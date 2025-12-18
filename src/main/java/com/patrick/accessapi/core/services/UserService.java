package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.User;
import com.patrick.accessapi.core.exceptions.BusinessException;
import com.patrick.accessapi.core.ports.UserRepositoryPort;
import com.patrick.accessapi.core.ports.UserServicePort;

public class UserService implements UserServicePort {

    private final UserRepositoryPort userRepositoryPort;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User createUser(User user) {
        User userExisting = userRepositoryPort.obtainByEmail(user.getEmail());
        if (userExisting != null) {
            throw new BusinessException("User with email: " + user.getEmail() + " already exists.");
        }
        return userRepositoryPort.create(user);
    }
}
