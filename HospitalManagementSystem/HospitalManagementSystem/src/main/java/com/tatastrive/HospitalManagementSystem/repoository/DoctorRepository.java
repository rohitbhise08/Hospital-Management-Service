package com.tatastrive.HospitalManagementSystem.repoository;


import com.tatastrive.HospitalManagementSystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
}
