package com.example.parkingLot.converters;

import com.example.parkingLot.dtos.GateDto;
import com.example.parkingLot.models.Gate;
import com.example.parkingLot.models.ParkingLot;
import com.example.parkingLot.repositories.ParkingLotRepository;
import com.example.parkingLot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class GateDtosToGates2WayConverter {
    @Autowired
    private ParkingLotService parkingLotService;

    public List<Gate> toGates(List<GateDto> gateDtos, String parkingLotId) {
        ParkingLot parkingLot = parkingLotService.getByParkingLotId(parkingLotId);
        return toGates(gateDtos, parkingLot);
    }

    public List<Gate> toGates(List<GateDto> gateDtos, ParkingLot parkingLot) {
        List<Gate> gates = new ArrayList<>();
        gateDtos.stream().forEach( gateDto -> {
            Gate newGate = Gate.builder()
                    .gateNumber(gateDto.getGateNumber())
                    .gateType(gateDto.getGateType())
                    .createdBy(gateDto.getCreatedBy())
                    .parkingLot(parkingLot)
                    .build();
            gates.add(newGate);
        });
        return gates;
    }

    public List<GateDto> toGateDtos(List<Gate> gates) {
        List<GateDto> gateDtos = new ArrayList<>();
        gates.stream().forEach( gate -> {
            gateDtos.add(GateDto.builder()
                            .floorNumber(gate.getFloorNumber())
                            .gateNumber(gate.getGateNumber())
                            .gateType(gate.getGateType())
                            .createdBy(gate.getCreatedBy())
                            .build());
        });
        return gateDtos;
    }
}
