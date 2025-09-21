package com.dyaj.parking.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class PricingIdentifier {
    @Enumerated(EnumType.STRING)
    private ParkingResolver.SlotSize slotSize;

    @Enumerated(EnumType.STRING)
    private PriceStrategy priceStrategy;

}
