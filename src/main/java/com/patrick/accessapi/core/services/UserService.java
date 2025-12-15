package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.User;
import com.patrick.accessapi.core.ports.UserServicePort;

public class UserService implements UserServicePort {


    @Override
    public User createUser(User user) {
        return user;
    }
}
