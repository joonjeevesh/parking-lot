package com.example.parkingLot.controllers;

import com.example.parkingLot.converters.ParkingFloorMinDtosToFloors2WayConverter;
import com.example.parkingLot.dtos.ParkingFloorMinDto;
import com.example.parkingLot.services.FloorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking-lot/{parkingLotId}/floor")
public class FloorController {

    @Autowired
    private FloorService floorService;

    @Autowired
    private ParkingFloorMinDtosToFloors2WayConverter parkingFloorMinDtosToFloors2WayConverter;

    @PostMapping
    public List<ParkingFloorMinDto> createNewFloors(@PathVariable String parkingLotId, @RequestBody List<ParkingFloorMinDto> parkingFloorMinDtos) {
        return parkingFloorMinDtosToFloors2WayConverter.toFloorMinDtos(floorService.createNewFloors(parkingFloorMinDtosToFloors2WayConverter.toFloors(parkingFloorMinDtos, parkingLotId)));
    }
}
