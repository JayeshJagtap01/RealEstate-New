package com.magic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.magic.DTO.Contact;
import com.magic.domain.Projectcontact;
import com.magic.repository.ProjectconRepository;

@Controller
public class ContactController {

    @Autowired
    private ProjectconRepository projectconRepository;

    @PostMapping("/saveContact")
    public String saveContact(@ModelAttribute Contact dto) {

        Projectcontact entity = new Projectcontact();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setMobile(dto.getMobile());
        entity.setInterest(dto.getInterest());

        projectconRepository.save(entity);

        return "redirect:/"; // ✅ homepage
    }
}