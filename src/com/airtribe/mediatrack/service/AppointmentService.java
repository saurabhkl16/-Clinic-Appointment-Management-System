package com.airtribe.mediatrack.service;

import com.airtribe.mediatrack.entity.Appointment;
import com.airtribe.mediatrack.entity.Doctor;
import com.airtribe.mediatrack.entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {
    private List<Appointment> appointments = new ArrayList<>();

    public Appointment createAppointment(Appointment a) {
        appointments.add(a);
        return a;
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    public List<Appointment> displayAppointments() {
        return appointments;
    }

}
