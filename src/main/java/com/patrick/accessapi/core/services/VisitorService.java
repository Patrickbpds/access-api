package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.Visitor;
import com.patrick.accessapi.core.ports.VisitorRepositoryPort;
import com.patrick.accessapi.core.ports.VisitorServicePort;

public class VisitorService implements VisitorServicePort {

    private final VisitorRepositoryPort visitorRepositoryPort;

    public VisitorService(VisitorRepositoryPort visitorRepositoryPort) {
        this.visitorRepositoryPort = visitorRepositoryPort;
    }

    @Override
    public Visitor createVisitor(Visitor visitor) {

        Visitor existingVisitor = visitorRepositoryPort.obtainByRG(visitor.getRg());

        if (existingVisitor != null) {
            throw new IllegalArgumentException("Visitor with RG " + visitor.getRg() + " already exists.");
        }
        return visitorRepositoryPort.create(visitor);
    }
}
