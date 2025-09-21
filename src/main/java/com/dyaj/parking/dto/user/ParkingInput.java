package com.dyaj.parking.dto.user;

import com.dyaj.parking.entity.ParkingResolver;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingInput {

    @Email(message = "userEmail is not valid")
    private String userEmail;

    @NotBlank(message = "plateNo is required")
    private String plateNo;

    @Min(message = "gateNo value is not valid", value = 1)
    private Integer gateNo;

    @NotBlank(message = "type is required")
    private ParkingResolver.Vehicle type;

}
