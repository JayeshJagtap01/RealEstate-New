package com.magic.service;

import org.springframework.stereotype.Service;
import com.magic.domain.Payment;
import com.magic.repository.PaymentRepository;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    // Constructor injection
    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Save payment including user info (name, email, mobile, role, planType)
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // Find payment by Stripe session ID
    public Optional<Payment> findByStripeSessionId(String stripeSessionId) {
        return Optional.ofNullable(paymentRepository.findByStripeSessionId(stripeSessionId));
    }

    // Find the latest payment by email
    public Payment findLatestByEmail(String email) {
        return paymentRepository.findTopByEmailOrderByIdDesc(email);
    }
    public void activatePlan(Payment payment) {

        payment.setStatus("SUCCESS");
        payment.setPlanStatus("ACTIVE");
        payment.setUsedCount(0);

        String plan = payment.getPlanType();

        if ("free".equalsIgnoreCase(plan)) {

            payment.setUsageLimit(2);
            payment.setExpiryDate(null);

        } else if ("basic".equalsIgnoreCase(plan)) {

            payment.setUsageLimit(20);
            payment.setExpiryDate(LocalDate.now().plusMonths(3));

        } else if ("pro".equalsIgnoreCase(plan)) {

            payment.setUsageLimit(50);
            payment.setExpiryDate(LocalDate.now().plusMonths(6));
        }
        paymentRepository.save(payment); 
    }
}
