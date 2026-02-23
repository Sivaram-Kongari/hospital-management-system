package com.springboot.hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private LocalDate appointmentDate;
	private LocalTime appointmentTime;
	private String status; // BOOKED, COMPLETED, CANCELLED

	@ManyToOne
	@JoinColumn(name = "patientId")
	private Patient patient;

	@ManyToOne
	@JoinColumn(name = "doctorId")
	private Doctor doctor;
}
