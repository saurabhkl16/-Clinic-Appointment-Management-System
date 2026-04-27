package com.airtribe.mediatrack.entity;

public class Patient extends Person {
    private String disease;

    public Patient(String firstname, String lastname, int age, String disease) {
        super(firstname, lastname, age);
        this.disease = disease;
    }

}
