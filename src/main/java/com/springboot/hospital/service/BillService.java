package com.springboot.hospital.service;

import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.springboot.hospital.dto.BillDTO;
import com.springboot.hospital.exception.BusinessException;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.model.Appointment;
import com.springboot.hospital.model.Bill;
import com.springboot.hospital.repo.AppointmentRepo;
import com.springboot.hospital.repo.BillRepo;

@Component
public class BillService {

	@Autowired
	private BillRepo billRepo;

	@Autowired
	private AppointmentRepo appointmentRepo;

	public BillDTO generateBill(BillDTO billDTO) {

		Appointment appointment = appointmentRepo.findById(billDTO.getAppointmentId())
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

		if(!appointment.getStatus().equals("COMPLETED")) {

			throw new BusinessException("Bill can be generated only for COMPLETED appointment");
		}

		if(billRepo.findByAppointmentId(appointment.getId()).isPresent()) {

			throw new BusinessException("Bill already generated for this appointment");
		}

		double totalAmount = billDTO.getConsultationFee() + billDTO.getMedicineFee();

		Bill bill = new Bill();
		bill.setAppointment(appointment);
		bill.setConsultationFee(billDTO.getConsultationFee());
		bill.setMedicineFee(billDTO.getMedicineFee());
		bill.setTotalAmount(totalAmount);
		bill.setBillDate(LocalDate.now());

		Bill save = billRepo.save(bill);

		BillDTO response = new BillDTO();

		response.setAppointmentId(appointment.getId());
		response.setConsultationFee(save.getConsultationFee());
		response.setMedicineFee(save.getMedicineFee());
		response.setTotalAmount(save.getTotalAmount());
		response.setBillDate(save.getBillDate());
		
		return response;
	}
}
