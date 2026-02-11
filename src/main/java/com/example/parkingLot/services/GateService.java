package com.example.parkingLot.services;

import com.example.parkingLot.models.Gate;
import com.example.parkingLot.repositories.GateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GateService {

    @Autowired
    private GateRepository gateRepository;

    public List<Gate> createNewGates(List<Gate> gates) {
        return (List<Gate>) gateRepository.saveAll(gates);
    }
}
