package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}
