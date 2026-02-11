package com.example.parkingLot.services;

import com.example.parkingLot.models.ParkingLot;
import com.example.parkingLot.repositories.ParkingLotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParkingLotService {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    public ParkingLot getByParkingLotId(String parkingLotId) {
        return parkingLotRepository.findByParkingLotId(parkingLotId);
    }

    public ParkingLot createNewParkingLot(ParkingLot parkingLot) {
        return parkingLotRepository.save(parkingLot);
    }
}
