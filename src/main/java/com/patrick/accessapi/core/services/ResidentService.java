package com.patrick.accessapi.core.services;

import com.patrick.accessapi.core.domain.Resident;
import com.patrick.accessapi.core.exceptions.BusinessException;
import com.patrick.accessapi.core.ports.ResidentRepositoryPort;
import com.patrick.accessapi.core.ports.ResidentServicePort;

import java.util.Collection;

public class ResidentService implements ResidentServicePort {

    private final ResidentRepositoryPort residentRepositoryPort;

    public ResidentService(ResidentRepositoryPort residentRepositoryPort) {
        this.residentRepositoryPort = residentRepositoryPort;
    }

    @Override
    public Resident createResident(Resident resident) {
        Resident existingResident = residentRepositoryPort.obtainByCpf(resident.getCpf());
        if (existingResident != null) {
            throw new BusinessException("Resident with CPF: " + resident.getCpf() + " already exists.");
        }
        return residentRepositoryPort.create(resident);
    }

    @Override
    public Collection<Resident> findAll() {
            return residentRepositoryPort.findAll();
    }
}
