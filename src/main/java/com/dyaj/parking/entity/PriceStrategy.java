package com.dyaj.parking.entity;

public enum PriceStrategy {

    FLAT_RATE("FLAT_RATE"),
    AS_PER_SPACE("AS_PER_SPACE");

    private final String strategy;

    PriceStrategy(String strategy) {
        this.strategy = strategy;
    }

    public String getStrategy() {
        return strategy;
    }
}
