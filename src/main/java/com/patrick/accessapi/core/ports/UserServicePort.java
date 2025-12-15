package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.User;

public interface UserServicePort {

    User createUser(User user);
}
