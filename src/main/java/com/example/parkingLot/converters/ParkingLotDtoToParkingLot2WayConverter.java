package com.example.parkingLot.converters;

import com.example.parkingLot.dtos.ParkingLotDto;
import com.example.parkingLot.models.ParkingLot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ParkingLotDtoToParkingLot2WayConverter {

    @Autowired
    private ParkingFloorMinDtosToFloors2WayConverter parkingFloorMinDtosToFloors2WayConverter;

    @Autowired
    private GateDtosToGates2WayConverter gateDtosToGates2WayConverter;

    @Autowired
    private PaymentCounterDtosToPaymentCounters2WayConverter paymentCounterDtosToPaymentCounters2WayConverter;

    @Autowired
    private UserDtosToUsers2WayConverter userDtosToUsers2WayConverter;

    public ParkingLot toParkingLot(ParkingLotDto parkingLotDto) {
        ParkingLot newParkingLot = ParkingLot.builder()
                .name(parkingLotDto.getName())
                .address(parkingLotDto.getAddress())
                .build();

        newParkingLot.setFloors(parkingFloorMinDtosToFloors2WayConverter.toFloors(parkingLotDto.getParkingFloorMinDtos(), newParkingLot));
        newParkingLot.setGates(gateDtosToGates2WayConverter.toGates(parkingLotDto.getGateDtos(), newParkingLot));
        newParkingLot.setPaymentCounters(paymentCounterDtosToPaymentCounters2WayConverter.toPaymentCounters(parkingLotDto.getPaymentCounterDtos(), newParkingLot));
        newParkingLot.setUsers(userDtosToUsers2WayConverter.toUsers(parkingLotDto.getUserDtos(), newParkingLot));
        return newParkingLot;
    }

    public ParkingLotDto toParkingLotDto(ParkingLot parkingLot) {
        return ParkingLotDto.builder()
                .parkingLotId(parkingLot.getParkingLotId())
                .name(parkingLot.getName())
                .address(parkingLot.getAddress())
                .parkingFloorMinDtos(parkingFloorMinDtosToFloors2WayConverter.toFloorMinDtos(parkingLot.getFloors()))
                .gateDtos(gateDtosToGates2WayConverter.toGateDtos(parkingLot.getGates()))
                .paymentCounterDtos(paymentCounterDtosToPaymentCounters2WayConverter.toPaymentCounterDtos(parkingLot.getPaymentCounters()))
                .userDtos(userDtosToUsers2WayConverter.toUserDtos(parkingLot.getUsers()))
                .build();
    }
}
