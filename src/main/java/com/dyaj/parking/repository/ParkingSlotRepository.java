package com.dyaj.parking.repository;

import com.dyaj.parking.entity.ParkingResolver;
import com.dyaj.parking.entity.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    Optional<ParkingSlot> findFirstByTypeGreaterThanEqualAndStatusOrderByFloorAscTypeAsc(ParkingResolver.SlotSize type, Boolean status);
}
