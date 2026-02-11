package com.example.parkingLot.models;

import com.example.parkingLot.utils.RandomNumberGenerator;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;

import java.util.List;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@NoArgsConstructor
@Entity
@Setter
public class ParkingLot extends BaseModel{

    @NaturalId
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    @Column(nullable = false, updatable = false, unique = true)
    private Integer parkingLotId;

    private String name;

    private String address;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "parkingLot")
    private List<Floor> floors;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "parkingLot")
    private List<Gate> gates;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "parkingLot")
    private List<PaymentCounter> paymentCounters;

    @OneToMany(cascade = CascadeType.PERSIST, mappedBy = "parkingLot")
    private List<User> users;

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof ParkingLot)) return false;
//        ParkingLot parkingLot = (ParkingLot) o;
//        return getParkingLotId() != null && Objects.equals(getParkingLotId(), parkingLot.getParkingLotId());
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hashCode(getParkingLotId());
//    }

    @Builder
    public ParkingLot(String name, String address, List<Floor> floors, List<Gate> gates, List<PaymentCounter> paymentCounters, List<User> users, String createdBy) {
        super(createdBy);
        this.parkingLotId = RandomNumberGenerator.generateRandomInteger();
        this.name = name;
        this.address = address;
        this.floors = floors;
        this.gates = gates;
        this.paymentCounters = paymentCounters;
        this.users = users;
    }
}
