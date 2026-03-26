package com.magic.controller;
import org.springframework.ui.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FooterController {
	
	@GetMapping("/testimonials")
	public String showTestimonials() {
	    return "testimonials";
	}

	
	@GetMapping("/terms")
	public String showTerms() {
	    return "terms";
	}
	
	@GetMapping("/unsubscribe")
	public String showUnsubscribe() {
	    return "unsubscribe";
	}
	

	
	
	@GetMapping("/buyourservices")
	public String showBuyourservices() {
	    return "buyourservices";
	}
	
	@GetMapping("/helpcenter")
	public String showHelpcenter() {
	    return "helpcenter";
	}
	
	@GetMapping("/sitemap")
	public String showsitemap() {
	    return "sitemap";
	}
	
	@GetMapping("/blog")
	public String showBlog() {
	    return "blog";
	}

	@GetMapping("/privacypolicy")
	public String showPrivacypolicy() {
	    return "privacypolicy";
	}


	@GetMapping("/whistlepolicy")
	public String showWhistlepolicy() {
	    return "whistlepolicy";
	}
	
	@GetMapping("/companyinfo")
	public String showCompanyinfo() {
	    return "companyinfo";
	}
     
	@GetMapping("/career")
	public String showCareer() {
	    return "career";
	}
	
	
	
	@GetMapping("/faqs")
	public String showFaqs() {
	    return "faqs";
	}
	
	
	
	
	

}
