package com.patrick.accessapi.infra;

import com.patrick.accessapi.core.ports.ResidentRepositoryPort;
import com.patrick.accessapi.core.ports.ResidentServicePort;
import com.patrick.accessapi.core.ports.UserRepositoryPort;
import com.patrick.accessapi.core.ports.UserServicePort;
import com.patrick.accessapi.core.services.ResidentService;
import com.patrick.accessapi.core.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    @Bean
    public UserServicePort userServiceImplements(UserRepositoryPort userRepositoryPort) {
        return new UserService(userRepositoryPort);
    }

    @Bean
    public ResidentServicePort residentServiceImplements(ResidentRepositoryPort residentRepositoryPort) {
        return new ResidentService(residentRepositoryPort);
    }
}
