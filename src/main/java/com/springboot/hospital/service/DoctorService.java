package com.springboot.hospital.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import com.springboot.hospital.dto.DoctorDTO;
import com.springboot.hospital.exception.DoctorNotFoundException;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.repo.DoctorRepo;

@Component
public class DoctorService {

	@Autowired
	private DoctorRepo doctorRepo;

	@Autowired
	private ModelMapper modelMapper;

	public Doctor addToDoctor(DoctorDTO doctorDTO) {

		Doctor doctor = modelMapper.map(doctorDTO, Doctor.class);
		Doctor save = doctorRepo.save(doctor);
		return save;
	}
	public Doctor updateDoctor(Long id, DoctorDTO doctorDTO) {

		Doctor doctor = doctorRepo.findById(id)
				.orElseThrow(() -> new DoctorNotFoundException("Doctor not found with the given id : "+id));
		modelMapper.map(doctorDTO, doctor);
		Doctor save = doctorRepo.save(doctor);
		return save;		
	}
	public void delete(Long id) {

		Doctor doctor = doctorRepo.findById(id)
				.orElseThrow(() -> new DoctorNotFoundException("Doctor not found with the given id : "+id));
		doctorRepo.delete(doctor);
	}
	public Doctor getById(Long id) {

		Doctor getId = doctorRepo.findById(id)
				.orElseThrow(() -> new DoctorNotFoundException("Doctor not found with the given id : "+id));
		return getId;
	}

	//Pagination & Sorting
	public Page<Doctor> getDoctor(int pageNumber, int pageSize, String sortBy, String direction) {

		Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Doctor> all = doctorRepo.findAll(pageable);
		return all;
	}
}