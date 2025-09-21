package com.dyaj.parking.dto.user;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingLotInput {

    @NotBlank(message = "location is required")
    private String location;

    @Min(message = "floors value is not valid", value = 0)
    private int floors;
}
