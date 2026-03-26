package com.magic.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.magic.domain.Notification;
import com.magic.repository.NotificationRepository;

import jakarta.transaction.Transactional;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }



    public List<Notification> getUserNotifications(Long userId) {
        return repo.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public long getUserUnreadCount(Long userId) {
        return repo.countByUserIdAndIsReadFalse(userId);
    }

   
    public List<Notification> getAdminNotifications(Long adminId) {
        return repo.findByAdminIdOrderByCreatedAtDesc(adminId);
    }

    public long getAdminUnreadCount(Long adminId) {
        return repo.countByAdminIdAndIsReadFalse(adminId);
    }

   
    @Transactional
    public void markAsRead(Long notificationId) {
        Notification notification = repo.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setRead(true);
        repo.save(notification);
    }

   
}
   