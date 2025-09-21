package com.dyaj.parking.entity;

public enum PaymentStatus {
    PAID("PAID"),
    PENDING("PENDING");

    private final String status;

    PaymentStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
