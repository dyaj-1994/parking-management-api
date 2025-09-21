package com.dyaj.parking.dto.admin;

import com.dyaj.parking.entity.ParkingResolver;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSlotInput {

    @NotBlank(message = "parkingType is required")
    private ParkingResolver.SlotSize parkingType;

    @Min(message = "floor value is not valid", value = 0)
    private int floor;

}
