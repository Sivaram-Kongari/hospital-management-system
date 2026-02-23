package com.springboot.hospital.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.hospital.model.Bill;

public interface BillRepo extends JpaRepository<Bill, Long> {

	Optional<Bill> findByAppointmentId(Long id);
}