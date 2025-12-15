package com.patrick.accessapi.infra;

import com.patrick.accessapi.core.ports.UserServicePort;
import com.patrick.accessapi.core.services.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public UserServicePort userServiceImplements() {
        return new UserService();
    }
}
