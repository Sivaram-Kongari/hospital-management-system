package com.springboot.hospital.model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Bill {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private double consultationFee;
	private double medicineFee;
	private double totalAmount;
	private LocalDate billDate;

	@OneToOne
	@JoinColumn(name = "appointmentId")
	private Appointment appointment;
}
