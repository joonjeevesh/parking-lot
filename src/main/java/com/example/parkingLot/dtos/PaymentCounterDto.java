package com.example.parkingLot.dtos;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(builderMethodName = "paymentCounterDtoBuilder")
public class PaymentCounterDto extends BaseDto{
    private Integer counterNumber;

    private Integer floorNumber;
}
