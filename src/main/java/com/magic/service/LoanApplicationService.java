package com.magic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magic.domain.LoanApplication;
import com.magic.domain.LoanApplication.Status;
import com.magic.repository.LoanApplicationRepository;

@Service
public class LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanRepo;

    public List<LoanApplication> getAllLoans() {
        return loanRepo.findAll();
    }

    public LoanApplication getById(Long id) {
        return loanRepo.findById(id).orElse(null);
    }

    public void saveLoan(LoanApplication loan) {
        loanRepo.save(loan);
    }

    public void updateStatus(Long id, Status status) {

        LoanApplication loan = loanRepo.findById(id).orElse(null);

        if (loan != null) {
            loan.setStatus(status);
            loanRepo.save(loan);
        }
    }

    public long countAll() {
        return loanRepo.count();
    }

    public long countByStatus(Status status) {
        return loanRepo.countByStatus(status);
    }
}