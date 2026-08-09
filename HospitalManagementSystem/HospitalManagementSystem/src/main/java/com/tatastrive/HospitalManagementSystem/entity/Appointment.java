package com.tatastrive.HospitalManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Appointment {
    @Id
    private int appointmentNo;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String symptoms;
    private String status;

    public Appointment(){

    }

    public Appointment(int appointmentNo, LocalDate appointmentDate , LocalTime appointmentTime , String symptoms, String status){

        this.appointmentNo=appointmentNo;
        this.appointmentDate=appointmentDate;
        this.appointmentTime=appointmentTime;
        this.symptoms = symptoms;
        this.status=status;
    }

    public int getAppointmentNo(){
        return appointmentNo;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public String getStatus() {
        return status;
    }

    public void setAppointmentNo(int appointmentNo) {
        this.appointmentNo = appointmentNo;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


