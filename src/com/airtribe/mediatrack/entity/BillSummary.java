package com.airtribe.mediatrack.entity;

import com.airtribe.mediatrack.util.IdGenerator;

public final class BillSummary {
    private int billId;
    private String customerName;
    private double billAmount;

    public BillSummary(String customerName, double billAmount) {
        this.billId = IdGenerator.getBillId();
        this.customerName = customerName;
        this.billAmount = billAmount;
    }

    public int getBillId() {
        return billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBillAmount() {
        return billAmount;
    }

    @Override
    public String toString() {
        return "BillSummary{" +
                "billId=" + billId +
                ", customerName='" + customerName + '\'' +
                ", billAmount=" + billAmount +
                '}';
    }
}
