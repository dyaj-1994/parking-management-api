package com.dyaj.parking.controller;

import com.dyaj.parking.dto.admin.ParkingSlotInput;
import com.dyaj.parking.dto.admin.PriceSetup;
import com.dyaj.parking.dto.user.ParkingLotInput;
import com.dyaj.parking.entity.*;
import com.dyaj.parking.exception.CustomException;
import com.dyaj.parking.repository.AppUserRepository;
import com.dyaj.parking.repository.ParkingLotRepository;
import com.dyaj.parking.repository.ParkingSlotRepository;
import com.dyaj.parking.repository.PricingInfoRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    ParkingLotRepository parkingLotRepository;

    @Autowired
    ParkingSlotRepository parkingSlotRepository;

    @Autowired
    AppUserRepository appUserRepository;

    @Autowired
    PricingInfoRepository pricingInfoRepository;

    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Welcome, ADMIN!";
    }

    @PostMapping("/promote/{email}")
    public ResponseEntity<?> promoteUser(@PathVariable @Email(message = "Email should be valid") String email) {
        AppUser user = appUserRepository.findByEmail(email).orElseThrow();
        user.setRole(AppUser.Role.ADMIN);
        appUserRepository.save(user);
        return ResponseEntity.ok("User promoted to ADMIN");
    }

    @GetMapping("/lots")
    public ResponseEntity<List<ParkingLot>> getAllParkingLots() {
        return ResponseEntity.ok(parkingLotRepository.findAll());
    }

    @GetMapping("/lots/{parkingLotId}")
    public ResponseEntity<ParkingLot> getParkingLot(@PathVariable @Min(message = "parkingLotId value is not valid", value = 1) Long parkingLotId) throws CustomException {
        ParkingLot lot = parkingLotRepository.findById(parkingLotId)
                .orElseThrow(() -> new CustomException("Parking lot does not exist"));
        return ResponseEntity.ok(lot);
    }

    @PostMapping("/lots")
    public ResponseEntity<String> addParkingLots(@RequestBody @Valid ParkingLotInput newParkingLot) {
        parkingLotRepository.save(new ParkingLot(newParkingLot.getLocation(), newParkingLot.getFloors()));
        return ResponseEntity.ok("Parking lot added successfully");
    }

    @PostMapping("/lots/{parkingLotId}/slot")
    public ResponseEntity<String> addParkingSlots(@PathVariable @Min(message = "parkingLotId value is not valid", value = 1) Long parkingLotId, @RequestBody @Valid ParkingSlotInput parkingSlotInput) throws CustomException {
        ParkingLot parkingLot = parkingLotRepository.findById(parkingLotId).orElseThrow(() -> new CustomException("Parking lot does not exist"));
        parkingSlotRepository.save(new ParkingSlot(parkingSlotInput.getParkingType(), parkingSlotInput.getFloor(), Boolean.TRUE, parkingLot));
        return ResponseEntity.ok("Parking slot added");
    }

    @DeleteMapping("/slots/{parkingSlotId}")
    public ResponseEntity<?> hideParkingSlots(@PathVariable @Min(message = "parkingSlotId value is not valid", value = 1) Long parkingSlotId) throws CustomException {
        try {
            parkingSlotRepository.findById(parkingSlotId).ifPresentOrElse(
                    slot -> {
                        slot.setStatus(Boolean.FALSE);
                        parkingSlotRepository.save(slot);
                    },
                    () -> {
                        throw new RuntimeException("Parking slot does not exist");
                    }
            );
        } catch (RuntimeException e) {
            throw new CustomException(e.getMessage());
        }
        return ResponseEntity.ok("Parking slot hidden");
    }

    @PutMapping("/pricing")
    public ResponseEntity<String> updatePricing(@RequestBody @Valid PriceSetup priceSetup) {
        PricingIdentifier pricingIdentifier = new PricingIdentifier(priceSetup.getSlotSize(), priceSetup.getPriceStrategy());
        pricingInfoRepository.findById(pricingIdentifier).ifPresentOrElse(
                pricingInfo -> {
                    pricingInfo.setPricingIdentifier(pricingIdentifier);
                    pricingInfo.setHourlyRate(priceSetup.getHourlyRate());
                    pricingInfoRepository.save(pricingInfo);
                },
                () -> {
                    PricingInfo pricingInfo = new PricingInfo();
                    pricingInfo.setPricingIdentifier(pricingIdentifier);
                    pricingInfo.setHourlyRate(priceSetup.getHourlyRate());
                    pricingInfoRepository.save(pricingInfo);
                }
        );
        return ResponseEntity.ok("Pricing updated");
    }

}
