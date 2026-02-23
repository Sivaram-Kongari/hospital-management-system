package com.springboot.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.springboot.hospital.dto.PatientDTO;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.service.PatientService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/patient")
public class PatientController {

	@Autowired
	private PatientService patientService;

	@PostMapping("/addPatient")
	public Patient saveToPatient(@RequestBody @Valid PatientDTO patientDTO) {

		Patient toPatient = patientService.addToPatient(patientDTO);
		return toPatient;
	}
	@PutMapping("/updateById/{id}")
	public Patient modifyPatient(@PathVariable Long id, @RequestBody @Valid PatientDTO patientDTO) {

		Patient updatePatient = patientService.updatePatient(id, patientDTO);
		return updatePatient;
	}
	@DeleteMapping("/deleteById/{id}")
	public void remove(@PathVariable Long id) {

		patientService.delete(id);
	}
	@GetMapping("/getPatientById/{id}")
	public Patient fetchById(@PathVariable Long id) {

		Patient byId = patientService.getById(id);
		return byId;
	}

	// Pagination & Sorting
	@GetMapping("/getPatients")
	public Page<Patient> fetchPatient(
			@RequestParam int pageNumber, 
			@RequestParam int pageSize, 
			@RequestParam String sortBy, 
			@RequestParam String direction) {

		Page<Patient> patient = patientService.getPatient(pageNumber, pageSize, sortBy, direction);
		return patient;
	}
}