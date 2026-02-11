package com.example.parkingLot.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;

@NoArgsConstructor
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Setter
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public abstract class User extends BaseModel{
    @Column(nullable = false)
    private String name;

    @NaturalId
    @Setter(AccessLevel.NONE)
    @EqualsAndHashCode.Include
    @Column(nullable = false, updatable = false, unique = true)
    private String email;

    @ManyToOne
    private ParkingLot parkingLot;

    public User(String createdBy, String name, String email, ParkingLot parkingLot) {
        super(createdBy);
        this.name = name;
        this.email = email;
        this.parkingLot = parkingLot;
    }
}
