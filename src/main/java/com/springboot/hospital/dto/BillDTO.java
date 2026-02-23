package com.springboot.hospital.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BillDTO {

	@NotNull(message = "appointmentId is required")
	private Long appointmentId;

	@Positive(message = "Consultation fee must be positive")
	private double consultationFee;

	@Positive(message = "medicine fee must be positive")
	private double medicineFee;

	private double totalAmount;
	private LocalDate billDate;
}
