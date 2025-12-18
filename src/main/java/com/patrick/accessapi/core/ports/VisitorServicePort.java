package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Visitor;

public interface VisitorServicePort {
    Visitor createVisitor(Visitor visitor);

    Visitor obtainByRG(String rg);
}
