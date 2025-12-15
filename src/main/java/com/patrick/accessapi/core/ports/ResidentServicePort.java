package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Resident;

public interface ResidentServicePort {
    Resident createResident(Resident resident);
}
