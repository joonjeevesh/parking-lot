package com.example.parkingLot.repositories;

import com.example.parkingLot.models.Gate;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GateRepository extends CrudRepository<Gate, Long> {
}
