package com.magic.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.magic.domain.Admin;
import com.magic.domain.Builderproject;
import com.magic.domain.Feedback;
import com.magic.domain.Feedback.FeedbackStatus;
import com.magic.domain.LoanApplication;
import com.magic.domain.Property;
import com.magic.domain.Property.Status;
import com.magic.domain.SubscriptionPlan;
import com.magic.domain.Notification;
import com.magic.domain.Payment;
import com.magic.domain.User;
import com.magic.domain.offers;
import com.magic.repository.AdminRepository;
import com.magic.repository.Agentrepository;
import com.magic.repository.BuilderprojectRepository;
import com.magic.repository.FeedbackRepository;
import com.magic.repository.LoanApplicationRepository;
import com.magic.repository.NotificationRepository;
import com.magic.repository.PaymentRepository;
import com.magic.repository.ProjectconRepository; //for contact now leads
import com.magic.repository.SubscriptionPlanRepository;
import com.magic.service.Adminservice;
import com.magic.service.Agentservice;
import com.magic.service.BuilderprojectService;

import com.magic.repository.Userrepository;


import com.magic.service.NotificationService;
import com.magic.service.Userservice;



@Controller
public class AdminController {
	
	@Autowired
	private Agentservice agentService;


    @Autowired
    private Userservice userService;

    @Autowired
    private Agentservice propertyService;

    @Autowired
    private Adminservice adminService;

    @Autowired
    private Userrepository userRepository;

    @Autowired
    private Agentrepository agentRepository;

    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private BuilderprojectService builderProjectService;
    
    @Autowired
    private BuilderprojectRepository builderprojectrepository;
    
    @Autowired
    private AdminRepository adminRepository;   // add this for reset password in admin profile
	/*
	 * @Autowired private NotificationService notificationService;
	 */
    @Autowired
	private NotificationService notificationService;
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
	private AdminRepository adminRepo;
    
    @Autowired
    private FeedbackRepository feedbackRepository;

	/*
	 * @Autowired private PaymentRepository loanApplicationService;
	 */
    
    @Autowired
    private LoanApplicationRepository loanApplicationRepository; // ✅ correct repository
    
    @Autowired
    private ProjectconRepository projectconRepository; // for contact now leads
    
    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;
    

    // ================= LOGIN =================
    
    @GetMapping("/adminlogin")
    public String showAdminLoginPage() {
        return "adminlogin";
    }

    @PostMapping("/admin/login")
    public String processAdminLogin(@RequestParam String mnum,
                                    @RequestParam String password,
                                    HttpSession session,
                                    Model model) {

        Admin admin = adminService.findByMnum(mnum);

        if (admin == null || !admin.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid mobile number or password!");
            return "adminlogin";
        }

        session.setAttribute("adminLoggedIn", true);
        session.setAttribute("adminRole", admin.getRole());
        session.setAttribute("adminId", admin.getId());
        session.setAttribute("admin", admin); 
        
        model.addAttribute("totalAdmins", adminService.countTotalAdmins());

        return "redirect:/mainDashboard";
    }

    @PostMapping("/admin/save")
    public String saveAdmin(@ModelAttribute("newAdmin") Admin admin, Model model) {

        // New admin default active = true
        admin.setActive(true);
        
        adminService.saveAdmin(admin);
        // Update all admins for dashboard/table

        List<Admin> allAdmins = adminService.getAllAdmins();
        model.addAttribute("adminList", allAdmins);

        long total = allAdmins.size();
        long active = allAdmins.stream().filter(Admin::isActive).count();
        long deactive = total - active;

        model.addAttribute("totalAdmins", total);
        model.addAttribute("activeAdmins", active);
        model.addAttribute("deactiveAdmins", deactive);

        return "admin/propertyTable";
    }

    // ================= DASHBOARD =================

    @GetMapping("/mainDashboard")
    public String mainDashboard(HttpSession session, Model model) {

        Boolean loggedIn = (Boolean) session.getAttribute("adminLoggedIn");
        if (loggedIn == null || !loggedIn) {
            return "redirect:/adminlogin";
        }
        model.addAttribute("users", userService.getRecentUsers());
        model.addAttribute("recentProperties", propertyService.getRecentProperties());
        model.addAttribute("totalAdmins", adminService.countTotalAdmins());
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProperties", agentRepository.count());
        model.addAttribute("totalBuilders", builderProjectService.countAllBuilders());
        
        long sold = propertyService.countBySaleStatus("SOLD");
        long available = propertyService.countBySaleStatus("AVAILABLE");
        long booked = propertyService.countBySaleStatus("BOOKED");

        model.addAttribute("sold", sold);
        model.addAttribute("available", available);
        model.addAttribute("booked", booked);
        
        return "admin/mainDashboard";
    }
    
    @GetMapping("/propertyTable")
    public String admindashboard(HttpSession session, Model model) {
    	
        Boolean loggedIn = (Boolean) session.getAttribute("adminLoggedIn");
        if (loggedIn == null || !loggedIn) {
            return "redirect:/adminlogin";
        } 
        

        model.addAttribute("admin", session.getAttribute("admin"));
        model.addAttribute("newAdmin", new Admin());
        model.addAttribute("notification", new Notification());

        model.addAttribute("totalUsers", userService.listAll().size());

        model.addAttribute("totalAdmins", adminService.getAllAdmins().size());
        
        model.addAttribute("adminList", adminService.getAllAdmins());

        model.addAttribute("buyerProperties", agentRepository.findByRole("BUYER"));
        model.addAttribute("agentProperties", agentRepository.findByRole("AGENT"));
        model.addAttribute("builderProperties", agentRepository.findByRole("BUILDER"));
        model.addAttribute("agents", agentRepository.findAll());
        
     
        model.addAttribute("totalProperties", agentRepository.count());

        model.addAttribute("approvedCount",
                agentRepository.countByApprovalStatus(Status.APPROVED));

        model.addAttribute("pendingCount",
                agentRepository.countByApprovalStatus(Status.PENDING));

        model.addAttribute("rejectedCount",
                agentRepository.countByApprovalStatus(Status.REJECTED));

        model.addAttribute("notifications", notificationRepository.findAll());
        model.addAttribute("users", userService.listAll());
        model.addAttribute("admins", adminService.getAllAdmins());

        return "admin/propertyTable";
    }

    // ================= DELETE =================

    @PostMapping("/admin/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                             HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        userService.deleteById(id);


        return "redirect:/admin/all_users";

    }
    
    
    @PostMapping("/admin/toggleStatus/{id}")
    public String toggleAdminStatus(@PathVariable Long id, Model model) {
        Admin admin = adminService.get(id);
        if (admin != null) {
            admin.setActive(!admin.isActive());
            adminService.updateAdmin(admin);
        }

        List<Admin> allAdmins = adminService.getAllAdmins();
        model.addAttribute("adminList", allAdmins);

        long total = allAdmins.size();
        long active = allAdmins.stream().filter(Admin::isActive).count();
        long deactive = total - active;

        model.addAttribute("totalAdmins", total);
        model.addAttribute("activeAdmins", active);
        model.addAttribute("deactiveAdmins", deactive);

        return "admin/Alladmins"; // Thymeleaf template
    }

    @GetMapping("/admin/agent/delete/{id}")
    public String deleteAgent(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }
        propertyService.deleteById(id); 
        return "redirect:/propertyTable";
    }

    @PostMapping("/admin/property/delete/{id}")
    public String deleteProperty(@PathVariable Long id) {
        propertyService.deleteById(id);
        return "redirect:/propertyTable";
    }
    
    @PostMapping("/admin/builder_projects/delete/{id}")
    public String deleteBuilderProject(@PathVariable Long id, HttpSession session) {
        Boolean loggedIn = (Boolean) session.getAttribute("adminLoggedIn");
        if (loggedIn == null || !loggedIn) {
            return "redirect:/adminlogin";
        }

        builderProjectService.deleteProject(id);

        return "redirect:/admin/builder_projects";
    }

    // ================= APPROVE =================

    @PostMapping("/admin/property/approve/{id}")
    public String approveProperty(@PathVariable Long id) {
        propertyService.updateApprovalStatus(id, Property.Status.APPROVED);
        return "redirect:/propertyTable";
    }


    @PostMapping("/admin/property/reject/{id}")
    public String rejectProperty(@PathVariable Long id) {
        propertyService.updateApprovalStatus(id, Property.Status.REJECTED);
        return "redirect:/propertyTable";
    }
    
    @PostMapping("/admin/builder_projects/approve/{id}")
    public String approveBuilderProject(@PathVariable Long id) {

        builderProjectService.updateApprovalStatus(id, Builderproject.Status.APPROVED);

        return "redirect:/admin/builder_projects";
    }
    
    @PostMapping("/admin/builder_projects/reject/{id}")
    public String rejectBuilderProject(@PathVariable Long id) {

        builderProjectService.updateApprovalStatus(id, Builderproject.Status.REJECTED);

        return "redirect:/admin/builder_projects";
    }
    
    @GetMapping("/admin/Alladmins")
    public String allAdmins(Model model, HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        model.addAttribute("admin", session.getAttribute("admin"));
        model.addAttribute("adminList", adminService.getAllAdmins());
        model.addAttribute("newAdmin", new Admin());
        
        model.addAttribute("totalAdmins", adminService.countTotalAdmins());
        model.addAttribute("activeAdmins", adminService.countActiveAdmins());
        model.addAttribute("deactiveAdmins", adminService.countDeactiveAdmins());

        return "admin/Alladmins";
    }


    @GetMapping("/admin/adminedit/{id}")
	public String editAdmin(@PathVariable(name="id")Long id, Model model)
	{
		Admin admin = adminService.get(id);
		model.addAttribute("admin",admin);
		 model.addAttribute("editMode", true);
		return "admin/adminedit";
	}


    @PostMapping("/admin/update")
	public String updateAdmin(@ModelAttribute("admin") Admin admin) {
	    Admin existingAdmin = adminService.get(admin.getId());

	    existingAdmin.setName(admin.getName());
	    existingAdmin.setMnum(admin.getMnum());
	    existingAdmin.setDesignation(admin.getDesignation());
	    existingAdmin.setRole(admin.getRole());
	    existingAdmin.setAddress(admin.getAddress());

	    
	    adminService.updateAdmin(existingAdmin);

	    return "redirect:/admin/Alladmins";
	}
    
    
    @GetMapping("/admin/loanApplications")
    public String loanApplications(HttpSession session, Model model) {

        Boolean loggedIn = (Boolean) session.getAttribute("adminLoggedIn");
        if (loggedIn == null || !loggedIn) {
            return "redirect:/adminlogin";
        }

        model.addAttribute("loans", loanApplicationRepository.findAll());

        model.addAttribute("totalLoanApplications", loanApplicationRepository.count());
        model.addAttribute("pendingLoans", loanApplicationRepository.countByStatus(LoanApplication.Status.PENDING));
        model.addAttribute("approvedLoans", loanApplicationRepository.countByStatus(LoanApplication.Status.APPROVED));
        model.addAttribute("rejectedLoans", loanApplicationRepository.countByStatus(LoanApplication.Status.REJECTED));

        model.addAttribute("offer", new offers());
        
        return "admin/loanApplications";
    }


    // ================= USERS ROLEWISE =================

    @GetMapping("/admin/all_users")
    public String allUsers(
            @RequestParam(required = false) String role,
            Model model) {

        List<User> users;

        if (role != null && !role.isEmpty()) {
            users = userService.getUsersByRole(role);
        } else {
            users = userService.getAllUsers();
        }

        model.addAttribute("users", users);   // ← IMPORTANT
        model.addAttribute("selectedRole", role);
        
        model.addAttribute("totalAgents", userService.countByRole("AGENT"));
        model.addAttribute("totalBuyers", userService.countByRole("BUYER"));
        model.addAttribute("totalBuilders", userService.countByRole("BUILDER"));
        model.addAttribute("totalUsers", userService.countAllUsers());

        return "admin/all_users";
    }


    // ================= UNIQUE AGENTS =================

    @GetMapping("/admin/all-agents")
    public String getAllAgents(Model model) {

        List<User> agents = propertyService.getAllUniqueAgents();
        model.addAttribute("agents", agents);

        return "admin/all-agents";
    }

    
    @GetMapping("/admin/builder_projects")
    public String getAllBuilders(Model model, HttpSession session) {

        // ✅ Admin session check
        Boolean loggedIn = (Boolean) session.getAttribute("adminLoggedIn");
        if (loggedIn == null || !loggedIn) {
            return "redirect:/adminlogin";
        }

        List<Builderproject> builders = builderProjectService.getAllProjects();

        model.addAttribute("builders", builders); 
        model.addAttribute("totalBuilders", builders.size());
        
        model.addAttribute("approvedCount", builderProjectService.countApproved());
        model.addAttribute("pendingCount", builderProjectService.countPending());
        model.addAttribute("rejectedCount", builderProjectService.countRejected());


        return "admin/builder_projects";
    }
    // ================= LOGOUT =================

    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "adminlogin";
    }
    
    @PostMapping("/admin/admindelete/{id}")
    public String deleteAdmin(@PathVariable Long id) {

        adminService.deleteAdmin(id);

        return "redirect:/admin/Alladmins";
    }
    
    @PostMapping("/admin/property/reject")
    public String rejectProperty(@RequestParam Long propertyId,
                                 @RequestParam String rejectReason) {

        propertyService.rejectProperty(propertyId, rejectReason);

        return "redirect:/propertyTable";
    }
    
    @GetMapping("/subscriptionlist")
    public String subscriptionList(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String planType,
            Model model) {

        List<Payment> payments;

        // ✅ Plan Type Filter First
        if (planType != null && !planType.isEmpty()) {
            payments = paymentRepository.findByPlanTypeOrderByIdAsc(planType.toUpperCase());
        }
        // ✅ Status Filter
        else if (status != null && !status.isEmpty()) {
            payments = paymentRepository.findByStatusOrderByIdAsc(status.toUpperCase());
        }
        // ✅ Default
        else {
            payments = paymentRepository.findAllByOrderByIdAsc();
        }

        // Counts
        model.addAttribute("totalCount", paymentRepository.count());
        model.addAttribute("freeCount", paymentRepository.countByPlanType("FREE"));
        model.addAttribute("basicCount", paymentRepository.countByPlanType("BASIC"));
        model.addAttribute("proCount", paymentRepository.countByPlanType("PRO"));

        model.addAttribute("payments", payments);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedPlan", planType);

        return "admin/subscriptionlist";
    }
    
    @PostMapping("/admin/payment/delete/{id}")
    public String deletePayment(@PathVariable("id") Long id,
                                RedirectAttributes redirectAttributes) {

        if (paymentRepository.existsById(id)) {
            paymentRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Payment deleted successfully.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Payment not found.");
        }

        return "redirect:/subscriptionlist";  // tumcha payment list page
    }
    
    @GetMapping("/cms")
    public String crmPage(Model model) {   // ✅ Model add kelay

        // ✅ CMS DATA
        Admin cmsAdmin = adminRepo.findFirstByOrderByIdDesc();

        if (cmsAdmin == null) {
            cmsAdmin = new Admin();
        }

        model.addAttribute("cmsAdmin", cmsAdmin);

        return "admin/cms";   // ❗ slash kadha (optional but recommended)
    }
    
    @PostMapping("/admin/cms/update")
	public String updateCMS(@RequestParam Long id,
	                        @RequestParam String cmsCaption,
	                        @RequestParam("files") MultipartFile[] files,
	                        @RequestParam("headerFile") MultipartFile headerFile,
	                        @RequestParam LocalDate headerStartDate,
	                        @RequestParam LocalDate headerEndDate,
	                        @RequestParam String card1Text,
	                        @RequestParam String card2Text,
	                        @RequestParam String card3Text,
	                        @RequestParam String card4Text,
	                        @RequestParam(value="card1ImageFile", required=false) MultipartFile card1ImageFile,
	                        @RequestParam String card1Title,
	                        @RequestParam String card1Desc,
	                        @RequestParam(value="card2ImageFile", required=false) MultipartFile card2ImageFile,
	                        @RequestParam String card2Title,
	                        @RequestParam String card2Desc ,
	                        @RequestParam(required = false) String[] industryTitle,
	                        @RequestParam(required = false) String[] industryType,
	                        @RequestParam(required = false) String[] legalTitle,
	                        @RequestParam(required = false) String[] legalType
	                       
	                        )throws Exception {

	    // ✅ Always load existing CMS
	    Admin cmsAdmin = adminRepo.findFirstByOrderByIdDesc();

	    if (cmsAdmin == null) {
	        cmsAdmin = new Admin();
	    }

	    cmsAdmin.setCms_caption(cmsCaption);
	    
	    
	 // ✅ property service(CARDS TEXT) 
	    
	    cmsAdmin.setCard1Title(card1Title);
	    cmsAdmin.setCard1Desc(card1Desc);
	    cmsAdmin.setCard2Title(card2Title);
	    cmsAdmin.setCard2Desc(card2Desc);
	    
	    
	 // ✅ CARD 1 IMAGE (overwrite only if new uploaded)
	    if (card1ImageFile != null && !card1ImageFile.isEmpty()) {
	        String base64 = Base64.getEncoder().encodeToString(card1ImageFile.getBytes());
	        cmsAdmin.setCard1Image(base64);
	    }

	    // ✅ CARD 2 IMAGE (overwrite only if new uploaded)
	    if (card2ImageFile != null && !card2ImageFile.isEmpty()) {
	        String base64 = Base64.getEncoder().encodeToString(card2ImageFile.getBytes());
	        cmsAdmin.setCard2Image(base64);
	    }

	 // -------- CARD 1 ----------
	    if (card1Title != null && !card1Title.trim().isEmpty()) {
	        cmsAdmin.setCard1Title(card1Title);
	    }
	    if (card1Desc != null && !card1Desc.trim().isEmpty()) {
	        cmsAdmin.setCard1Desc(card1Desc);
	    }

	    // -------- CARD 2 ----------
	    if (card2Title != null && !card2Title.trim().isEmpty()) {
	        cmsAdmin.setCard2Title(card2Title);
	    }
	    if (card2Desc != null && !card2Desc.trim().isEmpty()) {
	        cmsAdmin.setCard2Desc(card2Desc);
	    }

	    
	    
	 // ===============================
	 // INDUSTRY INSIGHTS (LEFT CARD)
	 // ===============================
	 if (industryTitle != null) {

	     List<Map<String, String>> industryList = new ArrayList<>();

	     for (int i = 0; i < industryTitle.length; i++) {

	         if (industryTitle[i] == null || industryTitle[i].trim().isEmpty())
	             continue;

	         Map<String, String> map = new LinkedHashMap<>();
	         map.put("title", industryTitle[i]);
	         map.put("type", industryType[i]);
	       

	         industryList.add(map);
	     }

	     if (!industryList.isEmpty()) {
	         cmsAdmin.setIndustryJson(new ObjectMapper().writeValueAsString(industryList));
	     }
	 }

	 
	// ===============================
	// LEGAL UPDATES (RIGHT CARD)
	// ===============================
	if (legalTitle != null) {

	    List<Map<String, String>> legalList = new ArrayList<>();

	    for (int i = 0; i < legalTitle.length; i++) {

	        if (legalTitle[i] == null || legalTitle[i].trim().isEmpty())
	            continue;

	        Map<String, String> map = new LinkedHashMap<>();
	        map.put("title", legalTitle[i]);
	        map.put("type", legalType[i]);
	       

	        legalList.add(map);
	    }

	    if (!legalList.isEmpty()) {
	        cmsAdmin.setLegalJson(new ObjectMapper().writeValueAsString(legalList));
	    }
	}

	    
	 
	    
	    
	    
	    
	 // ✅ ADD HERE (CARDS TEXT)
	    // =======================
	    Map<String, String> cards = new LinkedHashMap<>();
	 // Only overwrite if input is not null or empty
	    cards.put("card1", card1Text != null && !card1Text.isEmpty() ? card1Text : cmsAdmin.getCardValue("card1"));
	    cards.put("card2", card2Text != null && !card2Text.isEmpty() ? card2Text : cmsAdmin.getCardValue("card2"));
	    cards.put("card3", card3Text != null && !card3Text.isEmpty() ? card3Text : cmsAdmin.getCardValue("card3"));
	    cards.put("card4", card4Text != null && !card4Text.isEmpty() ? card4Text : cmsAdmin.getCardValue("card4"));
	    
	    ObjectMapper mapper = new ObjectMapper();
	    String json = mapper.writeValueAsString(cards);

	    cmsAdmin.setCardsText(json);
	    
	    
	 
	    // ✅ MULTIPLE BANNERS (overwrite old)
	    if (files != null && files.length > 0 && !files[0].isEmpty()) {
	        StringBuilder base64Images = new StringBuilder();

	        for (MultipartFile file : files) {
	            if (!file.isEmpty()) {
	                String base64 = Base64.getEncoder().encodeToString(file.getBytes());
	                base64Images.append(base64).append(",");
	            }
	        }

	        if (base64Images.length() > 0) {
	            base64Images.deleteCharAt(base64Images.length() - 1);
	            cmsAdmin.setBanner_image(base64Images.toString());
	        }
	    }

	    if (headerFile != null && !headerFile.isEmpty()) {
	        String base64 = Base64.getEncoder().encodeToString(headerFile.getBytes());
	        cmsAdmin.setHeader_img(base64);
	    }

	   
	    cmsAdmin.setHeaderStartDate(headerStartDate);
	    cmsAdmin.setHeaderEndDate(headerEndDate);

	    adminRepo.save(cmsAdmin);
	    
	    

	    return "redirect:/cms?success=true";
	}
    
    @GetMapping("/admin/cms/edit/{id}")
	public String editCms(@PathVariable Long id, Model model) {

	    Admin cmsAdmin = adminRepo.findById(id).orElse(new Admin());

	    model.addAttribute("cmsAdmin", cmsAdmin);

	    return "admin/cms";
	}
    
    @GetMapping("/Customer")
    public String listFeedbacks(
            @RequestParam(required = false) String status,
            Model model,
            HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        List<Feedback> feedbackList;

        if (status != null && !status.isEmpty()) {

            feedbackList = feedbackRepository
                    .findByFormTypeIgnoreCaseAndStatusOrderByIdDesc(
                            "FEEDBACK",
                            FeedbackStatus.valueOf(status.toUpperCase())
                    );

        } else {

            feedbackList = feedbackRepository
                    .findByFormTypeIgnoreCaseOrderByIdDesc("FEEDBACK");
        }

        model.addAttribute("feedbackList", feedbackList);
        model.addAttribute("selectedStatus", status);

        return "admin/Customer";
    }
    @PostMapping("/admin/Customer/approve/{id}")
    public String approveFeedback(@PathVariable Long id,
                                  HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedback.setStatus(FeedbackStatus.APPROVED);
        feedbackRepository.save(feedback);

        return "redirect:/Customer";
    }
    @PostMapping("/admin/Customer/reject/{id}")
    public String rejectFeedback(@PathVariable Long id,
                                 HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedback.setStatus(FeedbackStatus.REJECTED);
        feedbackRepository.save(feedback);

        return "redirect:/Customer";
    }
    
    @PostMapping("/admin/Customer/delete/{id}")
    public String deleteFeedback(@PathVariable Long id,
                                 HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/adminlogin";
        }

        if (!feedbackRepository.existsById(id)) {
            throw new RuntimeException("Feedback not found");
        }

        feedbackRepository.deleteById(id);

        return "redirect:/Customer";
    }
    
    @GetMapping("/admin/project/feature/{id}")
    public String makeFeatured(@PathVariable Long id) {

        Builderproject project = builderprojectrepository.findById(id).orElse(null);

        if (project != null) {
            project.setFeatured(true);
            builderprojectrepository.save(project);
        }

        return "redirect:/admin/builder_projects";
    }
    
    @GetMapping("/admin/project/unfeature/{id}")
    public String removeFeatured(@PathVariable Long id) {

        Builderproject project = builderprojectrepository.findById(id).orElse(null);

        if (project != null) {
            project.setFeatured(false);
            builderprojectrepository.save(project);
        }

        return "redirect:/admin/builder_projects";
    }
    
    @GetMapping("/admin/leads")
    public String showLeads(Model model) {

        model.addAttribute("leads", projectconRepository.findAll());

        return "admin/lead_mgt";
    }
    
  //for admin profile
    @GetMapping("/admin/adminprofile")
    public String adminProfile(HttpSession session, Model model) {

        Admin admin = (Admin) session.getAttribute("admin");

        if (admin == null) {
            return "redirect:/adminlogin";
        }

        model.addAttribute("admin", admin);

        return "admin/adminprofile";
    }
    
    @PostMapping("/admin/updateprofile")
    public String updateProfile(@RequestParam String name,
                                @RequestParam String mobile,
                                @RequestParam("image") MultipartFile image,
                                HttpSession session) throws IOException {

        Admin admin = (Admin) session.getAttribute("admin");

        if (admin == null) {
            return "redirect:/adminlogin";
        }

        admin.setName(name);
        admin.setMnum(mobile);

        if (!image.isEmpty()) {

            String base64Image =
                    java.util.Base64.getEncoder().encodeToString(image.getBytes());

            admin.setImage(base64Image);
        }

        adminService.updateAdmin(admin);

        session.setAttribute("admin", admin);

        return "redirect:/admin/adminprofile";
    }
    
    
    @PostMapping("/admin/changepassword")
    public String changePassword(@RequestParam String password,
                                 HttpSession session) {

        Admin admin = (Admin) session.getAttribute("admin");

        if (admin == null) {
            return "redirect:/adminlogin";
        }

        admin.setPassword(password);

        adminService.updateAdmin(admin);

        session.setAttribute("admin", admin);

        return "redirect:/admin/adminprofile";
    }
    
    
 // 1️⃣ GET: Show page with all plans
    @GetMapping("/subscription-management")
    public String showSubscriptionManagement(
            @RequestParam(value = "section", required = false) String section,
            Model model) {

        List<SubscriptionPlan> plans = subscriptionPlanRepository.findAll();
        model.addAttribute("plans", plans);

        // Decide which section to auto-open
        model.addAttribute("activeSection", section != null ? section : "manage");

        return "admin/subscription-management"; // Thymeleaf template (no spaces)
    }
 // 2️⃣ POST: Add new plan
    @PostMapping("/subscription-management/add")
    public String addPlan(@ModelAttribute SubscriptionPlan plan) {
        subscriptionPlanRepository.save(plan);
        return "redirect:/subscription-management?section=manage";
    }

    // 3️⃣ POST: Update plan
    @PostMapping("/subscription-management/update/{id}")
    public String updatePlan(@PathVariable Long id, @ModelAttribute SubscriptionPlan updatedPlan) {
        SubscriptionPlan existing = subscriptionPlanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid plan ID: " + id));

        existing.setPlanName(updatedPlan.getPlanName());
        existing.setRole(updatedPlan.getRole());
        existing.setAmount(updatedPlan.getAmount());
        existing.setUsageLimit(updatedPlan.getUsageLimit());
        existing.setValidityMonths(updatedPlan.getValidityMonths());

        subscriptionPlanRepository.save(existing);
        return "redirect:/subscription-management?section=manage";
    }
  
 // Delete Plan
    @PostMapping("/subscription-management/delete-plan/{id}")
    public String deletePlan(@PathVariable Long id) {

        subscriptionPlanRepository.deleteById(id);

        return "redirect:/subscription-management?section=manage";
    }

}




