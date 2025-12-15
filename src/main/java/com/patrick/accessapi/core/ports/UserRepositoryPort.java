package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.User;

public interface UserRepositoryPort {

    public User create(User user);

    public User obtainByEmail(String email);
}
