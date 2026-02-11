package com.example.parkingLot.models;

import jakarta.persistence.*;
import lombok.*;

@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Getter
@Entity
public class PaymentCounter extends BaseModel{

    @EqualsAndHashCode.Include
    @Column(nullable = false)
    private Integer counterNumber;

    private Integer floorNumber;

    @OneToOne
    private ParkingAttendant parkingAttendant;

    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    @ManyToOne(optional = false)
    @JoinColumn(updatable = false)
    private ParkingLot parkingLot;

    @Builder
    public PaymentCounter(Integer counterNumber, Integer floorNumber, ParkingAttendant parkingAttendant, ParkingLot parkingLot, String createdBy) {
        super(createdBy);
        this.counterNumber = counterNumber;
        this.floorNumber = floorNumber;
        this.parkingAttendant = parkingAttendant;
        this.parkingLot = parkingLot;
    }
}
