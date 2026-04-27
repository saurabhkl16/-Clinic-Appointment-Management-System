package com.airtribe.mediatrack.entity;

import com.airtribe.mediatrack.util.IdGenerator;

public class Appointment {
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String time;

    public Appointment(Doctor doctor, Patient patient, String time) {
        this.appointmentId = IdGenerator.getAppointmentId();
        this.doctor = doctor;
        this.patient = patient;
        this.time = time;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + appointmentId +
                ", doctor=" + doctor.getFirstname() +
                ", patient=" + patient.getFirstname() +
                ", time='" + time + '\'' +
                '}';
    }
}
