package com.patrick.accessapi.core.ports;

import com.patrick.accessapi.core.domain.Resident;

public interface ResidentRepositoryPort {

    public Resident create(Resident resident);

    public Resident obtainByCpf(String cpf);
}
