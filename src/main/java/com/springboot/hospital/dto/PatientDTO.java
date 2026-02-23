package com.springboot.hospital.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientDTO {

	@NotBlank(message = "Name should not be empty")
	private String name;

	@Min(value = 18, message = "Age must be greater than 18")
	private int age;

	@NotBlank(message = "Gender is required")
	private String gender;

	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
	private String phone;

	@NotBlank(message = "Address is required")
	private String address;
}
