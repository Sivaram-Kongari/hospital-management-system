package com.springboot.hospital.repo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.hospital.model.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

	Optional<Appointment> findByDoctorIdAndAppointmentDateAndAppointmentTime(Long doctorId, LocalDate date, LocalTime time);

}
