package com.patrick.accessapi.adapter.repositories;

import com.patrick.accessapi.adapter.entities.VisitorEntity;
import com.patrick.accessapi.core.domain.Visitor;
import com.patrick.accessapi.core.ports.VisitorRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Optional;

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
    public Optional<Visitor> obtainByRG(String rg) {
        return visitorRepository.findByRg(rg)
                .map(visitorEntity -> modelMapper.map(visitorEntity, Visitor.class));
    }

    @Override
    public Collection<Visitor> listAll() {
        return visitorRepository.findAll().stream()
                .map(visitorEntity -> modelMapper.map(visitorEntity, Visitor.class))
                .toList();
    }
}
