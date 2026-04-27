package com.airtribe.mediatrack.entity;

import com.airtribe.mediatrack.util.IdGenerator;

public class Person {
    private int id;
    private String firstname;
    private String lastname;
    private int age;

    public Person(String firstname, String lastname, int age) {
        this.id = IdGenerator.getPersonId();
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
    }

    public int getPatientid() {
        return id;
    }

    public void setPatientid(int patientid) {
        this.id = patientid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientid=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", age=" + age +
                '}';
    }
}
