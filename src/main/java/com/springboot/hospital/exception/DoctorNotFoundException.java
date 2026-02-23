package com.springboot.hospital.exception;

public class DoctorNotFoundException extends RuntimeException {

	public DoctorNotFoundException(String msg) {
		super(msg);
	}
}
