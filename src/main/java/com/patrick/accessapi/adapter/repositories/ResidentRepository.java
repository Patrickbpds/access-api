package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.ResidentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResidentRepository extends JpaRepository<ResidentEntity, Long> {
    ResidentEntity findByCpf(String cpf);
}
