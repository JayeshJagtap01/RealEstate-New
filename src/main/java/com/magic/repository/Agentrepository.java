package com.magic.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.magic.domain.Property;
import com.magic.domain.Property.Status;
import com.magic.domain.User;  

@Repository
public interface Agentrepository extends JpaRepository<Property, Long>{
	
	 
	List<Property> findByApprovalStatus(Status status);
	
	
    List<Property> findByUser(User user);

    
    long countByApprovalStatus(Status approvalStatus);
    //
	
    Optional<Property> findById(Long id);

    List<Property> findByRole(String role);
    //
 // AgentRepository.java
   //@Query("SELECT DISTINCT a.user FROM Agent a")
    //List<User> findAllUniqueAgents();
  //
    long countBySaleStatus(String saleStatus);
    
    List<Property> findTop5ByOrderByCreatedAtDesc();
    
 
}
