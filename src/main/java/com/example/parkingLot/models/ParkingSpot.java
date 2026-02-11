package com.example.parkingLot.models;

import com.example.parkingLot.enums.ParkingSpotStatus;
import com.example.parkingLot.enums.ParkingSpotType;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Getter
@Entity
public class ParkingSpot extends BaseModel{

    @EqualsAndHashCode.Include
    @Column(nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    private ParkingSpotType spotType;

    @EqualsAndHashCode.Include
    @Column(nullable = false)
    private Integer spotNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ParkingSpotStatus spotStatus;

    @EqualsAndHashCode.Include
    @ManyToOne(optional = false)
    @JoinColumn(updatable = false)
    private Floor floor;

    //this field is used only to specify relation, create foreign key!
    //using naturalId, scenario defined
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_lot_id", insertable = false, updatable = false, referencedColumnName = "parkingLotId")
    private ParkingLot parkingLot;

    //this field is used ONLY for identification of a parking spot
    @EqualsAndHashCode.Include
    @Column(name = "parking_lot_id", updatable = false, nullable = false)
    private Integer parkingLotId;

    @Builder
    public ParkingSpot(ParkingSpotType spotType, Integer spotNumber, ParkingSpotStatus spotStatus, Floor floor, Integer parkingLotId, String createdBy) {
        super(createdBy);
        this.spotType = spotType;
        this.spotNumber = spotNumber;
        this.spotStatus = spotStatus;
        this.floor = floor;
        this.parkingLotId = parkingLotId;
    }

    public void setSpotNumber(Integer spotNumber) {
        this.spotNumber = spotNumber;
    }

    public void setSpotStatus(ParkingSpotStatus spotStatus) {
        this.spotStatus = spotStatus;
    }
}
