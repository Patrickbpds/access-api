package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.UserEntity;
import com.patrick.accessapi.core.domain.User;
import com.patrick.accessapi.core.ports.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public User create(User user) {
        UserEntity savedEntity = userRepository.save(modelMapper.map(user, UserEntity.class));
        return modelMapper.map(savedEntity, User.class);
    }
}
