package com.dyaj.parking.entity;

import java.util.ArrayList;
import java.util.List;

public class ParkingResolver {

    public enum SlotSize {
        EXTRA_SMALL(1), // bike
        SMALL(2),
        MEDIUM(3),
        LARGE(4),
        EXTRA_LARGE(5),
        PREMIUM_LARGE(6);

        private final Integer sizeCategory;

        SlotSize(Integer sizeCategory) {
            this.sizeCategory = sizeCategory;
        }

        public Integer getSizeCategory() {
            return sizeCategory;
        }
    }

    public enum Vehicle{
        BIKE(1),
        CAR(2),
        TRUCK(3);
        private final Integer sizeCategory;

        Vehicle(Integer sizeCategory) {
            this.sizeCategory = sizeCategory;
        }

        public Integer getSizeCategory() {
            return sizeCategory;
        }
    }

    public static SlotSize getMatchingSlotSize(Vehicle vehicle){
        for(SlotSize slotSize : SlotSize.values()){
            if(slotSize.getSizeCategory() == vehicle.getSizeCategory()){
                return slotSize;
            }
        }
        throw new RuntimeException("No matching slot size found for vehicle: " + vehicle);
    }

}
