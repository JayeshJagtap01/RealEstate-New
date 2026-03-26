package com.magic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.magic.domain.Property;
import com.magic.domain.User;

@Repository
public interface Userrepository extends JpaRepository<User, Long> {
	
	 long countByRole(String role);
   
	 User findByMnumAndPassword(String mnum, String password);
	 
	 User findByMnumAndPasswordAndRole(String mnum,
             String password,
             String role);
	 	
	 List<User> findTop5ByOrderByIdDesc();

	 User findByMnum(String mnum);

	 User findByEmail(String email);
    
	 boolean existsByEmail(String email);  //from admin for check crosss emaill but we not use in code
    
	 List<User> findByRole(String role);
    
    @Query("SELECT DISTINCT u FROM User u WHERE u.role = 'Agent'")
    List<User> findOnlyAgents();

    
 // OTP verification
    User findByEmailAndOtp(String email, String otp);

}
