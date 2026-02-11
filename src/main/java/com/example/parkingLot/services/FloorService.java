package com.example.parkingLot.services;

import com.example.parkingLot.models.Floor;
import com.example.parkingLot.repositories.FloorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FloorService {

    @Autowired
    private FloorRepository floorRepository;

    public List<Floor> createNewFloors(List<Floor> floors) {
        return (List<Floor>) floorRepository.saveAll(floors);
    }
}
