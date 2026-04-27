package com.airtribe.mediatrack.entity;

public class Doctor extends Person {
    private String specialization;

    public Doctor(String fname, String lname, int age, String specialization) {
        super(fname, lname, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "firstname='" + getFirstname() + '\'' +
                ", lastname='" + getLastname() + '\'' +
                ", age=" + getAge() +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}
