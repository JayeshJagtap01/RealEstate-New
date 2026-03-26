package com.magic.controller;

import com.magic.domain.LoanApplication;

import com.magic.domain.offers;
import com.magic.repository.LoanApplicationRepository;
import com.magic.service.offer_Service;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class HomeloanController {

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;

    @Autowired
    private offer_Service offerService; // Service to fetch relevant bank offers

    // 1️⃣ Show the Home Loan form
    @GetMapping("/homeloan")
    public String showHomeLoanForm(Model model) {
        if (!model.containsAttribute("loanApplication")) {
            model.addAttribute("loanApplication", new LoanApplication());
        }
        return "homeloan"; // Thymeleaf template for the form
    }

    // 2️⃣ Handle form submission and show offers
    @PostMapping("/homeloan/apply")
    public String submitHomeLoanForm(
            @Valid @ModelAttribute("loanApplication") LoanApplication loanApplication,
            BindingResult bindingResult,
            Model model
    ) {
        // 2a. Check for validation errors
        if (bindingResult.hasErrors()) {
            return "homeloan";
        }

        // 2b. Extra validation: mobile number must be 10 digits
        if (loanApplication.getMobileNumber() == null ||
            loanApplication.getMobileNumber().length() != 10) {
            bindingResult.rejectValue("mobileNumber", "error.mobileNumber", "Mobile number must be 10 digits");
            return "homeloan";
        }

        // 2c. Save the application
        LoanApplication savedApplication = loanApplicationRepository.save(loanApplication);

        // 2d. Fetch offers based on loan amount, city, etc.
        List<offers> offers = offerService.getOffersForLoan(
                savedApplication.getLoanAmount(),
                savedApplication.getCity()
        );

        // 2e. Pass data to the Thymeleaf offers page
        model.addAttribute("loanApplication", savedApplication);
        model.addAttribute("offers", offers);

        return "bank_offers"; // Thymeleaf template showing offers
    }

    // 3️⃣ Optional: direct mapping for offers page (if user visits manually)
	/*
	 * @GetMapping("/homeloan/offers") public String showOffersPage(Model model) {
	 * List<offers> offers = bankOfferService.getActiveOffers();
	 * model.addAttribute("offers", offers); return "bank_offers"; }
	 */
}