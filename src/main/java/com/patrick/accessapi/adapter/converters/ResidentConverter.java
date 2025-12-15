package com.patrick.accessapi.adapter.converters;

import com.patrick.accessapi.adapter.dtos.ResidentDto;
import com.patrick.accessapi.core.domain.People;
import com.patrick.accessapi.core.domain.Resident;
import org.springframework.stereotype.Component;

@Component
public class ResidentConverter {
    public Resident toDomain(ResidentDto residentDto) {
        return new Resident(
                residentDto.getId(),
                residentDto.getCpf(),
                residentDto.getAddress(),
                residentDto.getPhone()
                , new People(null, residentDto.getName())
        );
    }

    public ResidentDto toDto(Resident resident) {
        return new ResidentDto(
                resident.getId(),
                resident.getPeople().getName(),
                resident.getCpf(),
                resident.getAddress(),
                resident.getPhone());
    }
}
