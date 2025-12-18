package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Resident;

import java.util.Collection;

public interface ResidentServicePort {
    Resident createResident(Resident resident);
    Collection<Resident> findAll();
}
