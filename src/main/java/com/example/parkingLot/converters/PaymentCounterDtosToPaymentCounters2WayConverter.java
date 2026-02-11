package com.example.parkingLot.converters;

import com.example.parkingLot.dtos.PaymentCounterDto;
import com.example.parkingLot.models.ParkingLot;
import com.example.parkingLot.models.PaymentCounter;
import com.example.parkingLot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PaymentCounterDtosToPaymentCounters2WayConverter {

    @Autowired
    private ParkingLotService parkingLotService;

    public List<PaymentCounter> toPaymentCounters(List<PaymentCounterDto> paymentCounterDtos, String parkingLotId) {
        ParkingLot parkingLot = parkingLotService.getByParkingLotId(parkingLotId);
        return toPaymentCounters(paymentCounterDtos, parkingLot);
    }

    public List<PaymentCounter> toPaymentCounters(List<PaymentCounterDto> paymentCounterDtos, ParkingLot parkingLot) {
        return paymentCounterDtos.stream().map(paymentCounterDto ->
                PaymentCounter.builder()
                        .counterNumber(paymentCounterDto.getCounterNumber())
                        .floorNumber(paymentCounterDto.getFloorNumber())
                        .createdBy(paymentCounterDto.getCreatedBy())
                        .parkingLot(parkingLot)
                        .build()).toList();
    }

    public List<PaymentCounterDto> toPaymentCounterDtos(List<PaymentCounter> paymentCounters) {
        List<PaymentCounterDto> paymentCounterDtos = new ArrayList<>();

        paymentCounters.forEach(paymentCounter -> paymentCounterDtos.add(PaymentCounterDto.paymentCounterDtoBuilder()
                .counterNumber(paymentCounter.getCounterNumber())
                .floorNumber(paymentCounter.getFloorNumber())
                .createdBy(paymentCounter.getCreatedBy())
                .build()));
        return paymentCounterDtos;
    }
}
