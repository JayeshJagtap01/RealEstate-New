package com.magic.controller;

import java.security.Principal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import com.magic.DTO.ForgotPassword;
import com.magic.DTO.ResetPassword;
import com.magic.Security.jwtutil;
import com.magic.domain.Admin;
import com.magic.domain.Property;
import com.magic.domain.User;
import com.magic.repository.Agentrepository;
import com.magic.repository.Userrepository;
import com.magic.service.Agentservice;
import com.magic.service.OtpService;
import com.magic.service.Userservice;

import jakarta.servlet.http.HttpSession;

@Controller

public class Usercontroller {
	
	 @Autowired
	 private Agentrepository repo;
	 
	

    @Autowired
    private Userservice service;
    
    @Autowired
    private OtpService otpService;
    
    @Autowired
    private Userrepository userRepository; 

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

  
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user,
                           Model model,
                           HttpSession session) {

        user.setRole(user.getRole().toUpperCase());

        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {

            // 🔁 Reactivation logic
            if (!existingUser.isActive() && existingUser.getTempBlocked()) {

                existingUser.setActive(true);
                existingUser.setTempBlocked(false);
                existingUser.setPassword(user.getPassword());

                // Optional: Role update karaycha asel tar uncomment kara
                existingUser.setRole(user.getRole().toUpperCase());

                service.save(existingUser);

                session.setAttribute("user", existingUser);
                return "redirect:/";
            }

            model.addAttribute("error", "Email already registered. Please login.");
            return "signup";
        }

        user.setActive(true);
        user.setTempBlocked(false);

        service.save(user);

        // OTP flow same theva
        session.setAttribute("signupEmail", user.getEmail());
        otpService.sendOtp(user.getEmail());

        return "redirect:/verify-otp";
    }
   

    
    

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

   
    
    @PostMapping("/login")
    public String login(@ModelAttribute("user") User user,Model model,HttpSession session) {

        String role = user.getRole().toUpperCase();

        User loggedInUser = service.login(user.getMnum(),user.getPassword(),role);

        if (loggedInUser != null) {

            // TEMP BLOCK CHECK
            if (!loggedInUser.isActive() &&
                loggedInUser.getTempBlocked()) {

                model.addAttribute("error",
                    "Your account is temporarily blocked. Please sign up again to reactivate.");
                return "login";
            }

            session.setAttribute("user", loggedInUser);

            return "redirect:/";
        }
        else {
            model.addAttribute("error",
                    "Invalid Mobile, Password or Role!");
            return "login";
        }
    }

    
    @GetMapping("/logout")
    public String Userlogout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
 
    @GetMapping("/forgot-password")
    public String forgotPasswordPage(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("email", principal.getName());
        }
        return "forgot-password";
    }


    @PostMapping("/forgot-password")
    public String forgotPassword(ForgotPassword dto, RedirectAttributes redirectAttributes) {

        String result = service.forgotPassword(dto);

        redirectAttributes.addFlashAttribute("success", result);

        return "redirect:/forgot-password";
    }

    
    
    @GetMapping("/reset-password")
    public String resetPasswordPage(@RequestParam("token") String token, Model model) {
        model.addAttribute("token", token);
        return "reset-password"; 
    }

    

    @PostMapping("/reset-password")
    public String resetPassword(
            @ModelAttribute("resetPassword") ResetPassword dto,
            Model model) {

        
        System.out.println("Token: " + dto.getToken());
        System.out.println("New Password: " + dto.getNewPassword());

        String result = service.resetPassword(dto);

        if ("Password reset successful!".equals(result)) {
            model.addAttribute("message", result);
            return "login";
        }

        model.addAttribute("error", result);
        model.addAttribute("token", dto.getToken());

        return "reset-password";
    }
    
    @GetMapping("/emicalculator")
    public String showEmicalculatorpage(Model model) {
        return "emicalculator";
    }
    
    
    @GetMapping("/verify-otp")
    public String verifyOtpPage() { 
        return "verify-otp"; 
    }
    
    
    
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam("otp") String otp,
                            RedirectAttributes redirectAttributes,
                            HttpSession session) {
    	
        String email = (String) session.getAttribute("signupEmail");

        if (email == null) {
            redirectAttributes.addFlashAttribute("error", "Session expired.");
            return "redirect:/signup";
        }

        String result = otpService.verifyOtp(email, otp);

        if (result.contains("Verified")) {
            User user = userRepository.findByEmail(email);
            user.setActive(true);
            userRepository.save(user);

            session.removeAttribute("signupEmail");

            return "redirect:/login";
        }

        redirectAttributes.addFlashAttribute("error", result);
        return "redirect:/verify-otp";
    }


    @GetMapping("/researchinsights")
    public String showResearchinsights(Model model) {
        return "researchinsights";
    }
    
    

    @GetMapping("/ratestrends")
    public String showRatestrends(Model model){
        return "ratestrends";
    }
    

    @GetMapping("/investmenthotspot")
    public String showInvestmenthotspot(Model model){
        return "investmenthotspot";
    }
    
    @GetMapping("/chatbot")
    public String showChatbot(Model model){
        return "chatbot";
    }
    
    //
   
    @GetMapping("/reject-reason-page/{propertyId}")
    public String showRejectReasonByProperty(@PathVariable Long propertyId,
                                             Model model,
                                             HttpSession session) {

        User loggedUser = (User) session.getAttribute("user");
        if (loggedUser == null) {
            return "redirect:/login";
        }

        Property property = repo.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        model.addAttribute("property", property);

        return "reject_reason";
    }

	/*
	 * @GetMapping("/") public String home(Model model) { Admin admin =
	 * adminRepo.findById(1L).orElse(null); model.addAttribute("admin", admin);
	 * return "index"; }
	 */
    //
    
    @GetMapping("/sqft-sqm")
    public String sqftToSqm() {
        return "sqft-sqm";
    }

    @GetMapping("/sqm-sqf")
    public String sqmToSqf() {
        return "sqm-sqf";
    }

    @GetMapping("/hectare-acre")
    public String hectareToAcre() {
        return "hectare-acre";
    }

    @GetMapping("/sqft-sqy")
    public String sqftToSqy() {
        return "sqft-sqy";
    }
    
    @GetMapping("/acre-sqft")
    public String acreToSqft() {
        return "acre-sqft";   // acre-sqft.html
    }

    @GetMapping("/cent-sqft")
    public String centToSqft() {
        return "cent-sqft";   // cent-sqft.html
    }

    @GetMapping("/sqft-gaj")
    public String sqftToGaj() {
        return "sqft-gaj";   // sqft-gaj.html
    }

    @GetMapping("/acre-sqm")
    public String acreToSqm() {
        return "acre-sqm";   // acre-sqm.html
    }

    @GetMapping("/hectare-bigha")
    public String hectareToBigha() {
        return "hectare-bigha";   // hectare-bigha.html
    }

    @GetMapping("/acre-bigha")
    public String acreToBigha() {
        return "acre-bigha";   // acre-bigha.html
    }

}

