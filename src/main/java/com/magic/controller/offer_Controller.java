package com.magic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import com.magic.domain.offers;
import com.magic.service.offer_Service;

@Controller
public class offer_Controller {

    @Autowired
    private offer_Service bankOfferService;

    // user offers page
    @GetMapping("/bank_offers")
    public String showOffers(Model model) {

        List<offers> offers = bankOfferService.getActiveOffers();
        model.addAttribute("offers", offers);

        return "bank_offers";
    }
    
    @PostMapping("/admin/offers/save")
    public String saveOffer(@ModelAttribute offers offer,
                            @RequestParam("logoFile") MultipartFile logoFile) throws IOException {
        // handle file if uploaded
        if (!logoFile.isEmpty()) {
            byte[] logoBytes = logoFile.getBytes();
            String base64Logo = java.util.Base64.getEncoder().encodeToString(logoBytes);
            offer.setBankLogo(base64Logo);
        }

        bankOfferService.saveOffer(offer);
        return "redirect:/admin/loanApplications";
    }


}