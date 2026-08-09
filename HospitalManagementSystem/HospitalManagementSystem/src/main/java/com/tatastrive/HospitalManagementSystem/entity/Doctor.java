package com.tatastrive.HospitalManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Doctor {
    @Id
    public int doctorId;
    public String doctorName;
    public String specialization;
    public double consultationFees;

    public Doctor(){

    }

    public Doctor(int doctorId,String doctorName, String specialization,double consultationFees){
        this.doctorId=doctorId;
        this.doctorName=doctorName;
        this.specialization=specialization;
        this.consultationFees=consultationFees;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFees() {
        return consultationFees;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setConsultationFees(double consultationFees) {
        this.consultationFees = consultationFees;
    }
}
