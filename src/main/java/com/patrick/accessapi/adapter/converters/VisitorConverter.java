package com.patrick.accessapi.adapter.converters;

import com.patrick.accessapi.adapter.dtos.VisitorDto;
import com.patrick.accessapi.core.domain.People;
import com.patrick.accessapi.core.domain.Visitor;
import org.springframework.stereotype.Component;

@Component
public class VisitorConverter {
    public Visitor toDomain(VisitorDto visitorDto) {
        return new Visitor(
                visitorDto.getId(),
                visitorDto.getRg(),
                new People(null, visitorDto.getName())
        );
    }

    public VisitorDto toDto(Visitor visitor) {
        return new VisitorDto(
                visitor.getId(),
                visitor.getPeople().getName(),
                visitor.getRg());
    }
}
