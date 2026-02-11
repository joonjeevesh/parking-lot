package com.example.parkingLot.controllers;

import com.example.parkingLot.converters.GateDtosToGates2WayConverter;
import com.example.parkingLot.dtos.GateDto;
import com.example.parkingLot.services.GateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/parking-lot/{parkingLotId}/gate")
public class GateController {

    @Autowired
    private GateService gateService;

    @Autowired
    private GateDtosToGates2WayConverter gateDtosToGates2WayConverter;

    public List<GateDto> createNewGates(@PathVariable String parkingLotId, @RequestBody List<GateDto> gateDtos) {
        return gateDtosToGates2WayConverter.toGateDtos(gateService.createNewGates(gateDtosToGates2WayConverter.toGates(gateDtos, parkingLotId)));
    }
}
