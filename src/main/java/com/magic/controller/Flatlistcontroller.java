//package com.magic.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import com.magic.service.Agentservice;
//import com.magic.service.Flatservice;
//import com.magic.domain.Agent;
//
//@Controller
//public class Flatlistcontroller {
//
//	@Autowired
//	private Flatservice service;
//	
//    @GetMapping("/propertyowner")
//    public String showPropertyOwnerpage(Model model) {
//        return "propertyowner";
//    }
//    
//    @GetMapping("/")
//	public String viewHomepage(Model model)
//	{
//		List<Agent> listagent = Agentservice.listAll();
//		model .addAttribute("listagent", listagent);
//		System.out.println("GET /");
//		return "index";
//	}
//}

//@GetMapping({"/", "/index"})
//public String viewHomepage(Model model) {
//    List<Agent> agents = agentService.listAll();
//
//    List<Map<String, Object>> listagents = new ArrayList<>();
//    for (Agent agent : agents) {
//        Map<String, Object> map = new HashMap<>();
//        map.put("id", agent.getId());
//        map.put("flat_type", agent.getFlat_type());
//        map.put("price", agent.getPrice());
//        map.put("carp_area", agent.getCarp_area());
//        map.put("loc_locality", agent.getLoc_locality());
//        map.put("p_status", agent.getP_status());
//
//        if (agent.getImage() != null) {
//            String base64Image = Base64.getEncoder().encodeToString(agent.getImage());
//            map.put("image", "data:image/jpeg;base64," + base64Image);
//        } else {
//            map.put("image", null);
//        }
//
//        listagents.add(map);
//    }
//
//    model.addAttribute("listagents", listagents);
//    return "index";
//}

