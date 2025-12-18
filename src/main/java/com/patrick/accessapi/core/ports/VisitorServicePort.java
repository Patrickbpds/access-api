package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Visitor;

import java.util.Collection;

public interface VisitorServicePort {
    Visitor createVisitor(Visitor visitor);

    Visitor obtainByRG(String rg);

    Collection<Visitor> listAll();
}
