package com.tatastrive.HospitalManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patient {
    @Id
    public int patientId;
    public String patientName;
    public int age;
    public String gender;
    public String disease;

    public Patient(){

    }
    public Patient(int patientId,String patientName,int age, String gender,String disease){
        this.patientId=patientId;
        this.patientName=patientName;
        this.age=age;
        this.gender=gender;
        this.disease=disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDisease() {
        return disease;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}
