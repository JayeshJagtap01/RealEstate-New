package com.magic.repository;

import java.awt.desktop.UserSessionEvent.Reason;
import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import com.magic.domain.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

	List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserIdAndIsReadFalse(Long userId);

    List<Notification> findByAdminIdOrderByCreatedAtDesc(Long adminId);
    long countByAdminIdAndIsReadFalse(Long adminId);
	
   
}

