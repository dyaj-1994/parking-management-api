package com.dyaj.parking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PricingInfo {

    @EmbeddedId
    private PricingIdentifier pricingIdentifier;

    private BigDecimal hourlyRate;

}
