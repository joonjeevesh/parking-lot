package com.example.parkingLot.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@NoArgsConstructor
public abstract class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    //this field is used only to specify relationship, to insert, we will need only admin id
    // using NaturalId for join, scenario defined
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", insertable = false, updatable = false, referencedColumnName = "email")
    private Admin createdByAdmin;

    @Column(name = "created_by", updatable = false)
    private String createdBy;

    public BaseModel(String createdBy) {
        this.createdBy = createdBy;
    }
}
