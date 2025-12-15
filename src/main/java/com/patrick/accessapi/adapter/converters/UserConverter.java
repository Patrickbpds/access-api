package com.patrick.accessapi.adapter.converters;

import com.patrick.accessapi.adapter.dtos.UserDto;
import com.patrick.accessapi.core.domain.People;
import com.patrick.accessapi.core.domain.User;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {
    public User toDomain(UserDto userDto) {
        return new User(
                userDto.getId(),
                userDto.getEmail(),
                userDto.getPassword(),
                userDto.getAdmin(),
                new People(null, userDto.getName())
        );
    }

    public UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getPeople().getName(),
                user.getEmail(),
                user.getPassword(),
                user.getAdmin());
    }
}
