package com.example.parkingLot.models;

import com.example.parkingLot.enums.GateType;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Gate extends BaseModel{

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private GateType gateType;

    @EqualsAndHashCode.Include
    @Column(nullable = false)
    private Integer gateNumber;

    private Integer floorNumber;

    @OneToOne
    private ParkingAttendant parkingAttendant;

    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    @ManyToOne(optional = false)
    @JoinColumn(updatable = false)
    private ParkingLot parkingLot;

    @Builder
    public Gate(GateType gateType, Integer gateNumber, Integer floorNumber, ParkingAttendant parkingAttendant, ParkingLot parkingLot, String createdBy) {
        super(createdBy);
        this.gateType = gateType;
        this.gateNumber = gateNumber;
        this.floorNumber = floorNumber;
        this.parkingAttendant = parkingAttendant;
        this.parkingLot = parkingLot;
    }
}
