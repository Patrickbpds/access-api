package com.patrick.accessapi.adapter.controllers;

import com.patrick.accessapi.adapter.converters.UserConverter;
import com.patrick.accessapi.adapter.dtos.UserDto;
import com.patrick.accessapi.core.ports.UserServicePort;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RequestMapping("/users")
@RestController
public class UserController {

    private final UserServicePort userServicePort;
    private final UserConverter userConverter;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto create(@RequestBody UserDto userDto) {
        return userConverter.toDto(
                userServicePort.createUser(
                        userConverter.toDomain(userDto)));
    }
}
