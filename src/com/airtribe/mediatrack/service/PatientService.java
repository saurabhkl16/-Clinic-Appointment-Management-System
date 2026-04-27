package com.airtribe.mediatrack.service;

import com.airtribe.mediatrack.entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientService {
    private List<Patient> patients = new ArrayList<>();

    public void addPatients(Patient p) {
        patients.add(p);
    }

    public List<Patient> getPatients() {
        return patients;
    }
}
