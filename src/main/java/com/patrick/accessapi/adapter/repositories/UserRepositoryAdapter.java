package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.PeopleEntity;
import com.patrick.accessapi.adapter.entities.UserEntity;
import com.patrick.accessapi.core.domain.People;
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
    private final PeopleRepository peopleRepository;

    @Override
    public User create(User user) {
        UserEntity userEntity = modelMapper.map(user, UserEntity.class);
        userEntity.setPeopleEntity(savePeopleEntity(user.getPeople()));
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

    private PeopleEntity savePeopleEntity(People people) {
        PeopleEntity peopleEntity = modelMapper.map(people, PeopleEntity.class);
        return peopleRepository.save(peopleEntity);
    }
}
