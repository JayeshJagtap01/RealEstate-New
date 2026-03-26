package com.magic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.magic.domain.SubscriptionPlan;

public interface SubscriptionPlanRepository 
extends JpaRepository<SubscriptionPlan, Long> {
	
}