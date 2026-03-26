package com.magic.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.magic.domain.Feedback;
import com.magic.domain.Payment;
import com.magic.domain.User;
import com.magic.repository.FeedbackRepository;
import com.magic.repository.PaymentRepository;
import com.magic.repository.Userrepository;
import com.magic.service.PaymentService;
import com.stripe.param.checkout.SessionCreateParams;

import jakarta.servlet.http.HttpSession;

import com.stripe.model.checkout.Session;

@Controller
public class PaymentController {

	@Autowired
	private Userrepository userRepository;

	@Autowired
	private PaymentRepository paymentRepository;

	@Autowired
	private PaymentService paymentService;
   
	 @Autowired
	    private FeedbackRepository feedbackRepository;
	/*
	 * @GetMapping("/subscription") public String showSubscriptionPage(Model model)
	 * { return "subscription"; }
	 */

	 @GetMapping("/subscription")
	 public String showSubscription(Model model, HttpSession session) {

	     User user = (User) session.getAttribute("user");

	     if (user == null) {
	         return "redirect:/login";
	     }

	     model.addAttribute("role", user.getRole());
	     model.addAttribute("name", user.getName());
	     model.addAttribute("email", user.getEmail());
	     model.addAttribute("mnum", user.getMnum());

	     // ✅ Fetch only APPROVED testimonials
			/*
			 * List<Feedback> approvedTestimonials =
			 * feedbackRepository.findByFormTypeIgnoreCaseAndStatusOrderByIdDesc(
			 * "feedback", Feedback.FeedbackStatus.APPROVED );
			 * 
			 * System.out.println("Approved testimonials count: " +
			 * approvedTestimonials.size());
			 * 
			 * model.addAttribute("testimonials", approvedTestimonials);
			 */

	     return "subscription";
	 }

	@GetMapping("/Modelsub")
	public String showModelSubPage() {
		return "Modelsub"; // file name without .html
	}

	
	@PostMapping("/saveDetails")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> saveDetails(
	        @RequestBody Payment payment,
	        HttpSession session) {

	    Map<String, Object> response = new HashMap<>();

	    try {

	        User user = (User) session.getAttribute("user");

	        if (user == null) {
	            throw new RuntimeException("User not logged in");
	        }

	        String role = user.getRole();
	        String plan = payment.getPlanType();

	        Long amount = 0L;

	        // 🔥 FREE PLAN LOGIC
	        if ("free".equalsIgnoreCase(plan)) {

	            payment.setUser(user);
	            payment.setRole(role);
	            payment.setName(user.getName());
	            payment.setEmail(user.getEmail());
	            payment.setMobile(user.getMnum());

	            payment.setAmount(0L);
	            payment.setPaymentMethod("FREE");

	            payment.setStatus("SUCCESS");
	            payment.setPlanStatus("ACTIVE");
	            payment.setUsedCount(0);
	            payment.setUsageLimit(2);   // ✅ FREE LIMIT
	            payment.setExpiryDate(null);

	            Payment savedPayment = paymentRepository.save(payment);

	            response.put("success", true);
	            response.put("paymentId", savedPayment.getId());

	            return ResponseEntity.ok(response);
	        }

	        // 🔵 PAID PLAN LOGIC

	        if ("buyer".equalsIgnoreCase(role)) {

	            if ("basic".equalsIgnoreCase(plan)) amount = 699L;
	            else if ("pro".equalsIgnoreCase(plan)) amount = 949L;

	        } else if ("agent".equalsIgnoreCase(role)) {

	            if ("basic".equalsIgnoreCase(plan)) amount = 1299L;
	            else if ("pro".equalsIgnoreCase(plan)) amount = 1799L;

	        } else if ("builder".equalsIgnoreCase(role)) {

	            if ("basic".equalsIgnoreCase(plan)) amount = 1999L;
	            else if ("pro".equalsIgnoreCase(plan)) amount = 2499L;

	        } else {
	            throw new IllegalArgumentException("Invalid Plan Selected");
	        }

	        payment.setAmount(amount);
	        payment.setRole(role);
	        payment.setUser(user);
	        payment.setName(user.getName());
	        payment.setEmail(user.getEmail());
	        payment.setMobile(user.getMnum());

	        payment.setStatus("PENDING");
	        payment.setPlanStatus("PENDING");
	        payment.setUsedCount(0);
	        payment.setPaymentMethod("NOT_SELECTED");

	        Payment savedPayment = paymentRepository.save(payment);

	        response.put("success", true);
	        response.put("paymentId", savedPayment.getId());
	        response.put("amount", amount);

	        return ResponseEntity.ok(response);

	    } catch (Exception e) {

	        response.put("success", false);
	        response.put("message", e.getMessage());

	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	    }
	}

	@GetMapping("/payment")
	public String showPaymentPage(@RequestParam("paymentId") Long paymentId, Model model) {

		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new IllegalArgumentException("Payment not found"));

		model.addAttribute("paymentId", paymentId);
		model.addAttribute("plan", payment.getPlanType());
		model.addAttribute("amount", payment.getAmount());

		return "payment";
	}

	@PostMapping("/create-checkout-session")
	@ResponseBody
	public Map<String, String> createCheckoutSession(@RequestBody Map<String, Object> data) throws Exception {

		Long paymentId = data.get("paymentId") != null ? Long.parseLong(data.get("paymentId").toString()) : null;

		String paymentMethod = (String) data.get("paymentMethod");

		if (paymentId == null) {
			throw new IllegalArgumentException("Payment ID is required");
		}

		// 🔹 Fetch existing payment record
		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new IllegalArgumentException("Payment not found"));

		// 🔹 Update payment method
		payment.setPaymentMethod(paymentMethod);
		paymentRepository.save(payment);

		// 🔹 Get plan and amount from DB
		Long amount = payment.getAmount();
		String plan = payment.getPlanType();

		if (amount == null || amount <= 0) {
			throw new IllegalArgumentException("Invalid payment amount");
		}

		// 🔹 Create Stripe session
		SessionCreateParams params = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
				.setSuccessUrl("http://localhost:8085/payment-success?session_id={CHECKOUT_SESSION_ID}")
				.setCancelUrl("http://localhost:8085/payment-cancel")
				.addPaymentMethodType(
						SessionCreateParams.PaymentMethodType.CARD)
				.addLineItem(
						SessionCreateParams.LineItem.builder().setQuantity(1L)
								.setPriceData(
										SessionCreateParams.LineItem.PriceData.builder().setCurrency("inr")
												.setUnitAmount(amount * 100) // Stripe needs paisa
												.setProductData(SessionCreateParams.LineItem.PriceData.ProductData
														.builder().setName(plan + " Plan").build())
												.build())
								.build())
				.build();

		Session session = Session.create(params);

		// 🔹 Save Stripe session ID
		payment.setStripeSessionId(session.getId());
		paymentRepository.save(payment);

		Map<String, String> response = new HashMap<>();
		response.put("url", session.getUrl());

		return response;
	}

	

	@GetMapping("/payment-success")
	public String paymentSuccess(@RequestParam("session_id") String sessionId) {

		Payment payment = paymentService.findByStripeSessionId(sessionId).orElse(null);

		if (payment != null) {

			payment.setPaymentMethod("CARD");

			paymentService.activatePlan(payment);
		}

		return "login";
	}

	@GetMapping("/payment-cancel")
	public String paymentCancel(@RequestParam("session_id") String sessionId) {

		Payment payment = paymentRepository.findByStripeSessionId(sessionId);

		if (payment != null) {
			payment.setStatus("FAILED");
			paymentRepository.save(payment);
		}

		return "payment";
	}

	@PostMapping("/upi-payment-success")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> upiPaymentSuccess(@RequestBody Map<String, Object> data) {

		Map<String, Object> response = new HashMap<>();

		try {

			Long paymentId = Long.parseLong(data.get("paymentId").toString());

			Payment payment = paymentRepository.findById(paymentId)
					.orElseThrow(() -> new IllegalArgumentException("Payment not found"));

			payment.setPaymentMethod("UPI");

			paymentService.activatePlan(payment);

			response.put("status", "success");
			return ResponseEntity.ok(response);

		} catch (Exception e) {

			response.put("status", "failed");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}
   
	
}
