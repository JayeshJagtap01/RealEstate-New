package com.magic.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.magic.domain.LoanApplication;
import com.magic.domain.LoanApplication.Status;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
     
    long countByStatus(Status status);

}