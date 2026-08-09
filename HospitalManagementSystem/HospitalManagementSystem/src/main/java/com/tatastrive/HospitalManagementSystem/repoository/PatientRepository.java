package com.tatastrive.HospitalManagementSystem.repoository;

import com.tatastrive.HospitalManagementSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient ,Integer> {
}
