package com.example.parkingLot.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Getter
@Entity
public class Floor extends BaseModel{

    @EqualsAndHashCode.Include
    @Column(nullable = false, updatable = false)
    private Integer floorNumber;

    @EqualsAndHashCode.Include
    @ManyToOne(optional = false)
    @JoinColumn(name = "parking_lot_id", updatable = false)
    private ParkingLot parkingLot;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "floor")
    private List<ParkingSpot> parkingSpots;

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof ParkingLot)) return false;
//        Floor floor = (Floor) o;
//        return getFloorNumber() != null && Objects.equals(getFloorNumber(), floor.getFloorNumber()) &&
//               getParkingLot() != null && getParkingLot().equals(floor.getParkingLot());
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(getFloorNumber(), getParkingLot());
//    }

    @Builder
    public Floor(Integer floorNumber, ParkingLot parkingLot, List<ParkingSpot> parkingSpots, String createdBy) {
        super(createdBy);
        this.floorNumber = floorNumber;
        this.parkingLot = parkingLot;
        this.parkingSpots = parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }
}
