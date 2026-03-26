package com.magic.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magic.domain.Property;
import com.magic.domain.Property.Status;
import com.magic.domain.User;
import com.magic.repository.Agentrepository;
import com.magic.repository.Userrepository;

import jakarta.transaction.Transactional;

@Service
public class Agentservice {
	
	@Autowired
	private  Agentrepository repo;
	
	@Autowired
    private Agentrepository agentrepository;
	

    public void updateApprovalStatus(Long id, Property.Status status) {
        Property agent = agentrepository.findById(id).orElseThrow(() -> new RuntimeException("Agent not found"));
        agent.setApprovalStatus(status);
        agentrepository.save(agent);
    } 

	 public Property save(Property agent) {
		 return repo.save(agent);
		 
	 }
	 public List<Property> getAllAgents() {
	        return repo.findAll();
	    }
	 
	    public List<Property> listAll() {
	        return repo.findAll();
	    }

	    public Property getById(Long id) {
	        
	        return repo.findById(id).orElse(null);
	    }
	    
	    public boolean deleteById(Long id) {
	        if (repo.existsById(id)) {
	            repo.deleteById(id);
	            return true; 
	        } else {
	            return false; 
	        }
	    }

	    public List<Property> findByApprovalStatus(String statusStr) {
	    	Property.Status status = Property.Status.valueOf(statusStr.toUpperCase()); // convert string to enum
	        return repo.findByApprovalStatus(status);
	    }

	    
	    public List<Property> findByUser(User loggedInUser) {
			// TODO Auto-generated method stub
			return null;
		}
	    
	    //
	    public List<User> getAllUniqueAgents() {
	        // Fetch all agents and map to unique users
	        return agentrepository.findAll().stream()
	                .map(Property::getUser)       // get User object from Agent
	                .distinct()                // remove duplicates
	                .collect(Collectors.toList());
	    }
	   // 
	    //
	    
	    
       
	    @Transactional
	    public List<Property> getAgentsByUser(User user) {
	        return repo.findByUser(user);   
	    }

	    public Property findById(Long id) {
	        return repo.findById(id).orElse(null);
	    }
	    
	    
	    //
	    
		/*
		 * @Transactional public void rejectAgent(Long agentId, String reason) {
		 * Property agent = repo.findById(agentId) .orElseThrow(() -> new
		 * RuntimeException("Agent not found"));
		 * 
		 * agent.setApprovalStatus(Property.Status.REJECTED);
		 * agent.setRejectReason(reason);
		 * 
		 * repo.save(agent); } //
		 */
	    @Transactional
	    public void rejectProperty(Long propertyId, String reason) {

	        Property property = repo.findById(propertyId)
	                .orElseThrow(() -> new RuntimeException("Property not found"));

	        property.setApprovalStatus(Property.Status.REJECTED);
	        property.setRejectReason(reason);

	        repo.save(property);
	    }
    
	    public List<Property> getRecentProperties(){
	        return repo.findTop5ByOrderByCreatedAtDesc();
	    }
	    
	    public long countBySaleStatus(String status){
	        return repo.countBySaleStatus(status);
	    }
	    
}
