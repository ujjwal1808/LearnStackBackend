package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lms.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{
	
	Payment findByOrderId(String id);
	
	@Query("select sum(p.amount) from Payment p where p.paymentStatus = com.lms.entities.PaymentStatus.SUCCESS")
	Long sumByAmount();
	
}
