package com.airtribe.mediatrack.service;

import com.airtribe.mediatrack.entity.Doctor;

import java.util.ArrayList;
import java.util.List;

public class DoctorService {
    private List<Doctor> doctors = new ArrayList<>();

    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }
}
