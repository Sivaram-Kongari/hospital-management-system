package com.springboot.hospital.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.hospital.model.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {

}
