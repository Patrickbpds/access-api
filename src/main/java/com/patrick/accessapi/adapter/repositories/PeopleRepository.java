package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.PeopleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeopleRepository extends JpaRepository<PeopleEntity, Long> {

}
