package com.springboot.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.springboot.hospital.dto.AppointmentDTO;
import com.springboot.hospital.service.AppointmentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;

	@PostMapping("/bookAppointment")
	public AppointmentDTO bookAnAppointment(@RequestBody @Valid AppointmentDTO appointmentDTO) {

		AppointmentDTO bookAppointment = appointmentService.bookAppointment(appointmentDTO);
		return bookAppointment;

	}

	@PutMapping("/complete/{id}")
	public AppointmentDTO completeAppointment(@PathVariable Long id) {

		AppointmentDTO completeAppointment = appointmentService.completeAppointment(id);
		return completeAppointment;
	}
	@PutMapping("/cancel/{id}")
	public AppointmentDTO cancelAppointment(@PathVariable Long id) {

		AppointmentDTO cancelAppointment = appointmentService.cancelAppointment(id);
		return cancelAppointment;
	}
}