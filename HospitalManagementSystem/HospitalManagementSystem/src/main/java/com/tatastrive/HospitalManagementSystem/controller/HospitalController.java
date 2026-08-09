package com.tatastrive.HospitalManagementSystem.controller;

import com.tatastrive.HospitalManagementSystem.entity.Appointment;
import com.tatastrive.HospitalManagementSystem.entity.Doctor;
import com.tatastrive.HospitalManagementSystem.entity.Patient;
import com.tatastrive.HospitalManagementSystem.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class HospitalController {

    @Autowired
    HospitalService service;

    //add Doctor
    @PostMapping("/doctor/add")
    public String addDoctor(@RequestBody Doctor doctor){
        return service.addDoctor(doctor);
    }

    //view all doctors
    @GetMapping("/doctor/all")
    public List<Doctor> getDoctor(){
        return service.getAllDoctor();
    }

    //search doctor
    @GetMapping("/doctor/{id}")
    public Doctor searchDoctor(@PathVariable int id){
        return service.searchDoctor(id);
    }

    //update doctor
    @PutMapping("/doctor/update")
    public String updateDoctor(@RequestBody Doctor doctor){
        return service.updateDoctor(doctor);
    }

    //delete doctor
    @DeleteMapping("/doctor/delete/{id}")
    public String deleteDoctor(@PathVariable int id){
        return service.deleteDoctor(id);
    }

    //------------------------
    // Add Patient
    @PostMapping("/patient/add")
    public String addPatient(@RequestBody Patient patient){
        return service.addPatient(patient);
    }

    // View All Patients
    @GetMapping("/patient/all")
    public List<Patient> getPatient(){
        return service.getAllPatient();
    }

    // Search Patient
    @GetMapping("/patient/{id}")
    public Patient searchPatient(@PathVariable int id){
        return service.searchPatient(id);
    }

    // Update Patient
    @PutMapping("/patient/update")
    public String updatePatient(@RequestBody Patient patient){
        return service.updatePatient(patient);
    }

    // Delete Patient
    @DeleteMapping("/patient/delete/{id}")
    public String deletePatient(@PathVariable int id){
        return service.deletePatient(id);
    }

    //_____________________
// Add Appointment
    @PostMapping("/appointment/add")
    public String addAppointment(@RequestBody Appointment appointment){
        return service.addAppointment(appointment);
    }

    // View All Appointments
    @GetMapping("/appointment/all")
    public List<Appointment> getAppointment(){
        return service.getAllAppointment();
    }

    // Search Appointment
    @GetMapping("/appointment/{id}")
    public Appointment searchAppointment(@PathVariable int id){
        return service.searchAppointment(id);
    }

    // Update Appointment
    @PutMapping("/appointment/update")
    public String updateAppointment(@RequestBody Appointment appointment){
        return service.updateAppointment(appointment);
    }

    // Delete Appointment
    @DeleteMapping("/appointment/delete/{id}")
    public String deleteAppointment(@PathVariable int id){
        return service.deleteAppointment(id);
    }

}
