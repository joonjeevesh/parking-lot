package com.example.parkingLot.repositories;

import com.example.parkingLot.models.ParkingSpot;
import org.springframework.data.repository.CrudRepository;

public interface ParkingSpotRepository extends CrudRepository<ParkingSpot, Long> {
}
