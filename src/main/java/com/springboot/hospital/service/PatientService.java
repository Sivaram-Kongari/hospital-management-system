package com.springboot.hospital.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import com.springboot.hospital.dto.PatientDTO;
import com.springboot.hospital.exception.PatientNotFoundException;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.repo.PatientRepo;

@Component
public class PatientService {

	@Autowired
	private PatientRepo patientRepo;

	@Autowired
	private ModelMapper modelMapper;

	public Patient addToPatient(PatientDTO patientDTO) {

		Patient add = modelMapper.map(patientDTO, Patient.class);
		Patient save = patientRepo.save(add);
		return save;
	}
	public Patient updatePatient(Long id, PatientDTO patientDTO) {

		Patient patient = patientRepo.findById(id)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with the given id : "+id));
		modelMapper.map(patientDTO, patient);
		Patient save = patientRepo.save(patient);
		return save;
	}
	public void delete(Long id) {

		Patient patient = patientRepo.findById(id)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with the given id : "+id));
		patientRepo.delete(patient);
	}
	public Patient getById(Long id) {

		Patient getId = patientRepo.findById(id)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with the given id : "+id));
		return getId;
	}

	//Pagination & Sorting
	public Page<Patient> getPatient(int pageNumber, int pageSize, String sortBy, String direction) {

		Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Patient> all = patientRepo.findAll(pageable);
		return all;
	}
}