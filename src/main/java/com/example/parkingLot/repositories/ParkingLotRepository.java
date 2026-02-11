package com.example.parkingLot.repositories;

import com.example.parkingLot.models.ParkingLot;
import org.springframework.data.repository.CrudRepository;

public interface ParkingLotRepository extends CrudRepository<ParkingLot, Long> {
    ParkingLot findByParkingLotId(String parkingLotId);
}
