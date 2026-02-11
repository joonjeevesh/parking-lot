package com.example.parkingLot.dtos;

import com.example.parkingLot.enums.ParkingSpotType;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Map;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ParkingFloorMinDto extends BaseDto{
    private Integer floorNumber;

    private Map<ParkingSpotType, Integer> spotTypeToCountMap;
}
