package com.magic.controller;

import com.magic.DTO.ContactForm;
import com.magic.DTO.FeedbackForm;
import com.magic.domain.Feedback;
import com.magic.repository.FeedbackRepository;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FeedbackController {

    private final FeedbackRepository feedbackRepository;

    public FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @GetMapping("/feedback")
    public String showFeedbackPage(Model model) {
        
        if (!model.containsAttribute("feedbackForm")) {
            model.addAttribute("feedbackForm", new FeedbackForm());
        }
        return "feedback"; 
    }
   
    @PostMapping("/feedback")
    public String submitFeedback(
            @Validated @ModelAttribute("feedbackForm") FeedbackForm feedbackForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes
    ) {

        if (bindingResult.hasErrors()) {

            redirectAttributes.addFlashAttribute(
                "org.springframework.validation.BindingResult.feedbackForm",
                bindingResult
            );
            redirectAttributes.addFlashAttribute("feedbackForm", feedbackForm);

            return "redirect:/feedback";
        }

        Feedback feedback = new Feedback();
        feedback.setName(feedbackForm.getName());
        feedback.setEmail(feedbackForm.getEmail());
        feedback.setCategory(feedbackForm.getCategory());
        feedback.setMessage(feedbackForm.getMessage());

        // 🔥 VERY IMPORTANT
        feedback.setFormType("FEEDBACK");

        feedbackRepository.save(feedback);

        redirectAttributes.addFlashAttribute(
            "success",
            "Thanks! Your feedback has been submitted."
        );

        return "redirect:/feedback";
    }
    @GetMapping("/reportissue")
    public String reportIssuePage(Model model) {
        if (!model.containsAttribute("feedbackForm")) {
            FeedbackForm form = new FeedbackForm();
            form.setFormType("ISSUE");  // identify as issue
            model.addAttribute("feedbackForm", form);
        }
        return "reportissue";
    }
    
    @PostMapping("/reportissue")
    public String submitIssue(
            @Validated @ModelAttribute("feedbackForm") FeedbackForm form,
            BindingResult br,
            RedirectAttributes ra
    ) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.feedbackForm", br);
            ra.addFlashAttribute("feedbackForm", form);
            return "redirect:/reportissue";
        }

        Feedback fb = new Feedback();
        fb.setFormType("ISSUE");  // important
        fb.setName(form.getName());
        fb.setEmail(form.getEmail());
        fb.setCategory(form.getCategory());  // issue type stored here
        fb.setMessage(form.getMessage());

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Your issue has been reported successfully.");
        return "redirect:/reportissue";
    }
    
   
    
    @GetMapping("/contactus")
    public String contactPage(Model model) {
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contactus";
    }

    @PostMapping("/contactus")
    public String submitContact(
            @Validated @ModelAttribute("contactForm") ContactForm form,
            BindingResult br,
            RedirectAttributes ra
    ) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.contactForm", br);
            ra.addFlashAttribute("contactForm", form);
            return "redirect:/contactus";
        }

        Feedback fb = new Feedback();
        fb.setFormType("CONTACT");
        fb.setName(form.getName());
        fb.setEmail(form.getEmail());
        fb.setSubject(form.getSubject());
        fb.setCon_message(form.getCon_message());
        fb.setConStatus(Feedback.ContactStatus.PENDING);

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Thank you! We will contact you soon.");
        return "redirect:/contactus";
    }
    
    @GetMapping("/salesenquiry")
    public String salesEnquiryPage(Model model) {
        if (!model.containsAttribute("feedbackForm")) {
            FeedbackForm form = new FeedbackForm();
            form.setFormType("SALES");
            model.addAttribute("feedbackForm", form);
        }
        return "salesenquiry";
    }

  
    
    @PostMapping("/salesenquiry")
    public String submitSalesEnquiry(
            @Validated @ModelAttribute("feedbackForm") FeedbackForm form,
            BindingResult br,
            RedirectAttributes ra
    ) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.feedbackForm", br);
            ra.addFlashAttribute("feedbackForm", form);
            return "redirect:/salesenquiry";
        }

        Feedback fb = new Feedback();
        fb.setFormType("SALES");   // identify as sales enquiry
        fb.setName(form.getName());
        fb.setEmail(form.getEmail());
        fb.setCategory(form.getCategory()); // subject/product type
        fb.setMessage(form.getMessage());

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Thank you! Our sales team will contact you soon.");
        return "redirect:/salesenquiry";
    }
    
    @GetMapping("/loan-guide")
    public String loanGuidePage(Model model) {
        if (!model.containsAttribute("feedbackForm")) {
            FeedbackForm form = new FeedbackForm();
            form.setFormType("LOAN_GUIDE");
            model.addAttribute("feedbackForm", form);
        }
        return "loan-guide"; // templates/loan-guide.html
    }
    @PostMapping("/loan-guide")
    public String submitLoanGuide(
            @Validated @ModelAttribute("feedbackForm") FeedbackForm form,
            BindingResult br,
            RedirectAttributes ra
    ) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.feedbackForm", br);
            ra.addFlashAttribute("feedbackForm", form);
            return "redirect:/loan-guide";
        }

        Feedback fb = new Feedback();
        fb.setFormType("LOAN_GUIDE");
        fb.setName(form.getName());
        fb.setEmail(form.getEmail());
        fb.setCategory(form.getCategory()); // subject / loan type
        fb.setMessage(form.getMessage());   // message / details

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Thanks! Our loan expert will contact you soon.");
        return "redirect:/loan-guide";
    }
  
    
    @GetMapping("/loan-against-property")
    public String loanAgainstProperty(Model model) {

        if (!model.containsAttribute("feedbackForm")) {
            FeedbackForm form = new FeedbackForm();
            form.setFormType("LOAN_AGAINST_PROPERTY");
            model.addAttribute("feedbackForm", form);
        }

        return "loan-against-property"; // templates/loan-against-property.html
    }
    
    @PostMapping("/loan-against-property")
    public String submitLoanAgainstProperty(
            @Validated @ModelAttribute("feedbackForm") FeedbackForm form,
            BindingResult br,
            RedirectAttributes ra
    ) {

        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.feedbackForm", br);
            ra.addFlashAttribute("feedbackForm", form);
            return "redirect:/loan-against-property";
        }

        Feedback fb = new Feedback();
        fb.setFormType("LOAN_AGAINST_PROPERTY");
        fb.setName(form.getName());
        fb.setEmail(form.getEmail());
        fb.setCategory(form.getCategory());  // loan type / city etc
        fb.setMessage(form.getMessage());    // additional details

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Request submitted successfully! Our expert will contact you.");
        return "redirect:/loan-against-property";
    }
    
    @GetMapping("/top-up-loan")
    public String topupLoanPage(Model model) {
        if (!model.containsAttribute("feedbackForm")) {
            FeedbackForm form = new FeedbackForm();
            form.setFormType("TOPUP_LOAN");
            model.addAttribute("feedbackForm", form);
        }
        return "top-up-loan"; // templates/top-up-loan.html
    }

    @PostMapping("/top-up-loan")
    public String submitTopupLoan(
            @ModelAttribute("feedbackForm") FeedbackForm form,
            RedirectAttributes ra
    ) {
        Feedback fb = new Feedback();
        fb.setFormType("TOPUP_LOAN");
        fb.setName("TOPUP_LEAD");   // because form me name/email nahi hai
        fb.setEmail("NA");
        fb.setCategory(form.getCategory());
        fb.setMessage(form.getMessage());

        feedbackRepository.save(fb);

        ra.addFlashAttribute("success", "Top-up enquiry submitted successfully!");
        return "redirect:/top-up-loan";
    }

    
    

    
    
    
    
}
