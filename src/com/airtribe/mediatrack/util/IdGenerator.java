package com.airtribe.mediatrack.util;

public class IdGenerator {
    private static int personId = 0;
    private static int billId = 5000;
    private static int appointmentId = 10000;

    public static int getPersonId() {
        return personId++;
    }

    public static int getBillId() {
        return billId++;
    }

    public static int getAppointmentId() {
        return appointmentId++;
    }

}
