package com.magic.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "subscription_plan")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private String role;
    private Long amount;
    private Integer usageLimit;
    private Integer validityMonths;
    private boolean active;

    // ✅ REQUIRED BY HIBERNATE
    public SubscriptionPlan() {
    }

    // optional constructor
    public SubscriptionPlan(String planName, String role,
                            Long amount,
                            Integer usageLimit,
                            Integer validityMonths,
                            boolean active) {
        this.planName = planName;
        this.role = role;
        this.amount = amount;
        this.usageLimit = usageLimit;
        this.validityMonths = validityMonths;
        this.active = active;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public Integer getUsageLimit() {
		return usageLimit;
	}

	public void setUsageLimit(Integer usageLimit) {
		this.usageLimit = usageLimit;
	}

	public Integer getValidityMonths() {
		return validityMonths;
	}

	public void setValidityMonths(Integer validityMonths) {
		this.validityMonths = validityMonths;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

    // getters and setters
    
}