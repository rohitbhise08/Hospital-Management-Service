package com.tatastrive.HospitalManagementSystem.repoository;

import com.tatastrive.HospitalManagementSystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment , Integer> {
}
