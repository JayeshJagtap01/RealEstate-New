package com.magic.repository;

import com.magic.domain.Feedback;
import com.magic.domain.Feedback.ContactStatus;
import com.magic.domain.Feedback.FeedbackStatus;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
	
List<Feedback> findByStatus(FeedbackStatus status);
	
    long countByCategoryIgnoreCase(String category);
    
    List<Feedback> findByFormTypeIgnoreCaseOrderByIdDesc(String formType);
    
	List<Feedback> findByFormType(String string);

	List<Feedback> findByFormTypeIgnoreCaseAndStatusOrderByIdDesc(
	        String formType,
	        FeedbackStatus status
	);

	 // Contact Status
    List<Feedback> findByFormTypeIgnoreCaseAndConStatusOrderByIdDesc(
            String formType,
            Feedback.ContactStatus conStatus
    );
    
    @Query("SELECT f.category, COUNT(f) FROM Feedback f WHERE f.formType = 'FEEDBACK' GROUP BY f.category")
    List<Object[]> countFeedbackByCategory();
 
    @Query("SELECT f.category, COUNT(f) FROM Feedback f WHERE f.formType = 'REPORT' GROUP BY f.category")
    List<Object[]> countReportByCategory();
}
