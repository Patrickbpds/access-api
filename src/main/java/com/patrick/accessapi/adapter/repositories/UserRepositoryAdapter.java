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
    private final PeopleRepositoryAdapter peopleRepositoryAdapter;

    @Override
    public User create(User user) {
        UserEntity userEntity = modelMapper.map(user, UserEntity.class);
        userEntity.setPeopleEntity(peopleRepositoryAdapter.savePeopleEntity(user.getPeople()));
        UserEntity savedEntity = userRepository.save(userEntity);
        return modelMapper.map(savedEntity, User.class);
    }

    @Override
    public User obtainByEmail(String email) {
        UserEntity userByEmail = userRepository.findByEmail(email);
        if (userByEmail == null) {
            return null;
        }
        return modelMapper.map(userByEmail, User.class);
    }
}
