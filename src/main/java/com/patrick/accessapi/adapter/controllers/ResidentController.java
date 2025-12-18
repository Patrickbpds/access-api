package com.patrick.accessapi.adapter.controllers;

import com.patrick.accessapi.adapter.converters.ResidentConverter;
import com.patrick.accessapi.adapter.dtos.ResidentDto;
import com.patrick.accessapi.core.domain.Resident;
import com.patrick.accessapi.core.ports.ResidentServicePort;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.stream.Collectors;

@AllArgsConstructor
@RequestMapping("/residents")
@RestController
public class ResidentController {

    private final ResidentServicePort residentServicePort;
    private final ResidentConverter residentConverter;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResidentDto create(@RequestBody ResidentDto residentDto) {
        Resident newResident = residentServicePort.createResident(
                residentConverter.toDomain(residentDto));
        return residentConverter.toDto(newResident);
    }

    @GetMapping
    public Collection<ResidentDto> findAll(){
        return residentServicePort.findAll().stream()
                .map(residentConverter::toDto)
                .collect(Collectors.toList());
    }


}
