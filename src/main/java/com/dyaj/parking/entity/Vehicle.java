package com.dyaj.parking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Setter
@Getter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plateNo;

    @Enumerated(EnumType.STRING)
    private ParkingResolver.Vehicle type;

    @OneToOne
    @JoinColumn(name = "owner_id")
    private AppUser appUser;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<Ticket> tickets = new ArrayList<>();

    public Vehicle(String plateNo, ParkingResolver.Vehicle type, AppUser appUser) {
        this.plateNo = plateNo;
        this.type = type;
        this.appUser = appUser;
    }
}
