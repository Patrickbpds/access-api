package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.UserEntity;
import com.patrick.accessapi.core.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByEmail(String email);
}
