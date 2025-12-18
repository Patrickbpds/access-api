package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Visitor;

public interface VisitorRepositoryPort {

    public Visitor create(Visitor visitor);

    public Visitor obtainByRG(String rg);
}
