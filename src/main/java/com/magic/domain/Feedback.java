package com.magic.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;



@Entity
@Table(name = "feedback")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String category;
    @Enumerated(EnumType.STRING)
    private FeedbackStatus status = FeedbackStatus.PENDING;

   
    

	public FeedbackStatus getStatus() {
		return status;
	}

	public void setStatus(FeedbackStatus status) {
		this.status = status;
	}



	@Column(columnDefinition = "TEXT")
    private String message;
    
   



	private LocalDateTime createdAt = LocalDateTime.now();
    
 // ===== GETTERS & SETTERS =====
    

    public enum FeedbackStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
    
    

	 public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	

	public void setId(Long id) {
		this.id = id;
	}
    

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

   
    
    @Column(name = "form_type")
    private String formType;

    public String getFormType() { return formType; }
    public void setFormType(String formType) { this.formType = formType; }
    
    // contact //
    
   
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String con_message;

    

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    
    @Enumerated(EnumType.STRING)
    @Column(name = "con_status")   // DB column same rahil
    private ContactStatus conStatus = ContactStatus.PENDING;
    public enum ContactStatus{
        PENDING,
        Call,
        NotCall
    }



	

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getCon_message() {
		return con_message;
	}

	public void setCon_message(String con_message) {
		this.con_message = con_message;
	}

	public ContactStatus getConStatus() {
		return conStatus;
	}

	public void setConStatus(ContactStatus conStatus) {
		this.conStatus = conStatus;
	}

	
    
}
