package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.ResidentEntity;
import com.patrick.accessapi.core.domain.Resident;
import com.patrick.accessapi.core.ports.ResidentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
@RequiredArgsConstructor
public class ResidentRepositoryAdapter implements ResidentRepositoryPort {

    private final ResidentRepository residentRepository;
    private final PeopleRepositoryAdapter peopleRepositoryAdapter;
    private final ModelMapper modelMapper;


    @Override
    public Resident create(Resident resident) {
        ResidentEntity entity = modelMapper.map(resident, ResidentEntity.class);
        entity.setPeopleEntity(peopleRepositoryAdapter.savePeopleEntity(resident.getPeople()));
        ResidentEntity newResident = residentRepository.save(entity);

        return modelMapper.map(newResident, Resident.class);
    }

    @Override
    public Resident obtainByCpf(String cpf) {
        ResidentEntity residentByCpf = residentRepository.findByCpf(cpf);
        if (residentByCpf == null) {
            return null;
        }
        return modelMapper.map(residentByCpf, Resident.class);
    }

    @Override
    public Collection<Resident> findAll() {
        return residentRepository.findAll().stream()
                .map(residentEntity -> modelMapper.map(residentEntity, Resident.class))
                .toList();
    }
}
