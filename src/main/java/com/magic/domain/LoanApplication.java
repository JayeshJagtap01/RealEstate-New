package com.magic.domain;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
public class LoanApplication {

    public enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double loanAmount;

    private String mobileNumber;

    private String city;

    private boolean propertyFinalized;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private LocalDate createdDate = LocalDate.now();

    public LoanApplication() {}

    public Long getId() {
        return id;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isPropertyFinalized() {
        return propertyFinalized;
    }

    public void setPropertyFinalized(boolean propertyFinalized) {
        this.propertyFinalized = propertyFinalized;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }
}