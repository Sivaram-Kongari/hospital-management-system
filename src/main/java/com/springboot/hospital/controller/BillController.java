package com.springboot.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.springboot.hospital.dto.BillDTO;
import com.springboot.hospital.service.BillService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/bills")
public class BillController {

	@Autowired
	private BillService billService;

	@PostMapping
	public BillDTO createBill(@RequestBody @Valid BillDTO billDTO) {

		BillDTO bill2 = billService.generateBill(billDTO);
		return bill2;
	}
}