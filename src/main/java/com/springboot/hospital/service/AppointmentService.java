package com.springboot.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.springboot.hospital.dto.AppointmentDTO;
import com.springboot.hospital.exception.BusinessException;
import com.springboot.hospital.exception.DoctorNotFoundException;
import com.springboot.hospital.exception.PatientNotFoundException;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.model.Appointment;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.repo.AppointmentRepo;
import com.springboot.hospital.repo.DoctorRepo;
import com.springboot.hospital.repo.PatientRepo;

@Component
public class AppointmentService {

	@Autowired
	private AppointmentRepo appointmentRepo;

	@Autowired
	private DoctorRepo doctorRepo;

	@Autowired
	private PatientRepo patientRepo;

	public AppointmentDTO bookAppointment(AppointmentDTO appointmentDTO) {

		Patient patient = patientRepo.findById(appointmentDTO.getPatientId())
				.orElseThrow(() -> new PatientNotFoundException("Patient not found"));

		Doctor doctor = doctorRepo.findById(appointmentDTO.getDoctorId())
				.orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));

		boolean present = appointmentRepo.findByDoctorIdAndAppointmentDateAndAppointmentTime
				(doctor.getId(), appointmentDTO.getAppointmentDate(), appointmentDTO.getAppointmentTime()).isPresent();

		if(present) {

			throw new BusinessException("Doctor already booked at this time");
		}

		Appointment ap = new Appointment();
		ap.setPatient(patient);
		ap.setDoctor(doctor);
		ap.setAppointmentDate(appointmentDTO.getAppointmentDate());
		ap.setAppointmentTime(appointmentDTO.getAppointmentTime());
		ap.setStatus("BOOKED");

		Appointment save = appointmentRepo.save(ap);

		AppointmentDTO res = new AppointmentDTO();
		res.setPatientId(patient.getId());
		res.setDoctorId(doctor.getId());
		res.setAppointmentDate(save.getAppointmentDate());
		res.setAppointmentTime(save.getAppointmentTime());
		res.setStatus(save.getStatus());

		return res;
	}
	public AppointmentDTO completeAppointment(Long id) {

		Appointment appointment = appointmentRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

		if(!appointment.getStatus().equals("BOOKED")) {

			throw new BusinessException("Only BOOKED appointments can be completed");
		}


		appointment.setStatus("COMPLETED");
		Appointment save = appointmentRepo.save(appointment);

		AppointmentDTO appointmentDTO = new AppointmentDTO();
		appointmentDTO.setPatientId(save.getPatient().getId());
		appointmentDTO.setDoctorId(save.getDoctor().getId());
		appointmentDTO.setAppointmentDate(save.getAppointmentDate());
		appointmentDTO.setAppointmentTime(save.getAppointmentTime());
		appointmentDTO.setStatus(save.getStatus());

		return appointmentDTO;
	}
	public AppointmentDTO cancelAppointment(Long id) {

		Appointment appointment = appointmentRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

		if(appointment.getStatus().equals("COMPLETED")) {

			throw new BusinessException("Completed appointment cannot be cancelled");
		}

		appointment.setStatus("CANCELLED");

		Appointment save = appointmentRepo.save(appointment);

		AppointmentDTO appointmentDTO = new AppointmentDTO();

		appointmentDTO.setPatientId(save.getPatient().getId());
		appointmentDTO.setDoctorId(save.getDoctor().getId());
		appointmentDTO.setAppointmentDate(save.getAppointmentDate());
		appointmentDTO.setAppointmentTime(save.getAppointmentTime());
		appointmentDTO.setStatus(save.getStatus());

		return appointmentDTO;
	}
}