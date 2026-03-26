package com.magic.service;

import com.magic.domain.User;
import com.magic.repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private Userrepository repo;

    @Autowired
    private emailService emailService;

    public String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    public void sendOtp(String email) {

        User user = repo.findByEmail(email);

        String otp = generateOtp();
        user.setOtp(otp);
        user.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        repo.save(user);

        emailService.sendEmail(email, "Login OTP",
                "Your OTP is: " + otp + " (Valid 5 minutes)");
    }

    public String verifyOtp(String email, String otp) {

        User user = repo.findByEmailAndOtp(email, otp);

        if (user == null) return "Invalid OTP";

        if (user.getExpiryTime().isBefore(LocalDateTime.now()))
            return "OTP Expired";

        user.setOtp(null);
        user.setExpiryTime(null);
        repo.save(user);

        return "Verified";
    }
}