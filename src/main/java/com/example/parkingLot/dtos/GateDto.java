package com.example.parkingLot.dtos;


import com.example.parkingLot.enums.GateType;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GateDto extends BaseDto{
    private GateType gateType;

    private Integer gateNumber;

    private Integer floorNumber;
}
