package com.patrick.accessapi.adapter.controllers;

import com.patrick.accessapi.adapter.converters.VisitorConverter;
import com.patrick.accessapi.adapter.dtos.VisitorDto;
import com.patrick.accessapi.core.domain.Visitor;
import com.patrick.accessapi.core.ports.VisitorServicePort;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@RequestMapping("/visitors")
@RestController
public class VisitorController {

    private final VisitorConverter visitorConverter;
    private final VisitorServicePort visitorServicePort;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public VisitorDto createVisitor(@RequestBody VisitorDto visitorDto) {
        Visitor visitor = visitorServicePort.createVisitor(visitorConverter.toDomain(visitorDto));
        return visitorConverter.toDto(visitor);
    }

    @GetMapping
    public List<VisitorDto> listAll() {
        return visitorServicePort.listAll().stream()
                .map(visitorConverter::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{rg}")
    public VisitorDto obtainByRg(@PathVariable String rg) {
        Visitor visitor = visitorServicePort.obtainByRG(rg);
        return visitorConverter.toDto(visitor);
    }

}
