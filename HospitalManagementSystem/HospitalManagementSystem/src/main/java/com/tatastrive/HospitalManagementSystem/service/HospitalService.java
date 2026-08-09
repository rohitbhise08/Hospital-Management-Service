package com.tatastrive.HospitalManagementSystem.service;

import com.tatastrive.HospitalManagementSystem.entity.Appointment;
import com.tatastrive.HospitalManagementSystem.entity.Doctor;
import com.tatastrive.HospitalManagementSystem.entity.Patient;
import com.tatastrive.HospitalManagementSystem.repoository.AppointmentRepository;
import com.tatastrive.HospitalManagementSystem.repoository.DoctorRepository;
import com.tatastrive.HospitalManagementSystem.repoository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {
   
    @Autowired
    PatientRepository patientRepository;

    @Autowired
    DoctorRepository doctorRepository;

    @Autowired
    AppointmentRepository appointmentRepository;

    //add doctor
    public String addDoctor(Doctor doctor){
        doctorRepository.save(doctor);
        return "Doctor Added Successfully";
    }

    //view doctors
    public List<Doctor> getAllDoctor(){
        return doctorRepository.findAll();
    }

    //search doctors
    public Doctor searchDoctor(int id){
        return doctorRepository.findById(id).orElse(null);
    }

    //update doctor
    public String updateDoctor (Doctor doctor){
        doctorRepository.save(doctor);
        return "doctor updated successfully";
    }

    //delete doctor
    public String deleteDoctor(int id){
        doctorRepository.deleteById(id);
        return "doctor deleted successfully";
    }

    //add Patient
    public String addPatient (Patient patient){
        patientRepository.save(patient);
        return "patient added successfully";
    }

    //view all patient
    public List<Patient> getAllPatient(){
        return  patientRepository.findAll();
    }


    // Search Patient
    public Patient searchPatient(int id){
        return patientRepository.findById(id).orElse(null);
    }

    // Update Patient
    public String updatePatient(Patient patient){
        patientRepository.save(patient);
        return "Patient Updated Successfully";
    }

    // Delete Patient
    public String deletePatient(int id){
        patientRepository.deleteById(id);
        return "Patient Deleted Successfully";
    }
    // Add Appointment
    public String addAppointment(Appointment appointment){
        appointmentRepository.save(appointment);
        return "Appointment Added Successfully";
    }

    // View All Appointments
    public List<Appointment> getAllAppointment(){
        return appointmentRepository.findAll();
    }

    // Search Appointment
    public Appointment searchAppointment(int appointmentNo){
        return appointmentRepository.findById(appointmentNo).orElse(null);
    }

    // Update Appointment
    public String updateAppointment(Appointment appointment){
        appointmentRepository.save(appointment);
        return "Appointment Updated Successfully";
    }

    // Delete Appointment
    public String deleteAppointment(int appointmentNo){
        appointmentRepository.deleteById(appointmentNo);
        return "Appointment Deleted Successfully";
    }

}
