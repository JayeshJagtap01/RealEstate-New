package com.magic.controller;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.magic.domain.Builderproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.magic.domain.Admin;
import com.magic.domain.Property;
import com.magic.domain.User;
import com.magic.repository.AdminRepository;
import com.magic.repository.BuilderprojectRepository;
import com.magic.repository.Userrepository;
import com.magic.service.Agentservice;
import com.magic.service.BuilderprojectService;

import jakarta.servlet.http.HttpSession;

@Controller
public class Agentcontroller {

    @Autowired
    private Agentservice agentService;

    @Autowired
    private Userrepository userRepository;
    
    @Autowired
    private AdminRepository adminRepo;
    
    @Autowired
    private BuilderprojectService builderService;
    
    @Autowired
    private BuilderprojectRepository builderprojectrepository;
    

    @PostMapping("/agentpos")
    public String saveAgent(@ModelAttribute Property agent, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        agent.setUser(user);
        agent.setApprovalStatus(Property.Status.PENDING);

        agentService.save(agent);

        session.setAttribute("agentId", agent.getId());

        return "redirect:/agent/upload";
    }
    
    @GetMapping("/agent/upload")
    public String showUploadPage() {
        return "upload";
    }

    @PostMapping("/agent/upload")
    public String uploadImagesAndVideo(
            @RequestParam(value = "images", required = false) MultipartFile[] images,
            @RequestParam(value = "video", required = false) MultipartFile video,
            HttpSession session) throws Exception {

        Long agentId = (Long) session.getAttribute("agentId");
        Property agent = agentService.getById(agentId);

        try {
            if (images != null && images.length > 0) {

                StringBuilder base64Images = new StringBuilder();

                for (MultipartFile img : images) {
                    if (!img.isEmpty()) {
                        String base64 = Base64.getEncoder()
                                .encodeToString(img.getBytes());
                        base64Images.append(base64).append(",");
                    }
                }

                // last comma remove
                if (base64Images.length() > 0) {
                    base64Images.deleteCharAt(base64Images.length() - 1);
                }

                agent.setImage(base64Images.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ✅ VIDEO → BASE64 → DB
        try {
            if (video != null && !video.isEmpty()) {
                String base64Video = Base64.getEncoder()
                        .encodeToString(video.getBytes());
                agent.setVideo(base64Video);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        agentService.save(agent);
        session.removeAttribute("agentId");

        return "redirect:/success";
    }


    @GetMapping("/agentpos")
    public String openPropertyForm(HttpSession session, Model model) {

        Object sessionUser = session.getAttribute("user");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        User user = (User) sessionUser;
        String role = user.getRole();

        if (role == null) {
            return "redirect:/login";
        }

        switch (role.toUpperCase()) {

            case "BUILDER":
                model.addAttribute("builder", new Builderproject());
                return "builderform";

            case "AGENT":
            case "BUYER":
                model.addAttribute("agent", new Property());
                return "agentpos";

            default:
                return "redirect:/login";
        }
    }


    @GetMapping("/success")
    public String showSuccessPage(Model model) {
        model.addAttribute("message", "Form submitted successfully!");
        return "success";
    }

    @GetMapping("/propertyowner")
    public String showPropertyOwnerpage(Model model) {
        return "propertyowner";
    }
    
    
    @GetMapping({"/", "/index"})
    public String viewHomepage(Model model,HttpSession session) {

		
    	 // ✅ CMS DATA
        Admin cmsAdmin = adminRepo.findFirstByOrderByIdDesc();
        if (cmsAdmin == null) {
            cmsAdmin = new Admin();
        }

        model.addAttribute("cmsAdmin", cmsAdmin);
        session.setAttribute("cmsAdmin", cmsAdmin);
        
      
        ObjectMapper mapper = new ObjectMapper();
        
        
        
        
        Map<String, String> cards = new HashMap<>();

        try {
            if (cmsAdmin.getCardsText() != null) {
                cards = mapper.readValue(cmsAdmin.getCardsText(),
                        new com.fasterxml.jackson.core.type.TypeReference<Map<String, String>>() {});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        model.addAttribute("cards", cards);
        
    
     // ===============================
     // ===============================
     // GUIDELINES DATA (CMS)
     // ===============================
     try {

         // ---- Industry Insights ----
         if (cmsAdmin.getIndustryJson() != null && !cmsAdmin.getIndustryJson().isEmpty()) {

             List<Map<String, String>> industry =
                     mapper.readValue(cmsAdmin.getIndustryJson(),
                             new com.fasterxml.jackson.core.type.TypeReference<List<Map<String, String>>>() {});

             

             model.addAttribute("industry", industry);
         }

         // ---- Legal Updates ----
         if (cmsAdmin.getLegalJson() != null && !cmsAdmin.getLegalJson().isEmpty()) {

             List<Map<String, String>> legal =
                     mapper.readValue(cmsAdmin.getLegalJson(),
                             new com.fasterxml.jackson.core.type.TypeReference<List<Map<String, String>>>() {});

             

             model.addAttribute("legal", legal);
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

        List<Property> approvedAgents = agentService.findByApprovalStatus("APPROVED");
        model.addAttribute("listagents", approvedAgents);
        
        List<Builderproject> projects = builderService.getAllProjects();
        model.addAttribute("projects", projects);

        return "index";
    }

    
    
    

    @GetMapping("/propertyowner/{id}")
    public String showPropertyOwnerpage(@PathVariable Long id, Model model) {
    	Property agent = agentService.getById(id);
        if (agent == null) {
            model.addAttribute("error", "Property not found!");
            return "propertyowner";
        }
        model.addAttribute("listagents", List.of(agent));
        return "propertyowner";
    }

    @GetMapping("/profile")
    public String showProfilePage(Model model, HttpSession session) {

        User loggedUser = (User) session.getAttribute("user");
        if (loggedUser == null) {
            return "redirect:/login";
        }

        List<Property> agents = agentService.getAgentsByUser(loggedUser);
        model.addAttribute("listagents", agents);
        return "profile";
    }
    

    @GetMapping("/featureproject/featureone")
    public String showFeatureOnepage(Model model) {
        return "featureproject/featureone";
    }

    @PostMapping("/profile/deactivate")
    public String deactivate(HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        user.setActive(false);
        user.setTempBlocked(true);
        userRepository.save(user);

        session.invalidate();
        return "redirect:/signup?reactivate=true";
    }
    
	/*
	 * @GetMapping("/subscription") public String showSubscriptionPage(Model model)
	 * { return "subscription"; }
	 * 
	 * @GetMapping("/Modelsub") public String showModelSubPage() { return
	 * "Modelsub"; // file name without .html }
	 */
    //
   
    @GetMapping("/featureproject/featureone/{id}")
    public String featureProjectDetail(@PathVariable Long id, Model model) {

        Builderproject project = builderprojectrepository.findById(id).orElse(null);

        model.addAttribute("project", project);

        return "featureproject/featureone";
    }

} 