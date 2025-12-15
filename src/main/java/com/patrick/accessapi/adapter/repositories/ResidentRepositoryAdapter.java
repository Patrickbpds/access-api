package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.PeopleEntity;
import com.patrick.accessapi.adapter.entities.ResidentEntity;
import com.patrick.accessapi.adapter.entities.UserEntity;
import com.patrick.accessapi.core.domain.People;
import com.patrick.accessapi.core.domain.Resident;
import com.patrick.accessapi.core.domain.User;
import com.patrick.accessapi.core.ports.ResidentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResidentRepositoryAdapter implements ResidentRepositoryPort {

    private final ResidentRepository residentRepository;
    private final PeopleRepository peopleRepository;
    private final ModelMapper modelMapper;


    @Override
    public Resident create(Resident resident) {
        ResidentEntity entity = modelMapper.map(resident, ResidentEntity.class);
        ResidentEntity newResident = residentRepository.save(entity);

        return modelMapper.map(newResident, Resident.class);
    }

    @Override
    public Resident obtainByCpf(String cpf) {
        return null;
    }
}
