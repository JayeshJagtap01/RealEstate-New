package com.magic.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class FeedbackForm {

    @Size(max = 120, message = "Name must be under 120 characters")
    private String name;

    @Email(message = "Enter a valid email")
    @Size(max = 160, message = "Email must be under 160 characters")
    private String email;

    @NotBlank(message = "Please select a category")
    private String category;

    @NotBlank(message = "Please write your feedback")
    private String message;

    @Pattern(regexp = "\\d+", message = "Loan amount must be numeric")
    private String loanAmount;

    @Pattern(regexp = "\\d{10}", message = "Mobile must be 10 digits")
    private String mobile;

    @Size(max = 80, message = "City name too long")
    private String city;

    @Pattern(regexp = "YES|NO", message = "Finalized must be YES or NO")
    private String finalized;

    private String formType;

    // getters & setters

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getFormType() { return formType; }
    public void setFormType(String formType) { this.formType = formType; }

    public String getLoanAmount() { return loanAmount; }
    public void setLoanAmount(String loanAmount) { this.loanAmount = loanAmount; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getFinalized() { return finalized; }
    public void setFinalized(String finalized) { this.finalized = finalized; }
}
