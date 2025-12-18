package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.Visitor;
import com.patrick.accessapi.core.exceptions.BusinessException;
import com.patrick.accessapi.core.ports.VisitorRepositoryPort;
import com.patrick.accessapi.core.ports.VisitorServicePort;

import java.util.Collection;

public class VisitorService implements VisitorServicePort {

    private final VisitorRepositoryPort visitorRepositoryPort;

    public VisitorService(VisitorRepositoryPort visitorRepositoryPort) {
        this.visitorRepositoryPort = visitorRepositoryPort;
    }

    @Override
    public Visitor createVisitor(Visitor visitor) {

        visitorRepositoryPort.obtainByRG(visitor.getRg())
                .ifPresent(v -> {
                    throw new BusinessException("Visitor with RG: " + visitor.getRg() + " already exists.");
                });
        return visitorRepositoryPort.create(visitor);
    }

    @Override
    public Visitor obtainByRG(String rg) {
        return visitorRepositoryPort.obtainByRG(rg)
                .orElseThrow(()-> new BusinessException("Visitor not found"));
    }

    @Override
    public Collection<Visitor> listAll() {
        return visitorRepositoryPort.listAll();
    }
}
