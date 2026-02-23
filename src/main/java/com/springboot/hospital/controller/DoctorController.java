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
import com.springboot.hospital.dto.DoctorDTO;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.service.DoctorService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	@PostMapping("/addDoctor")
	public Doctor saveToDoctor(@RequestBody @Valid DoctorDTO doctorDTO) {

		Doctor toDoctor = doctorService.addToDoctor(doctorDTO);
		return toDoctor;
	}
	@PutMapping("/updateById/{id}")
	public Doctor modifyDoctor(@PathVariable Long id, @RequestBody @Valid DoctorDTO doctorDTO) {

		Doctor updateDoctor = doctorService.updateDoctor(id, doctorDTO);
		return updateDoctor;
	}
	@DeleteMapping("/deleteById/{id}")
	public void remove(@PathVariable Long id) {

		doctorService.delete(id);
	}
	@GetMapping("/getDoctorById/{id}")
	public Doctor fetchById(@PathVariable Long id) {

		Doctor byId = doctorService.getById(id);
		return byId;
	}

	// Pagination & Sorting
	@GetMapping("/getDoctors")
	public Page<Doctor> fetchDoctor(
			@RequestParam int pageNumber, 
			@RequestParam int pageSize, 
			@RequestParam String sortBy, 
			@RequestParam String direction) {

		Page<Doctor> doctor = doctorService.getDoctor(pageNumber, pageSize, sortBy, direction);
		return doctor;
	}
}