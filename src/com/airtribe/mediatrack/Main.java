package com.airtribe.mediatrack;

import com.airtribe.mediatrack.entity.*;
import com.airtribe.mediatrack.service.AppointmentService;
import com.airtribe.mediatrack.service.DoctorService;
import com.airtribe.mediatrack.service.PatientService;

public class Main {
    public static void main(String[] args) {
        DoctorService ds = new DoctorService();
        PatientService ps = new PatientService();
        AppointmentService as = new AppointmentService();

        Doctor shiv = new Doctor("shiv","thakray",28,"heart");
        Patient ram = new Patient("ram","solanke",28,"heart");
        Appointment ap = new Appointment(shiv,ram,"12");
        Bill bill = new Bill(200);

        System.out.println(bill.calculateBill());

        ds.addDoctor(shiv);
        ps.addPatients(ram);
        as.createAppointment(ap);

        System.out.println(ds.getDoctors());
        System.out.println(ps.getPatients());
        System.out.println(as.getAllAppointments());

    }
}
