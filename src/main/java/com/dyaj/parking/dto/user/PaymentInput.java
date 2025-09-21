package com.dyaj.parking.dto.user;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaymentInput {
    @Min(message = "amount value is not valid", value = 1)
    private BigDecimal amount;
}
