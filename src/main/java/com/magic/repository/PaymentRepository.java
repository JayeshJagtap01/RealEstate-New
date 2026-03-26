package com.magic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.magic.domain.LoanApplication.Status;
import com.magic.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	Payment findByStripeSessionId(String stripeSessionId);

	Payment findTopByEmailOrderByIdDesc(String customerEmail);

	List<Payment> findAllByOrderByCreatedAtAsc();
	
	 // ✅ ADD THIS FOR LISTING
    List<Payment> findAllByOrderByIdAsc();

    // ✅ Optional (for count cards)

    long countByStatus(Status approved);

    long countByStatus(String status);

	/* Payment findTopByEmailOrderByIdDesc(String email); */
 // ✅ ADD THIS
    long countByPlanType(String planType);
    
    List<Payment> findByStatusOrderByIdAsc(String status);

	List<Payment> findByPlanTypeOrderByIdAsc(String upperCase);
}
