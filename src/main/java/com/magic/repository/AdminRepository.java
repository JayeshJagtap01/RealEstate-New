package com.magic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.magic.domain.Admin;
import com.magic.domain.Notification;

public interface AdminRepository extends JpaRepository<Admin, Long> {

	 Admin findByEmail(String email);
	 
	 boolean existsByEmail(String email);  
	 
	 long countByRole(String role);
	 
	 
	 long countByActiveTrue();
	 long countByActiveFalse();
	 
	 Admin findByMnum(String mnum);
	 
	 List<Admin> findByActiveTrue();

	 void save(Notification notification);
	 
	// For CMS banner (latest record)
	    Admin findFirstByOrderByIdDesc();
}
