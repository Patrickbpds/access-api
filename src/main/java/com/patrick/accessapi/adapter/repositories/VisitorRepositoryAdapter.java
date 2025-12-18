package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.VisitorEntity;
import com.patrick.accessapi.core.domain.Visitor;
import com.patrick.accessapi.core.ports.VisitorRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VisitorRepositoryAdapter implements VisitorRepositoryPort {

    private final VisitorRepository visitorRepository;
    private final PeopleRepositoryAdapter peopleRepositoryAdapter;
    private final ModelMapper modelMapper;

    @Override
    public Visitor create(Visitor visitor) {
        VisitorEntity entity = modelMapper.map(visitor, VisitorEntity.class);
        entity.setPeopleEntity(peopleRepositoryAdapter.savePeopleEntity(visitor.getPeople()));
        VisitorEntity newVisitor = visitorRepository.save(entity);

        return modelMapper.map(newVisitor, Visitor.class);
    }

    @Override
    public Visitor obtainByRG(String rg) {
        VisitorEntity visitorByRG = visitorRepository.findByRg(rg);
        if (visitorByRG == null) {
            return null;
        }
        return modelMapper.map(visitorByRG, Visitor.class);
    }
}
