package com.airtribe.mediatrack.entity;

import com.airtribe.mediatrack.constants.Constants;
import com.airtribe.mediatrack.interfaces.Payable;

public class Bill implements Payable {
    private double fees;
    final double charges = 18;


    public Bill(double amount) {
        this.fees = amount;
    }

    @Override
    public double calculateBill() {
        return fees + (fees * Constants.GST_18);
    }

    @Override
    public String toString() {
        return "Bill{" +
                "fees=" + fees +
                ", charges=" + charges +
                ", payable=" + calculateBill() +
                '}';
    }
}
