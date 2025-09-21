package com.dyaj.parking.controller;

import com.dyaj.parking.dto.user.*;
import com.dyaj.parking.entity.*;
import com.dyaj.parking.exception.CustomException;
import com.dyaj.parking.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    ParkingSlotRepository parkingSlotRepository;

    @Autowired
    TicketRepository ticketRepository;

    @Autowired
    VehicleRepository vehicleRepository;

    @Autowired
    AppUserRepository appUserRepository;

    @Autowired
    PaymentRepository paymentRepository;

    @Autowired
    PricingInfoRepository pricingInfoRepository;

    @GetMapping("/dashboard")
    public String userDashboard() {
        return "Welcome, USER!";
    }

    @PostMapping("/park")
    public ResponseEntity<ParkingOutput> parkVehicle(@RequestBody @Valid ParkingInput parkingInput) throws CustomException {
        // fetch owner id
        AppUser appUser = appUserRepository.findByEmail(parkingInput.getUserEmail()).orElseThrow(() -> new CustomException("User not found"));
        // save vehicle info
        Vehicle vehicle = vehicleRepository.findByPlateNo(parkingInput.getPlateNo()).orElseGet(() -> vehicleRepository.save(new Vehicle(parkingInput.getPlateNo(), parkingInput.getType(), appUser)));
        // find a free slot where vehicle can fit
        ParkingResolver.SlotSize slotSize = ParkingResolver.getMatchingSlotSize(parkingInput.getType());
        Optional<ParkingSlot> parkingSlot = parkingSlotRepository.findFirstByTypeGreaterThanEqualAndStatusOrderByFloorAscTypeAsc(slotSize, Boolean.TRUE);
        if(parkingSlot.isEmpty()){
            throw new CustomException("No free slot available");
        }
        // book the slot
        ParkingSlot slot = parkingSlot.get();
        slot.setStatus(Boolean.FALSE);
        parkingSlotRepository.save(slot);
        // create a ticket
        Ticket ticket = ticketRepository.save(new Ticket(vehicle, slot, LocalDateTime.now()));
        // return response
        return ResponseEntity.ok(new ParkingOutput(parkingSlot.get().getId(), ticket.getId()));
    }

    @GetMapping("/payment/{ticketId}")
    public ResponseEntity<PaymentEstimate> getPaymentDetails(@PathVariable @Min(message = "ticketId value is not valid", value = 1)Long ticketId) throws CustomException {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(()-> new CustomException("Ticket not found"));
        PricingInfo pricingInfo = pricingInfoRepository.findById(new PricingIdentifier(ticket.getSlot().getType(), PriceStrategy.AS_PER_SPACE))
                .orElseThrow(() -> new CustomException("Pricing Info missing"));
        return ResponseEntity.ok(new PaymentEstimate(pricingInfo.getHourlyRate()));
    }

    @PatchMapping("/payment/{ticketId}")
    public ResponseEntity<String> payForParking(@PathVariable @Min(message = "ticketId value is not valid", value = 1) Long ticketId, @RequestBody @Valid PaymentInput paymentInput) throws CustomException{
        try {
            ticketRepository.findById(ticketId).ifPresentOrElse(ticket -> {
                Payment payment = new Payment(ticket, paymentInput.getAmount());
                paymentRepository.save(payment);
                ticket.setPayment(payment);
                ticketRepository.save(ticket);
            }, () -> {
                throw new RuntimeException("Ticket not found");
            });
        } catch (RuntimeException e) {
            throw new CustomException(e.getMessage());
        }

        return ResponseEntity.ok("Payment successful");
    }

    @PutMapping("/retrieve/{ticketId}")
    public ResponseEntity<RetrieveOutput> unparkVehicle(@PathVariable @Min(message = "ticketId value is not valid", value = 1) Long ticketId) throws CustomException {
        try {
            ticketRepository.findById(ticketId).ifPresentOrElse(ticket -> {
                if (ticket.getPayment().getStatus() == PaymentStatus.PAID) {
                    ticket.setStatus(Ticket.Status.CLOSED);
                    ticket.setExitTime(LocalDateTime.now());
                    ticketRepository.save(ticket);
                    ParkingSlot slot = ticket.getSlot();
                    slot.setStatus(Boolean.FALSE);
                    parkingSlotRepository.save(slot);
                } else {
                    throw new RuntimeException("Payment not done");
                }
            }, () -> {
                throw new RuntimeException("Ticket not found");
            });
        } catch (RuntimeException e) {
            throw new CustomException(e.getMessage());
        }
        return ResponseEntity.ok(new RetrieveOutput(Boolean.TRUE, PaymentStatus.PAID.getStatus()));
    }

}
