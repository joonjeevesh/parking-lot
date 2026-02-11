package com.example.parkingLot.controllers;

import com.example.parkingLot.converters.ParkingLotDtoToParkingLot2WayConverter;
import com.example.parkingLot.dtos.ParkingLotDto;
import com.example.parkingLot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parking-lot")
public class ParkingLotController {

    @Autowired
    private ParkingLotService parkingLotService;

    @Autowired
    private ParkingLotDtoToParkingLot2WayConverter parkingLotDtoToParkingLot2WayConverter;

    @PostMapping
    public ParkingLotDto createParkingLot(@RequestBody ParkingLotDto parkingLotDto) {
        return parkingLotDtoToParkingLot2WayConverter.toParkingLotDto(parkingLotService.createNewParkingLot(parkingLotDtoToParkingLot2WayConverter.toParkingLot(parkingLotDto)));
    }
}
