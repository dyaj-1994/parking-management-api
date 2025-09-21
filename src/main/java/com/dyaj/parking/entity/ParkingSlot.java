package com.dyaj.parking.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class ParkingSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.ORDINAL)
    private ParkingResolver.SlotSize type;

    private int floor;

    private Boolean status;

    @ManyToOne
    @JoinColumn(name = "parking_lot_id")
    @JsonIgnore
    private ParkingLot parkingLot;

    public ParkingSlot(ParkingResolver.SlotSize type, int floor, Boolean status, ParkingLot parkingLot) {
        this.type = type;
        this.floor = floor;
        this.status = status;
        this.parkingLot = parkingLot;
    }
}

