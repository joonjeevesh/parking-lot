package com.example.parkingLot.dtos;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ParkingLotDto extends BaseDto{
    private Integer parkingLotId;

    private String name;

    private String address;

    List<ParkingFloorMinDto> parkingFloorMinDtos;

    List<GateDto> gateDtos;

    List<PaymentCounterDto> paymentCounterDtos;

    List<UserDto> userDtos;
}
