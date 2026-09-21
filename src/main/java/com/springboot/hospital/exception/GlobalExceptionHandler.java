package com.springboot.hospital.exception;

import java.util.HashMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.springboot.hospital.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler{


	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<HashMap<String, String>> handleValidationException(MethodArgumentNotValidException ex) {

		HashMap<String, String> errors = new HashMap<>();

		//		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
		//			errors.put(error.getField(), error.getDefaultMessage());
		//		}


		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		ResponseEntity<HashMap<String, String>> rs = new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);  
		return rs;
	}
	@ExceptionHandler(PatientNotFoundException.class)
	public ResponseEntity<ErrorResponse> handlePatientNotFoundException(PatientNotFoundException exception) {

		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(exception.getMessage());

		ResponseEntity<ErrorResponse> rs = new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
		return rs;
	}
	@ExceptionHandler(DoctorNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleDoctorNotFoundException(DoctorNotFoundException exception) {

		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(exception.getMessage());

		ResponseEntity<ErrorResponse> rs = new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
		return rs;
	}
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException exception) {

		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(exception.getMessage());

		ResponseEntity<ErrorResponse> rs = new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
		return rs;
	}
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException exception) {

		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(exception.getMessage());

		ResponseEntity<ErrorResponse> rs = new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
		return rs;
	}
}