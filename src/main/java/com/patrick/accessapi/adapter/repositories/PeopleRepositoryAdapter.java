package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.PeopleEntity;
import com.patrick.accessapi.core.domain.People;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PeopleRepositoryAdapter {

    private final PeopleRepository peopleRepository;
    private final ModelMapper modelMapper;

    public PeopleEntity savePeopleEntity(People people) {
        PeopleEntity peopleEntity = modelMapper.map(people, PeopleEntity.class);
        return peopleRepository.save(peopleEntity);
    }

}
