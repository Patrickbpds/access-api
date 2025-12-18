package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Visitor;

import java.util.Collection;
import java.util.Optional;

public interface VisitorRepositoryPort {

    public Visitor create(Visitor visitor);

    public Optional<Visitor> obtainByRG(String rg);

    Collection<Visitor> listAll();
}
