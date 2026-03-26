package com.magic.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.magic.DTO.RejectDTO;

import com.magic.domain.Notification;
import com.magic.repository.Agentrepository;
import com.magic.repository.NotificationRepository;
import com.magic.service.Agentservice;
import com.magic.service.NotificationService;


@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	
	@Autowired
    private NotificationRepository repo;
	
	@GetMapping("/user/{userId}")
    public List<Notification> getUserNotifications(@PathVariable Long userId) {
        return repo.findByUserIdOrderByCreatedAtDesc(userId);
    }

    
    @GetMapping("/user/{userId}/count")
    public long getUserNotificationCount(@PathVariable Long userId) {
        return repo.countByUserIdAndIsReadFalse(userId);
    }

    
    @GetMapping("/admin/{adminId}")
    public List<Notification> getAdminNotifications(@PathVariable Long adminId) {
        return repo.findByAdminIdOrderByCreatedAtDesc(adminId);
    }


    @GetMapping("/admin/{adminId}/count")
    public long getAdminNotificationCount(@PathVariable Long adminId) {
        return repo.countByAdminIdAndIsReadFalse(adminId);
    }
   
}