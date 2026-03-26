package com.magic.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.magic.DTO.ForgotPassword;
import com.magic.DTO.ResetPassword;
import com.magic.Security.jwtutil;
import com.magic.domain.Property;
import com.magic.domain.User;
import com.magic.repository.Userrepository;

@Service
public class Userservice {
	
	@Autowired
	private Userrepository repo;
	
	@Autowired
    private Userrepository userrepository;
	
	@Autowired
    private jwtutil jwtUtil;  
	
	@Autowired
    private emailService emailService;
	
	
	public List<User> listAll() {
		return repo.findAll();
	}
	
	public List<User> getAllUsers() {
	    return repo.findAll();
	}
	
	public List<User> getUsersByRole(String role){
	    return repo.findByRole(role);
	}
	
	public void save(User user) {
		repo.save(user);
	}
	
	public User login(String mnum,
            String password,
            String role) {

	return repo.findByMnumAndPasswordAndRole(
	      mnum,
	      password,
	      role.toUpperCase()
	);
	}


	public User login(String mnum, String password) {
		return repo.findByMnumAndPassword(mnum, password);
	}
	
	  
	    public User findById(Long id) {
	    	return userrepository.findById(id).orElse(null); 
	    	}
	    
	    public void deleteById(Long id) { 
	    	userrepository.deleteById(id);
	    	}
	    public User findByEmail(String email) {
	    	return userrepository.findByEmail(email); 
	    	}
	    public long countByRole(String role) {
	        return userrepository.countByRole(role);
	    }
	    
	    public long countAllUsers() {
	        return userrepository.count();
	    }
	    
	    public List<User> getRecentUsers(){
	        return userrepository.findTop5ByOrderByIdDesc();
	    }
	    

	    public String forgotPassword(ForgotPassword dto) {

	        User user = repo.findByEmail(dto.getEmail());
	        if (user == null) return "Email not registered!";

	        
	        String token = jwtUtil.generateResetToken(user.getEmail(), 5);

	        String resetLink = "http://localhost:8085/reset-password?token=" + token;

	        emailService.sendEmail(
	                user.getEmail(),
	                "Reset Your Password",
	                "Click the link below to reset your password (valid for 5 minutes):\n" + resetLink
	        );

	        return "Reset link sent successfully!";
	    }

	 
	    public String resetPassword(ResetPassword dto) {

	    	
	        if (dto.getToken() == null || !jwtUtil.isTokenValid(dto.getToken())) {
	            return "Invalid or expired token!";
	        }

	       
	        if (dto.getNewPassword() == null || dto.getNewPassword().trim().isEmpty()) {
	            return "Password cannot be empty!";
	        }

	        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
	            return "Passwords do not match!";
	        }

	        
	        String email = jwtUtil.extractEmail(dto.getToken());
	        User user = repo.findByEmail(email);

	        if (user == null) {
	            return "User not found!";
	        }

	        
	        user.setPassword(dto.getNewPassword());

	        
	        repo.save(user);

	        return "Password reset successful!";
	    }
	    
	    
	   //
	    

	    
	    
	    



	    //
	    
}
