package com.magic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magic.domain.Admin;
import com.magic.domain.Notification;
import com.magic.repository.AdminRepository;



@Service
public class Adminservice {

    @Autowired
    private AdminRepository repo;

    // Save Admin
    public void saveAdmin(Admin admin) {
        repo.save(admin);
    }

    // Get All
    public List<Admin> getAllAdmins() {
        return repo.findAll();
    }

    // Delete
    public void deleteById(Long id) {
        repo.deleteById(id);
    }


    // Find by Mobile
    public Admin findByMnum(String mnum) {
        return repo.findByMnum(mnum);
    }

    // Get By Id
    public Admin get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    // Update
    public void updateAdmin(Admin admin) {
        if (admin.getId() != null && repo.existsById(admin.getId())) {
            repo.save(admin);
        }
    }

    // 🔥 ACTIVE / DEACTIVE TOGGLE
    public void toggleStatus(Long id) {

        Admin admin = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        admin.setActive(!admin.isActive());

        repo.save(admin);
    }
    
    
 // 🔥 COUNT METHODS

    public long countTotalAdmins() {
        return repo.count();
    }

    public long countActiveAdmins() {
        return repo.countByActiveTrue();
    }

    public long countDeactiveAdmins() {
        return repo.countByActiveFalse();
    }
    

    // Only Active Admins
    public List<Admin> getActiveAdmins() {
        return repo.findByActiveTrue();
    }
    
    public void deleteAdmin(Long id) {
        repo.deleteById(id);
    }

}
    
   