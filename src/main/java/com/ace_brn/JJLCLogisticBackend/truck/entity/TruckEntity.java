package com.ace_brn.JJLCLogisticBackend.truck.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;


import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Builder
@Table(name = "trucks")
public class TruckEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "truck_Id",nullable = false)
    private UUID truckId;

    @Column(name = "plateNumber",unique = true)
    private String plateNumber;

    @Column(name = "registrationDate")
    private LocalDateTime registrationDate;

    @Column(name="OR_Expiration")
    private LocalDateTime orExpiration;

    @Column(name = "truckType")
    private TruckType truckType;


}
