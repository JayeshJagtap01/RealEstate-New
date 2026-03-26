package com.magic.DTO;

public class Contact {

    private String name;
    private String email;
    private String mobile;
    private String interest;

    public Contact() {}

    public Contact(String name, String email, String mobile, String interest) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.interest = interest;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getInterest() { return interest; }
    public void setInterest(String interest) { this.interest = interest; }
}