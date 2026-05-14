package com.upi.app.model;

public class VPA {
    Long vpaId;
    String vpaAddress;
    Boolean isActive;

    public VPA(Long vpaId, String vpaAddress, Boolean isActive) {
        this.vpaId = vpaId;
        this.vpaAddress = vpaAddress;
        this.isActive = isActive;
    }

    public void displayVPA() {
        System.out.println("UPI ID: " + vpaAddress + " | Active: " + isActive);
    }
}
