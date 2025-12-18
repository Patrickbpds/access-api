package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.VisitorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitorRepository extends JpaRepository<VisitorEntity, Long> {
    VisitorEntity findByRg(String rg);
}
