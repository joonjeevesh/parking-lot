package com.example.parkingLot.models;

import com.example.parkingLot.enums.UserType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@DiscriminatorValue(UserType.Values.PARKING_ATTENDANT)
public class ParkingAttendant extends User{
    @Builder
    public ParkingAttendant(String createdBy, String name, String email, ParkingLot parkingLot) {
        super(createdBy, name, email, parkingLot);
    }
}
