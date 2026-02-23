package com.springboot.hospital.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.hospital.model.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {

}
