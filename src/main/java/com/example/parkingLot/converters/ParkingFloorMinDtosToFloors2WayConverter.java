package com.example.parkingLot.converters;

import com.example.parkingLot.dtos.ParkingFloorMinDto;
import com.example.parkingLot.enums.ParkingSpotStatus;
import com.example.parkingLot.enums.ParkingSpotType;
import com.example.parkingLot.models.Floor;
import com.example.parkingLot.models.ParkingLot;
import com.example.parkingLot.models.ParkingSpot;
import com.example.parkingLot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ParkingFloorMinDtosToFloors2WayConverter {

    @Autowired
    private ParkingLotService parkingLotService;

    public List<Floor> toFloors(List<ParkingFloorMinDto> parkingFloorMinDtos, String parkingLotId) {
        ParkingLot parkingLot = parkingLotService.getByParkingLotId(parkingLotId);
        return toFloors(parkingFloorMinDtos, parkingLot);
    }

    public List<Floor> toFloors(List<ParkingFloorMinDto> parkingFloorMinDtos, ParkingLot parkingLot) {
        List<Floor> floors = new ArrayList<>();
        parkingFloorMinDtos.stream().forEach( parkingFloorMinDto -> {
            Floor newFloor = Floor.builder()
                    .floorNumber(parkingFloorMinDto.getFloorNumber())
                    .createdBy(parkingFloorMinDto.getCreatedBy())
                    .parkingLot(parkingLot)
                    .build();

            List<ParkingSpot> parkingSpots = new ArrayList<>();

            for (Map.Entry<ParkingSpotType, Integer> entry : parkingFloorMinDto.getSpotTypeToCountMap().entrySet()) {
                for (int i = 1; i <= entry.getValue(); i++) {
                    parkingSpots.add(ParkingSpot.builder()
                            .floor(newFloor)
                            .spotStatus(ParkingSpotStatus.UNOCCUPIED)
                            .spotNumber(i)
                            .spotType(entry.getKey())
                            .createdBy(parkingFloorMinDto.getCreatedBy())
                            .parkingLotId(parkingLot.getParkingLotId())
                            .build());
                }
            }

            newFloor.setParkingSpots(parkingSpots);
            floors.add(newFloor);
        });
        return floors;
    }

    public List<ParkingFloorMinDto> toFloorMinDtos(List<Floor> floors) {
        List<ParkingFloorMinDto> parkingFloorMinDtos = new ArrayList<>();
        floors.stream().forEach( floor -> {
            Map<ParkingSpotType, Integer> spotTypeToCountMap = new HashMap<>();
            for (ParkingSpot parkingSpot: floor.getParkingSpots()) {
                if(!spotTypeToCountMap.containsKey(parkingSpot.getSpotType())) {
                    spotTypeToCountMap.put(parkingSpot.getSpotType(), 0);
                }

                spotTypeToCountMap.put(parkingSpot.getSpotType(), spotTypeToCountMap.get(parkingSpot.getSpotType()) + 1);
            }
             parkingFloorMinDtos.add(ParkingFloorMinDto.builder()
                    .floorNumber(floor.getFloorNumber())
                    .spotTypeToCountMap(spotTypeToCountMap)
                    .build());
        });
        return parkingFloorMinDtos;
    }
}
