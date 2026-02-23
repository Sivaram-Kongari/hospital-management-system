package com.springboot.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorDTO {

	@NotBlank(message = "Doctor name is required")
	private String name;

	@NotBlank(message = "Specialization is required")
	private String specialization;

	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
	private String phone;
}
