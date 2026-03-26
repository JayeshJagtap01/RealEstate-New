package com.magic.domain;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	private String role;
	private String name;
	@Column(unique = true)
	private String email;
	private String password;
	private String mnum;
	
	
	
	
	//
	
	
	private String otp;

    private LocalDateTime expiryTime;
    
    
	
	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public LocalDateTime getExpiryTime() {
		return expiryTime;
	}

	public void setExpiryTime(LocalDateTime expiryTime) {
		this.expiryTime = expiryTime;
	}

	
	
	//
	private Boolean tempBlocked = false;
	
	
	
	 public Boolean getTempBlocked() {
		return tempBlocked;
	}

	public void setTempBlocked(Boolean tempBlocked) {
		this.tempBlocked = tempBlocked;
	}
	
	 @Column(nullable = false)
	    private boolean active = true;

	    @Column(nullable = false)
	    private boolean verified = false;
       
	 @CreationTimestamp
	    @Column(updatable = false)
	    private LocalDateTime createdAt;

	    @UpdateTimestamp
	    private LocalDateTime updatedAt;
	    
	 
	  
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMnum() {
		return mnum;
	}

	public void setMnum(String mnum) {
		this.mnum = mnum;
	}
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	public boolean isActive() { return active; }
   public void setActive(boolean active) { this.active = active; }

   public boolean isVerified() { return verified; }
   public void setVerified(boolean verified) { this.verified = verified; }

   public LocalDateTime getCreatedAt() { return createdAt; }
   public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

   public LocalDateTime getUpdatedAt() { return updatedAt; }
   public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

 @Override
 public String toString() {
     return "User [id=" + id + ", role=" + role + ", name=" + name + ", email=" + email +
            ", password=" + password + ", mnum=" + mnum + ", active=" + active +
            ", verified=" + verified + "]";
 }

	public User(Long id, String role, String name, String email, String password, String mnum) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.mnum = mnum;
		this.role = role;
		this.active = true;
	   this.verified = false;
	   this.createdAt = LocalDateTime.now();
	   this.updatedAt = LocalDateTime.now();
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
