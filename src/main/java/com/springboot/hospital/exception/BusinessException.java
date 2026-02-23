package com.springboot.hospital.exception;

public class BusinessException extends RuntimeException {

	public BusinessException(String msg) {
		super(msg);
	}
}