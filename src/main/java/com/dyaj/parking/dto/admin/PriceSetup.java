package com.dyaj.parking.dto.admin;

import com.dyaj.parking.entity.ParkingResolver;
import com.dyaj.parking.entity.PriceStrategy;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class PriceSetup {

    @NotBlank(message = "slotSize is required")
    private ParkingResolver.SlotSize slotSize;

    @Min(message = "hourlyRate value is not valid", value = 0)
    private BigDecimal hourlyRate;

    @NotBlank(message = "priceStrategy is required")
    private PriceStrategy priceStrategy;

}
